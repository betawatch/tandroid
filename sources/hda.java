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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class hda extends no9 {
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
    public oda f;
    public fv6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.L.size();
        oda odaVar = this.f;
        int size3 = odaVar.e.size();
        ArrayList arrayList = odaVar.j;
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
        return odaVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
        timer2.schedule(new y23(this, str, (byte) 3), 200L, 300L);
    }

    @Override // to9
    public final int b() {
        oda odaVar = this.f;
        this.N = -1;
        int size = this.d.size();
        if (!this.L.isEmpty()) {
            this.N = size;
            size += this.L.size() + 1;
        }
        int size2 = odaVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = odaVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // to9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof yz2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int C1;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                mh5 mh5Var = (mh5) view;
                if (i == this.N) {
                    mh5Var.setText(qo6.M0(2131748749, null));
                    return;
                } else if (E(i) == null) {
                    mh5Var.setText(qo6.M0(2131749194, null));
                    return;
                } else {
                    mh5Var.setText(qo6.M0(2131746848, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    yz2 yz2Var = (yz2) E(i);
                    ((pc9) view).t(yz2Var, null, b03.m(0, yz2Var.i, yz2Var.j), ayb.k(new StringBuilder("+"), (String) yz2Var.g.get(0), wn8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            hod hodVar = (hod) view;
            hodVar.g(-1, ord.i6);
            hodVar.k(qo6.a0(null, null, 2131754445, wn8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = zfe.p(user);
                if (str != null && this.M != null && !str.toLowerCase().contains(this.M.toLowerCase()) && user.usernames != null) {
                    for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                        cgc cgcVar = user.usernames.get(i3);
                        if (cgcVar != null && cgcVar.active && cgcVar.username.toLowerCase().contains(this.M.toLowerCase())) {
                            str = cgcVar.username;
                        }
                    }
                }
                j = user.id;
                z = user.self;
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = yg2.K(chat, false);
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
                        if (str3 != null && (C1 = an.C1(str, str3)) != -1) {
                            int length = str3.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder.setSpan(new zw4(ord.k6, null), C1, length + C1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                pc9 pc9Var = (pc9) view;
                if (z) {
                }
                pc9Var.t(tLObject, null, charSequence, charSequence2, false, z);
                pc9Var.s(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                pc9 pc9Var2 = (pc9) view;
                if (z) {
                    charSequence = qo6.M0(2131745463, null);
                }
                pc9Var2.t(tLObject, null, charSequence, charSequence2, false, z);
                pc9Var2.s(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            pc9 pc9Var22 = (pc9) view;
            if (z) {
            }
            pc9Var22.t(tLObject, null, charSequence, charSequence2, false, z);
            pc9Var22.s(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        pc9 pc9Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            pc9 pc9Var2 = new pc9(context, null);
            pc9Var2.Q0 = true;
            pc9Var2.I0 = true;
            pc9Var = pc9Var2;
        } else if (i == 1) {
            mh5 mh5Var = new mh5(26, null, context);
            mh5Var.setNoBackground(true);
            pc9Var = mh5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new ga2(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new hod(16, context, false);
                } else {
                    it4 it4Var = new it4(context, null);
                    it4Var.setIsSingleCell(true);
                    it4Var.setViewType(29);
                    qsd.h(ord.X5, null, it4Var);
                    pc9Var = it4Var;
                }
                return new yn9(view);
            }
            pc9 pc9Var3 = new pc9(context, null);
            pc9Var3.Q0 = true;
            pc9Var3.I0 = true;
            pc9Var = pc9Var3;
        }
        view = pc9Var;
        return new yn9(view);
    }
}
