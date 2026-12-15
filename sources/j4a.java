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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class j4a extends dg9 {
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
    public q4a f;
    public uo6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        q4a q4aVar = this.f;
        int size3 = q4aVar.e.size();
        ArrayList arrayList = q4aVar.j;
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
        return q4aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            cg4.g(e, true);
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

    @Override // jg9
    public final int b() {
        q4a q4aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = q4aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = q4aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // jg9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof yx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int B1;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                vb5 vb5Var = (vb5) view;
                if (i == this.K) {
                    vb5Var.setText(ii6.M0(2131748828, null));
                    return;
                } else if (E(i) == null) {
                    vb5Var.setText(ii6.M0(2131749273, null));
                    return;
                } else {
                    vb5Var.setText(ii6.M0(2131746925, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    yx2 yx2Var = (yx2) E(i);
                    ((h49) view).z(yx2Var, null, by2.m(0, yx2Var.i, yx2Var.j), l4c.k(new StringBuilder("+"), (String) yx2Var.g.get(0), wf8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            yub yubVar = (yub) view;
            yubVar.g(-1, eyb.i6);
            yubVar.k(ii6.a0(null, null, 2131754445, wf8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = tlc.p(user);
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
                            spannableStringBuilder.setSpan(new fs4(eyb.k6, null), B1, length + B1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                h49 h49Var = (h49) view;
                if (z) {
                }
                h49Var.z(tLObject, null, charSequence, charSequence2, false, z);
                h49Var.y(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                h49 h49Var2 = (h49) view;
                if (z) {
                    charSequence = ii6.M0(2131745541, null);
                }
                h49Var2.z(tLObject, null, charSequence, charSequence2, false, z);
                h49Var2.y(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            h49 h49Var22 = (h49) view;
            if (z) {
            }
            h49Var22.z(tLObject, null, charSequence, charSequence2, false, z);
            h49Var22.y(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        h49 h49Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            h49 h49Var2 = new h49(context, null);
            h49Var2.N0 = true;
            h49Var2.F0 = true;
            h49Var = h49Var2;
        } else if (i == 1) {
            vb5 vb5Var = new vb5(26, null, context);
            vb5Var.setNoBackground(true);
            h49Var = vb5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new n82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new yub(16, context, false);
                } else {
                    ro4 ro4Var = new ro4(context, null);
                    ro4Var.setIsSingleCell(true);
                    ro4Var.setViewType(29);
                    gzb.h(eyb.X5, null, ro4Var);
                    h49Var = ro4Var;
                }
                return new of9(view);
            }
            h49 h49Var3 = new h49(context, null);
            h49Var3.N0 = true;
            h49Var3.F0 = true;
            h49Var = h49Var3;
        }
        view = h49Var;
        return new of9(view);
    }
}
