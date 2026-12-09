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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class i3a extends gf9 {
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
    public p3a f;
    public wn6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        p3a p3aVar = this.f;
        int size3 = p3aVar.e.size();
        ArrayList arrayList = p3aVar.j;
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
        return p3aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
        timer2.schedule(new p03(this, str, (byte) 3), 200L, 300L);
    }

    @Override // mf9
    public final int b() {
        p3a p3aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = p3aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = p3aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // mf9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof px2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int B1;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                bb5 bb5Var = (bb5) view;
                if (i == this.K) {
                    bb5Var.setText(kh6.M0(2131748845, null));
                    return;
                } else if (E(i) == null) {
                    bb5Var.setText(kh6.M0(2131749290, null));
                    return;
                } else {
                    bb5Var.setText(kh6.M0(2131746949, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    px2 px2Var = (px2) E(i);
                    ((m39) view).x(px2Var, null, sx2.m(0, px2Var.i, px2Var.j), kwb.k(new StringBuilder("+"), (String) px2Var.g.get(0), ze8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            gtb gtbVar = (gtb) view;
            gtbVar.g(-1, nwb.o6);
            gtbVar.k(kh6.a0(null, null, 2131754445, ze8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = bkc.p(user);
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
                str = we2.K(chat, false);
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
                            spannableStringBuilder.setSpan(new rr4(nwb.q6, null), B1, length + B1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                m39 m39Var = (m39) view;
                if (z) {
                }
                m39Var.x(tLObject, null, charSequence, charSequence2, false, z);
                m39Var.w(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                m39 m39Var2 = (m39) view;
                if (z) {
                    charSequence = kh6.M0(2131745565, null);
                }
                m39Var2.x(tLObject, null, charSequence, charSequence2, false, z);
                m39Var2.w(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            m39 m39Var22 = (m39) view;
            if (z) {
            }
            m39Var22.x(tLObject, null, charSequence, charSequence2, false, z);
            m39Var22.w(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        m39 m39Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            m39 m39Var2 = new m39(context, null);
            m39Var2.N0 = true;
            m39Var2.F0 = true;
            m39Var = m39Var2;
        } else if (i == 1) {
            bb5 bb5Var = new bb5(26, null, context);
            bb5Var.setNoBackground(true);
            m39Var = bb5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new q82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new gtb(16, context, false);
                } else {
                    bo4 bo4Var = new bo4(context, null);
                    bo4Var.setIsSingleCell(true);
                    bo4Var.setViewType(29);
                    lxb.h(nwb.d6, null, bo4Var);
                    m39Var = bo4Var;
                }
                return new re9(view);
            }
            m39 m39Var3 = new m39(context, null);
            m39Var3.N0 = true;
            m39Var3.F0 = true;
            m39Var = m39Var3;
        }
        view = m39Var;
        return new re9(view);
    }
}
