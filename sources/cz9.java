// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class cz9 extends qa9 {
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public ArrayList I;
    public String J;
    public int K;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public jz9 f;
    public ik6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        jz9 jz9Var = this.f;
        int size3 = jz9Var.e.size();
        ArrayList arrayList = jz9Var.j;
        int size4 = arrayList.size();
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        int i2 = i - size;
        if (size2 > 0) {
            if (i2 == 0) {
                return null;
            }
            if (i2 > 0 && i2 <= size2) {
                return this.I.get(i2 - 1);
            }
            i2 -= size2 + 1;
        }
        if (i2 >= 0 && i2 < size4) {
            return arrayList.get(i2);
        }
        int i3 = i2 - size4;
        if (i3 <= 0 || i3 > size3) {
            return null;
        }
        return jz9Var.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        this.d.clear();
        this.I.clear();
        this.e.clear();
        if (this.r) {
            this.f.g(null, true, false, this.s, this.w, this.y, this.x, 0, 0);
        }
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Timer timer2 = new Timer();
        this.n = timer2;
        timer2.schedule(new ty2(this, str, (byte) 3), 200L, 300L);
    }

    @Override // xa9
    public final int b() {
        jz9 jz9Var = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = jz9Var.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = jz9Var.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // xa9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof tv2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int z1;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                p75 p75Var = (p75) view;
                if (i == this.K) {
                    p75Var.setText(xd6.M0(2131748853, null));
                    return;
                } else if (E(i) == null) {
                    p75Var.setText(xd6.M0(2131749298, null));
                    return;
                } else {
                    p75Var.setText(xd6.M0(2131747002, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    tv2 tv2Var = (tv2) E(i);
                    ((qy8) view).z(tv2Var, null, wv2.m(0, tv2Var.i, tv2Var.j), irb.l(new StringBuilder("+"), (String) tv2Var.g.get(0), ka8.f()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            pob pobVar = (pob) view;
            pobVar.g(-1, xrb.o6);
            pobVar.k(xd6.a0(null, null, 2131754445, ka8.f().e("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = jfc.p(user);
                if (str != null && this.J != null && !str.toLowerCase().contains(this.J.toLowerCase()) && user.usernames != null) {
                    for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                        TLRPC.TL_username tL_username = user.usernames.get(i3);
                        if (tL_username != null && tL_username.active && tL_username.username.toLowerCase().contains(this.J.toLowerCase())) {
                            str = tL_username.username;
                        }
                    }
                }
                j = user.id;
                z = user.self;
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = gd2.K(chat, false);
                j = chat.id;
                z = false;
            } else {
                j = 0;
                z = false;
                str = null;
            }
            if (i >= this.d.size()) {
                if (i <= this.d.size() || str == null) {
                    charSequence = null;
                    charSequence2 = null;
                } else {
                    String str3 = this.f.c;
                    if (str3 != null && str3.startsWith("@")) {
                        str3 = str3.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append("@");
                        spannableStringBuilder.append((CharSequence) str);
                        if (str3 != null && (z1 = hl.z1(str, str3)) != -1) {
                            int length = str3.length();
                            if (z1 == 0) {
                                length++;
                            } else {
                                z1++;
                            }
                            spannableStringBuilder.setSpan(new kp4(xrb.q6, null), z1, length + z1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                qy8 qy8Var = (qy8) view;
                if (z) {
                }
                qy8Var.z(tLObject, null, charSequence, charSequence2, false, z);
                qy8Var.y(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                qy8 qy8Var2 = (qy8) view;
                if (z) {
                    charSequence = xd6.M0(2131745621, null);
                }
                qy8Var2.z(tLObject, null, charSequence, charSequence2, false, z);
                qy8Var2.y(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            qy8 qy8Var22 = (qy8) view;
            if (z) {
            }
            qy8Var22.z(tLObject, null, charSequence, charSequence2, false, z);
            qy8Var22.y(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        qy8 qy8Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            qy8 qy8Var2 = new qy8(context, null);
            qy8Var2.O0 = true;
            qy8Var2.G0 = true;
            qy8Var = qy8Var2;
        } else if (i == 1) {
            p75 p75Var = new p75(26, null, context);
            p75Var.setNoBackground(true);
            qy8Var = p75Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new a72(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new pob(16, context, false);
                } else {
                    ul4 ul4Var = new ul4(context, null);
                    ul4Var.setIsSingleCell(true);
                    ul4Var.setViewType(29);
                    vsb.h(xrb.d6, null, ul4Var);
                    qy8Var = ul4Var;
                }
                return new ba9(view);
            }
            qy8 qy8Var3 = new qy8(context, null);
            qy8Var3.O0 = true;
            qy8Var3.G0 = true;
            qy8Var = qy8Var3;
        }
        view = qy8Var;
        return new ba9(view);
    }
}
