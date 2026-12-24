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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class f6a extends ai9 {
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
    public m6a f;
    public kp6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        m6a m6aVar = this.f;
        int size3 = m6aVar.e.size();
        ArrayList arrayList = m6aVar.j;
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
        return m6aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
        timer2.schedule(new w03(this, str, (byte) 3), 200L, 300L);
    }

    @Override // gi9
    public final int b() {
        m6a m6aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = m6aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = m6aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // gi9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof vx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ec5 ec5Var = (ec5) view;
                if (i == this.K) {
                    ec5Var.setText(wi6.M0(2131748779, null));
                    return;
                } else if (E(i) == null) {
                    ec5Var.setText(wi6.M0(2131749224, null));
                    return;
                } else {
                    ec5Var.setText(wi6.M0(2131746876, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    vx2 vx2Var = (vx2) E(i);
                    ((d69) view).x(vx2Var, null, yx2.m(0, vx2Var.i, vx2Var.j), m0c.k(new StringBuilder("+"), (String) vx2Var.g.get(0), mh8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            gxb gxbVar = (gxb) view;
            gxbVar.g(-1, p0c.i6);
            gxbVar.k(wi6.a0(null, null, 2131754445, mh8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = moc.p(user);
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
                str = bf2.K(chat, false);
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
                        if (str3 != null && (C1 = bm.C1(str, str3)) != -1) {
                            int length = str3.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new fs4(p0c.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                d69 d69Var = (d69) view;
                if (z) {
                }
                d69Var.x(tLObject, null, charSequence, charSequence2, false, z);
                d69Var.v(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                d69 d69Var2 = (d69) view;
                if (z) {
                    charSequence = wi6.M0(2131745491, null);
                }
                d69Var2.x(tLObject, null, charSequence, charSequence2, false, z);
                d69Var2.v(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            d69 d69Var22 = (d69) view;
            if (z) {
            }
            d69Var22.x(tLObject, null, charSequence, charSequence2, false, z);
            d69Var22.v(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        d69 d69Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            d69 d69Var2 = new d69(context, null);
            d69Var2.N0 = true;
            d69Var2.F0 = true;
            d69Var = d69Var2;
        } else if (i == 1) {
            ec5 ec5Var = new ec5(26, null, context);
            ec5Var.setNoBackground(true);
            d69Var = ec5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new i82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new gxb(16, context, false);
                } else {
                    po4 po4Var = new po4(context, null);
                    po4Var.setIsSingleCell(true);
                    po4Var.setViewType(29);
                    r1c.h(p0c.X5, null, po4Var);
                    d69Var = po4Var;
                }
                return new lh9(view);
            }
            d69 d69Var3 = new d69(context, null);
            d69Var3.N0 = true;
            d69Var3.F0 = true;
            d69Var = d69Var3;
        }
        view = d69Var;
        return new lh9(view);
    }
}
