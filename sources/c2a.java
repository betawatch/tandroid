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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class c2a extends sd9 {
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
    public j2a f;
    public lm6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        j2a j2aVar = this.f;
        int size3 = j2aVar.e.size();
        ArrayList arrayList = j2aVar.j;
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
        return j2aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
        timer2.schedule(new f03((ew2) this, str, (byte) 3), 200L, 300L);
    }

    @Override // yd9
    public final int b() {
        j2a j2aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = j2aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = j2aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // yd9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof fx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int A1;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                q95 q95Var = (q95) view;
                if (i == this.K) {
                    q95Var.setText(ag6.M0(2131748853, null));
                    return;
                } else if (E(i) == null) {
                    q95Var.setText(ag6.M0(2131749298, null));
                    return;
                } else {
                    q95Var.setText(ag6.M0(2131746957, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    fx2 fx2Var = (fx2) E(i);
                    ((t19) view).x(fx2Var, null, ix2.m(0, fx2Var.i, fx2Var.j), wub.l(new StringBuilder("+"), (String) fx2Var.g.get(0), nd8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            dsb dsbVar = (dsb) view;
            dsbVar.g(-1, lvb.o6);
            dsbVar.k(ag6.a0(null, null, 2131754445, nd8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = bjc.p(user);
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
                str = ne2.K(chat, false);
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
                        if (str3 != null && (A1 = pl.A1(str, str3)) != -1) {
                            int length = str3.length();
                            if (A1 == 0) {
                                length++;
                            } else {
                                A1++;
                            }
                            spannableStringBuilder.setSpan(new jr4(lvb.q6, null), A1, length + A1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                t19 t19Var = (t19) view;
                if (z) {
                }
                t19Var.x(tLObject, null, charSequence, charSequence2, false, z);
                t19Var.w(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                t19 t19Var2 = (t19) view;
                if (z) {
                    charSequence = ag6.M0(2131745573, null);
                }
                t19Var2.x(tLObject, null, charSequence, charSequence2, false, z);
                t19Var2.w(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            t19 t19Var22 = (t19) view;
            if (z) {
            }
            t19Var22.x(tLObject, null, charSequence, charSequence2, false, z);
            t19Var22.w(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        t19 t19Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            t19 t19Var2 = new t19(context, null);
            t19Var2.O0 = true;
            t19Var2.G0 = true;
            t19Var = t19Var2;
        } else if (i == 1) {
            q95 q95Var = new q95(26, null, context);
            q95Var.setNoBackground(true);
            t19Var = q95Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new h82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new dsb(16, context, false);
                } else {
                    vn4 vn4Var = new vn4(context, null);
                    vn4Var.setIsSingleCell(true);
                    vn4Var.setViewType(29);
                    jwb.h(lvb.d6, null, vn4Var);
                    t19Var = vn4Var;
                }
                return new dd9(view);
            }
            t19 t19Var3 = new t19(context, null);
            t19Var3.O0 = true;
            t19Var3.G0 = true;
            t19Var = t19Var3;
        }
        view = t19Var;
        return new dd9(view);
    }
}
