// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nla extends be9 {
    public int H;
    public mla I;
    public int K;
    public final /* synthetic */ qla L;
    public final Context c;
    public final lla e;
    public kla f;
    public kla h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public boolean J = false;

    public nla(qla qlaVar, Context context) {
        this.L = qlaVar;
        this.c = context;
        lla llaVar = new lla(false);
        this.e = llaVar;
        llaVar.a = new n59((Object) this, (byte) 13);
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            kla klaVar = this.h;
            if (klaVar != null) {
                ul.r(klaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.L.y0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.L.C0();
                this.r = -1;
                this.J = false;
            } else {
                this.J = true;
                int i = this.r + 1;
                this.r = i;
                this.L.H1.e(true, true);
                ar3 ar3Var = Utilities.g;
                kla klaVar2 = new kla(this, str, i, b);
                this.f = klaVar2;
                ar3Var.c(klaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // ie9
    public final int b() {
        this.H = 0;
        this.x = -1;
        this.y = -1;
        this.F = -1;
        this.G = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.H;
        if (!isEmpty) {
            int i2 = i + 1;
            this.H = i2;
            this.E = i;
            int size = this.e.d.size() + this.d.size() + i2;
            this.H = size;
            if (size == 1) {
                this.E = -1;
                this.H = 0;
                this.K = 0;
                return 0;
            }
            int i3 = size + 1;
            this.H = i3;
            this.G = size;
            this.K = i3;
            return i3;
        }
        this.E = i;
        this.H = i + 2;
        this.x = i + 1;
        qla qlaVar = this.L;
        if (qlaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = qlaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == this.G) {
            return 4;
        }
        if (i == this.E) {
            return 1;
        }
        if (i == this.x) {
            return 2;
        }
        if (i == this.y) {
            return 3;
        }
        return TextUtils.isEmpty(this.n) ? 0 : 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.text.SpannableStringBuilder] */
    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int A1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int A12;
        qla qlaVar = this.L;
        qm6 qm6Var = qlaVar.L1;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((ce9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        lla llaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                fla flaVar = (fla) arrayList.get(i3);
                j2 = flaVar.a.id;
                str2 = flaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) llaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = nx2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = llaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (A1 = ul.A1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new lr4(svb.q6, qlaVar.H0), A1, str3.length() + A1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof c29) {
                c29 c29Var = (c29) view;
                c29Var.z(tLObject3, null, str2, null, false, false);
                c29Var.M = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof tla) {
                    ((tla) view).c(j2, qm6Var.h(j2) >= 0, str4);
                    return;
                }
                return;
            }
        }
        int i4 = this.F;
        if (i4 < 0 || i < i4) {
            tLObject = null;
            charSequence = null;
            tL_encryptedChat = null;
            j3 = 0;
        } else {
            TLObject tLObject4 = ((vn3) qlaVar.v2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = nx2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = qh7.s1(qlaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = nx2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = llaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (A12 = ul.A1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new lr4(svb.q6, qlaVar.H0), A12, str5.length() + A12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof c29) {
            c29 c29Var2 = (c29) view;
            c29Var2.z(tLObject, tL_encryptedChat, charSequence, null, false, false);
            c29Var2.M = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof tla) {
                ((tla) view).c(j3, qm6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        qla qlaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                iwb iwbVar = new iwb(context, qlaVar.H0, (byte) 11);
                iwbVar.setItemAnimator(null);
                iwbVar.setLayoutAnimation(null);
                rs rsVar = new rs((byte) 17);
                rsVar.i1(0);
                iwbVar.setLayoutManager(rsVar);
                mla mlaVar = new mla(this, context, qlaVar.a, qlaVar.H0);
                this.I = mlaVar;
                iwbVar.setAdapter(mlaVar);
                iwbVar.setOnItemClickListener(new ua9(this, (byte) 8));
                view2 = iwbVar;
            } else if (i == 3) {
                w95 w95Var = new w95(context, qlaVar.H0);
                w95Var.setTextColor(svb.f7);
                qwb.h(svb.e7, qlaVar.H0, w95Var);
                w95Var.setText(fg6.M0(2131746045, null));
                view = w95Var;
            } else if (i == 4) {
                view2 = new ox8((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new qe9(-1, ul.M((!qlaVar.Y1 || qlaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View tlaVar = new tla(0, qlaVar.H0, context);
                tlaVar.setLayoutParams(new qe9(-1, ul.M(100.0f)));
                view = tlaVar;
            }
            view = view2;
        } else {
            c29 c29Var = new c29(context, qlaVar.H0);
            c29Var.F0 = true;
            c29Var.m0 = true;
            view = c29Var;
        }
        return new md9(view);
    }
}
