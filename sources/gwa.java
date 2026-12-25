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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gwa extends tn9 {
    public int K;
    public fwa L;
    public int N;
    public final /* synthetic */ jwa O;
    public final Context c;
    public final ewa e;
    public dwa f;
    public dwa h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int H = -1;
    public int I = -1;
    public int J = -1;
    public boolean M = false;

    public gwa(jwa jwaVar, Context context) {
        this.O = jwaVar;
        this.c = context;
        ewa ewaVar = new ewa(false);
        this.e = ewaVar;
        ewaVar.a = new ef9(this, (byte) 13);
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            dwa dwaVar = this.h;
            if (dwaVar != null) {
                cn.r(dwaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.O.z0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.O.D0();
                this.r = -1;
                this.M = false;
            } else {
                this.M = true;
                int i = this.r + 1;
                this.r = i;
                this.O.K1.e(true, true);
                nv3 nv3Var = Utilities.g;
                dwa dwaVar2 = new dwa(this, str, i, b);
                this.f = dwaVar2;
                nv3Var.c(dwaVar2, 300L);
            }
            this.O.z0(false);
        }
    }

    @Override // zn9
    public final int b() {
        this.K = 0;
        this.x = -1;
        this.y = -1;
        this.I = -1;
        this.J = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.K;
        if (!isEmpty) {
            int i2 = i + 1;
            this.K = i2;
            this.H = i;
            int size = this.e.d.size() + this.d.size() + i2;
            this.K = size;
            if (size == 1) {
                this.H = -1;
                this.K = 0;
                this.N = 0;
                return 0;
            }
            int i3 = size + 1;
            this.K = i3;
            this.J = size;
            this.N = i3;
            return i3;
        }
        this.H = i;
        this.K = i + 2;
        this.x = i + 1;
        jwa jwaVar = this.O;
        if (jwaVar.y2.size() > 0) {
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.y = i4;
            this.I = i5;
            this.K = jwaVar.y2.size() + i5;
        }
        int i6 = this.K;
        int i7 = i6 + 1;
        this.K = i7;
        this.J = i6;
        this.N = i7;
        return i7;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == this.J) {
            return 4;
        }
        if (i == this.H) {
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
    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int C1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int C12;
        jwa jwaVar = this.O;
        jv6 jv6Var = jwaVar.O1;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((un9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ewa ewaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                yva yvaVar = (yva) arrayList.get(i3);
                j2 = yvaVar.a.id;
                str2 = yvaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) ewaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = h03.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = ewaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (C1 = cn.C1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new dx4(d7c.k6, jwaVar.K0), C1, str3.length() + C1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof ub9) {
                ub9 ub9Var = (ub9) view;
                ub9Var.v(tLObject3, null, str2, null, false, false);
                ub9Var.P = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof mwa) {
                    ((mwa) view).c(j2, jv6Var.h(j2) >= 0, str4);
                    return;
                }
                return;
            }
        }
        int i4 = this.I;
        if (i4 < 0 || i < i4) {
            tLObject = null;
            charSequence = null;
            tL_encryptedChat = null;
            j3 = 0;
        } else {
            TLObject tLObject4 = ((bs3) jwaVar.y2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = h03.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User b2 = cq7.w1(jwaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                    if (b2 != null) {
                        j3 = b2.id;
                        m = h03.m(0, b2.first_name, b2.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = ewaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (C12 = cn.C1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new dx4(d7c.k6, jwaVar.K0), C12, str5.length() + C12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof ub9) {
            ub9 ub9Var2 = (ub9) view;
            ub9Var2.v(tLObject, tL_encryptedChat, charSequence, null, false, false);
            ub9Var2.P = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof mwa) {
                ((mwa) view).c(j3, jv6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        jwa jwaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                t7c t7cVar = new t7c(context, jwaVar.K0, (byte) 11);
                t7cVar.setItemAnimator(null);
                t7cVar.setLayoutAnimation(null);
                au auVar = new au((byte) 17);
                auVar.i1(0);
                t7cVar.setLayoutManager(auVar);
                fwa fwaVar = new fwa(this, context, jwaVar.a, jwaVar.K0);
                this.L = fwaVar;
                t7cVar.setAdapter(fwaVar);
                t7cVar.setOnItemClickListener(new nf9(this, (byte) 10));
                view2 = t7cVar;
            } else if (i == 3) {
                rh5 rh5Var = new rh5(context, jwaVar.K0);
                rh5Var.setTextColor(d7c.Z6);
                f8c.h(d7c.Y6, jwaVar.K0, rh5Var);
                rh5Var.setText(uo6.M0(2131745934, null));
                view = rh5Var;
            } else if (i == 4) {
                view2 = new a79((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new ho9(-1, cn.M((!jwaVar.b2 || jwaVar.i2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View mwaVar = new mwa(0, jwaVar.K0, context);
                mwaVar.setLayoutParams(new ho9(-1, cn.M(100.0f)));
                view = mwaVar;
            }
            view = view2;
        } else {
            ub9 ub9Var = new ub9(context, jwaVar.K0);
            ub9Var.I0 = true;
            ub9Var.p0 = true;
            view = ub9Var;
        }
        return new en9(view);
    }
}
