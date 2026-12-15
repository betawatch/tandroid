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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class f4a extends zf9 {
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
    public m4a f;
    public ro6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        m4a m4aVar = this.f;
        int size3 = m4aVar.e.size();
        ArrayList arrayList = m4aVar.j;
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
        return m4aVar.e.get(i3 - 1);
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
        timer2.schedule(new z03(this, str, (byte) 3), 200L, 300L);
    }

    @Override // fg9
    public final int b() {
        m4a m4aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = m4aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = m4aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // fg9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof yx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int B1;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                sb5 sb5Var = (sb5) view;
                if (i == this.K) {
                    sb5Var.setText(fi6.M0(2131748828, null));
                    return;
                } else if (E(i) == null) {
                    sb5Var.setText(fi6.M0(2131749273, null));
                    return;
                } else {
                    sb5Var.setText(fi6.M0(2131746925, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    yx2 yx2Var = (yx2) E(i);
                    ((d49) view).z(yx2Var, null, by2.m(0, yx2Var.i, yx2Var.j), c4c.k(new StringBuilder("+"), (String) yx2Var.g.get(0), sf8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            pub pubVar = (pub) view;
            pubVar.g(-1, vxb.i6);
            pubVar.k(fi6.a0(null, null, 2131754445, sf8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = klc.p(user);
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
                        if (str3 != null && (B1 = bm.B1(str, str3)) != -1) {
                            int length = str3.length();
                            if (B1 == 0) {
                                length++;
                            } else {
                                B1++;
                            }
                            spannableStringBuilder.setSpan(new cs4(vxb.k6, null), B1, length + B1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                d49 d49Var = (d49) view;
                if (z) {
                }
                d49Var.z(tLObject, null, charSequence, charSequence2, false, z);
                d49Var.y(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                d49 d49Var2 = (d49) view;
                if (z) {
                    charSequence = fi6.M0(2131745541, null);
                }
                d49Var2.z(tLObject, null, charSequence, charSequence2, false, z);
                d49Var2.y(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            d49 d49Var22 = (d49) view;
            if (z) {
            }
            d49Var22.z(tLObject, null, charSequence, charSequence2, false, z);
            d49Var22.y(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        d49 d49Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            d49 d49Var2 = new d49(context, null);
            d49Var2.N0 = true;
            d49Var2.F0 = true;
            d49Var = d49Var2;
        } else if (i == 1) {
            sb5 sb5Var = new sb5(26, null, context);
            sb5Var.setNoBackground(true);
            d49Var = sb5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new n82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new pub(16, context, false);
                } else {
                    oo4 oo4Var = new oo4(context, null);
                    oo4Var.setIsSingleCell(true);
                    oo4Var.setViewType(29);
                    xyb.h(vxb.X5, null, oo4Var);
                    d49Var = oo4Var;
                }
                return new kf9(view);
            }
            d49 d49Var3 = new d49(context, null);
            d49Var3.N0 = true;
            d49Var3.F0 = true;
            d49Var = d49Var3;
        }
        view = d49Var;
        return new kf9(view);
    }
}
