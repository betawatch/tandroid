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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class v0a extends lc9 {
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
    public c1a f;
    public bm6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        c1a c1aVar = this.f;
        int size3 = c1aVar.e.size();
        ArrayList arrayList = c1aVar.j;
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
        return c1aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        timer2.schedule(new g03((fw2) this, str, (byte) 3), 200L, 300L);
    }

    @Override // sc9
    public final int b() {
        c1a c1aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = c1aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = c1aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // sc9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof gx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int A1;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                i95 i95Var = (i95) view;
                if (i == this.K) {
                    i95Var.setText(qf6.M0(2131748853, null));
                    return;
                } else if (E(i) == null) {
                    i95Var.setText(qf6.M0(2131749298, null));
                    return;
                } else {
                    i95Var.setText(qf6.M0(2131746997, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    gx2 gx2Var = (gx2) E(i);
                    ((m09) view).y(gx2Var, null, jx2.m(0, gx2Var.i, gx2Var.j), zzb.k(new StringBuilder("+"), (String) gx2Var.g.get(0), fc8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            qqb qqbVar = (qqb) view;
            qqbVar.g(-1, wtb.o6);
            qqbVar.k(qf6.a0(null, null, 2131754445, fc8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = mhc.p(user);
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
                str = oe2.K(chat, false);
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
                            spannableStringBuilder.setSpan(new br4(wtb.q6, null), A1, length + A1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                m09 m09Var = (m09) view;
                if (z) {
                }
                m09Var.y(tLObject, null, charSequence, charSequence2, false, z);
                m09Var.x(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                m09 m09Var2 = (m09) view;
                if (z) {
                    charSequence = qf6.M0(2131745613, null);
                }
                m09Var2.y(tLObject, null, charSequence, charSequence2, false, z);
                m09Var2.x(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            m09 m09Var22 = (m09) view;
            if (z) {
            }
            m09Var22.y(tLObject, null, charSequence, charSequence2, false, z);
            m09Var22.x(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        m09 m09Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            m09 m09Var2 = new m09(context, null);
            m09Var2.O0 = true;
            m09Var2.G0 = true;
            m09Var = m09Var2;
        } else if (i == 1) {
            i95 i95Var = new i95(26, null, context);
            i95Var.setNoBackground(true);
            m09Var = i95Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new i82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new qqb(16, context, false);
                } else {
                    mn4 mn4Var = new mn4(context, null);
                    mn4Var.setIsSingleCell(true);
                    mn4Var.setViewType(29);
                    uub.h(wtb.d6, null, mn4Var);
                    m09Var = mn4Var;
                }
                return new wb9(view);
            }
            m09 m09Var3 = new m09(context, null);
            m09Var3.O0 = true;
            m09Var3.G0 = true;
            m09Var = m09Var3;
        }
        view = m09Var;
        return new wb9(view);
    }
}
