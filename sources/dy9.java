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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class dy9 extends t99 {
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
    public ky9 f;
    public zj6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        ky9 ky9Var = this.f;
        int size3 = ky9Var.e.size();
        ArrayList arrayList = ky9Var.j;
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
        return ky9Var.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            fd4.g(e, true);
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
        timer2.schedule(new oz2(this, str, (byte) 3), 200L, 300L);
    }

    @Override // aa9
    public final int b() {
        ky9 ky9Var = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = ky9Var.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = ky9Var.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // aa9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof ow2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int y1;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                h75 h75Var = (h75) view;
                if (i == this.K) {
                    h75Var.setText(nd6.M0(2131748829, null));
                    return;
                } else if (E(i) == null) {
                    h75Var.setText(nd6.M0(2131749274, null));
                    return;
                } else {
                    h75Var.setText(nd6.M0(2131746978, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    ow2 ow2Var = (ow2) E(i);
                    ((rx8) view).z(ow2Var, null, rw2.m(0, ow2Var.i, ow2Var.j), yqb.k(new StringBuilder("+"), (String) ow2Var.g.get(0), o98.f()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            tnb tnbVar = (tnb) view;
            tnbVar.g(-1, brb.o6);
            tnbVar.k(nd6.a0(null, null, 2131754445, o98.f().e("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = nec.p(user);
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
                str = de2.K(chat, false);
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
                        if (str3 != null && (y1 = hm.y1(str, str3)) != -1) {
                            int length = str3.length();
                            if (y1 == 0) {
                                length++;
                            } else {
                                y1++;
                            }
                            spannableStringBuilder.setSpan(new kp4(brb.q6, null), y1, length + y1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                rx8 rx8Var = (rx8) view;
                if (z) {
                }
                rx8Var.z(tLObject, null, charSequence, charSequence2, false, z);
                rx8Var.y(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                rx8 rx8Var2 = (rx8) view;
                if (z) {
                    charSequence = nd6.M0(2131745597, null);
                }
                rx8Var2.z(tLObject, null, charSequence, charSequence2, false, z);
                rx8Var2.y(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            rx8 rx8Var22 = (rx8) view;
            if (z) {
            }
            rx8Var22.z(tLObject, null, charSequence, charSequence2, false, z);
            rx8Var22.y(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        rx8 rx8Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            rx8 rx8Var2 = new rx8(context, null);
            rx8Var2.O0 = true;
            rx8Var2.G0 = true;
            rx8Var = rx8Var2;
        } else if (i == 1) {
            h75 h75Var = new h75(26, null, context);
            h75Var.setNoBackground(true);
            rx8Var = h75Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new w72(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new tnb(16, context, false);
                } else {
                    xl4 xl4Var = new xl4(context, null);
                    xl4Var.setIsSingleCell(true);
                    xl4Var.setViewType(29);
                    asb.h(brb.d6, null, xl4Var);
                    rx8Var = xl4Var;
                }
                return new e99(view);
            }
            rx8 rx8Var3 = new rx8(context, null);
            rx8Var3.O0 = true;
            rx8Var3.G0 = true;
            rx8Var = rx8Var3;
        }
        view = rx8Var;
        return new e99(view);
    }
}
