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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gxa extends to9 {
    public int K;
    public fxa L;
    public int N;
    public final /* synthetic */ jxa O;
    public final Context c;
    public final exa e;
    public dxa f;
    public dxa h;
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

    public gxa(jxa jxaVar, Context context) {
        this.O = jxaVar;
        this.c = context;
        exa exaVar = new exa(false);
        this.e = exaVar;
        exaVar.a = new eg9(this, (byte) 13);
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            dxa dxaVar = this.h;
            if (dxaVar != null) {
                cn.r(dxaVar);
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
                pv3 pv3Var = Utilities.g;
                dxa dxaVar2 = new dxa(this, str, i, b);
                this.f = dxaVar2;
                pv3Var.c(dxaVar2, 300L);
            }
            this.O.z0(false);
        }
    }

    @Override // zo9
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
        jxa jxaVar = this.O;
        if (jxaVar.y2.size() > 0) {
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.y = i4;
            this.I = i5;
            this.K = jxaVar.y2.size() + i5;
        }
        int i6 = this.K;
        int i7 = i6 + 1;
        this.K = i7;
        this.J = i6;
        this.N = i7;
        return i7;
    }

    @Override // zo9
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
    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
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
        jxa jxaVar = this.O;
        mv6 mv6Var = jxaVar.O1;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((uo9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        exa exaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                ywa ywaVar = (ywa) arrayList.get(i3);
                j2 = ywaVar.a.id;
                str2 = ywaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) exaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = j03.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = exaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (C1 = cn.C1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new fx4(l8c.k6, jxaVar.K0), C1, str3.length() + C1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof tc9) {
                tc9 tc9Var = (tc9) view;
                tc9Var.v(tLObject3, null, str2, null, false, false);
                tc9Var.P = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof mxa) {
                    ((mxa) view).c(j2, mv6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((ds3) jxaVar.y2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = j03.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User a2 = pq7.v1(jxaVar.a).a2(Long.valueOf(tL_encryptedChat2.user_id));
                    if (a2 != null) {
                        j3 = a2.id;
                        m = j03.m(0, a2.first_name, a2.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = exaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (C12 = cn.C1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new fx4(l8c.k6, jxaVar.K0), C12, str5.length() + C12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof tc9) {
            tc9 tc9Var2 = (tc9) view;
            tc9Var2.v(tLObject, tL_encryptedChat, charSequence, null, false, false);
            tc9Var2.P = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof mxa) {
                ((mxa) view).c(j3, mv6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        jxa jxaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                b9c b9cVar = new b9c(context, jxaVar.K0, (byte) 11);
                b9cVar.setItemAnimator(null);
                b9cVar.setLayoutAnimation(null);
                au auVar = new au((byte) 17);
                auVar.i1(0);
                b9cVar.setLayoutManager(auVar);
                fxa fxaVar = new fxa(this, context, jxaVar.a, jxaVar.K0);
                this.L = fxaVar;
                b9cVar.setAdapter(fxaVar);
                b9cVar.setOnItemClickListener(new ng9(this, (byte) 10));
                view2 = b9cVar;
            } else if (i == 3) {
                vh5 vh5Var = new vh5(context, jxaVar.K0);
                vh5Var.setTextColor(l8c.Z6);
                n9c.h(l8c.Y6, jxaVar.K0, vh5Var);
                vh5Var.setText(xo6.M0(2131745931, null));
                view = vh5Var;
            } else if (i == 4) {
                view2 = new x79((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new hp9(-1, cn.M((!jxaVar.b2 || jxaVar.i2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View mxaVar = new mxa(0, jxaVar.K0, context);
                mxaVar.setLayoutParams(new hp9(-1, cn.M(100.0f)));
                view = mxaVar;
            }
            view = view2;
        } else {
            tc9 tc9Var = new tc9(context, jxaVar.K0);
            tc9Var.I0 = true;
            tc9Var.p0 = true;
            view = tc9Var;
        }
        return new eo9(view);
    }
}
