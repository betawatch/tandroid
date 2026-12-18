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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class bca extends an9 {
    public boolean H;
    public int I;
    public int J;
    public ArrayList K;
    public ArrayList L;
    public String M;
    public int N;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public ica f;
    public cu6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        ica icaVar = this.f;
        int size3 = icaVar.e.size();
        ArrayList arrayList = icaVar.j;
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
                return this.L.get(i2 - 1);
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
        return icaVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        this.d.clear();
        this.L.clear();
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
        timer2.schedule(new e23(this, str, (byte) 3), 200L, 300L);
    }

    @Override // gn9
    public final int b() {
        ica icaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = icaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = icaVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // gn9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof dz2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int B1;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                og5 og5Var = (og5) view;
                if (i == this.N) {
                    og5Var.setText(on6.M0(2131748792, null));
                    return;
                } else if (E(i) == null) {
                    og5Var.setText(on6.M0(2131749237, null));
                    return;
                } else {
                    og5Var.setText(on6.M0(2131746889, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    dz2 dz2Var = (dz2) E(i);
                    ((cb9) view).x(dz2Var, null, gz2.m(0, dz2Var.i, dz2Var.j), cyb.i(new StringBuilder("+"), (String) dz2Var.g.get(0), om8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            b3c b3cVar = (b3c) view;
            b3cVar.g(-1, j6c.i6);
            b3cVar.k(on6.a0(null, null, 2131754445, om8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = muc.p(user);
                if (str != null && this.M != null && !str.toLowerCase().contains(this.M.toLowerCase()) && user.usernames != null) {
                    for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                        TLRPC.TL_username tL_username = user.usernames.get(i3);
                        if (tL_username != null && tL_username.active && tL_username.username.toLowerCase().contains(this.M.toLowerCase())) {
                            str = tL_username.username;
                        }
                    }
                }
                j = user.id;
                z = user.self;
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = dg2.K(chat, false);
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
                        if (str3 != null && (B1 = cm.B1(str, str3)) != -1) {
                            int length = str3.length();
                            if (B1 == 0) {
                                length++;
                            } else {
                                B1++;
                            }
                            spannableStringBuilder.setSpan(new bw4(j6c.k6, null), B1, length + B1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                cb9 cb9Var = (cb9) view;
                if (z) {
                }
                cb9Var.x(tLObject, null, charSequence, charSequence2, false, z);
                cb9Var.w(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                cb9 cb9Var2 = (cb9) view;
                if (z) {
                    charSequence = on6.M0(2131745505, null);
                }
                cb9Var2.x(tLObject, null, charSequence, charSequence2, false, z);
                cb9Var2.w(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            cb9 cb9Var22 = (cb9) view;
            if (z) {
            }
            cb9Var22.x(tLObject, null, charSequence, charSequence2, false, z);
            cb9Var22.w(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        cb9 cb9Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            cb9 cb9Var2 = new cb9(context, null);
            cb9Var2.Q0 = true;
            cb9Var2.I0 = true;
            cb9Var = cb9Var2;
        } else if (i == 1) {
            og5 og5Var = new og5(26, null, context);
            og5Var.setNoBackground(true);
            cb9Var = og5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new q92(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new b3c(16, context, false);
                } else {
                    js4 js4Var = new js4(context, null);
                    js4Var.setIsSingleCell(true);
                    js4Var.setViewType(29);
                    m7c.h(j6c.X5, null, js4Var);
                    cb9Var = js4Var;
                }
                return new lm9(view);
            }
            cb9 cb9Var3 = new cb9(context, null);
            cb9Var3.Q0 = true;
            cb9Var3.I0 = true;
            cb9Var = cb9Var3;
        }
        view = cb9Var;
        return new lm9(view);
    }
}
