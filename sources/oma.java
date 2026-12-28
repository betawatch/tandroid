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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oma extends jf9 {
    public int K;
    public nma L;
    public int N;
    public final /* synthetic */ rma O;
    public final Context c;
    public final mma e;
    public lma f;
    public lma h;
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

    public oma(rma rmaVar, Context context) {
        this.O = rmaVar;
        this.c = context;
        mma mmaVar = new mma(false);
        this.e = mmaVar;
        mmaVar.a = new f98((Object) this, (byte) 23);
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            lma lmaVar = this.h;
            if (lmaVar != null) {
                nm.r(lmaVar);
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
                is3 is3Var = Utilities.g;
                lma lmaVar2 = new lma(this, str, i, b);
                this.f = lmaVar2;
                is3Var.c(lmaVar2, 300L);
            }
            this.O.z0(false);
        }
    }

    @Override // of9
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
        rma rmaVar = this.O;
        if (rmaVar.y2.size() > 0) {
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.y = i4;
            this.I = i5;
            this.K = rmaVar.y2.size() + i5;
        }
        int i6 = this.K;
        int i7 = i6 + 1;
        this.K = i7;
        this.J = i6;
        this.N = i7;
        return i7;
    }

    @Override // of9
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
    @Override // of9
    public final void t(kg9 kg9Var, int i) {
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
        rma rmaVar = this.O;
        xo6 xo6Var = rmaVar.O1;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((kf9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        mma mmaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                gma gmaVar = (gma) arrayList.get(i3);
                j2 = gmaVar.a.id;
                str2 = gmaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) mmaVar.d.get(i3);
                if (tLObject2 instanceof qzc) {
                    qzc qzcVar = (qzc) tLObject2;
                    j = qzcVar.id;
                    str = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                } else {
                    tub tubVar = (tub) tLObject2;
                    j = -tubVar.id;
                    str = tubVar.title;
                }
                String str3 = mmaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (C1 = nm.C1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new at4(aje.k6, rmaVar.K0), C1, str3.length() + C1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof t39) {
                t39 t39Var = (t39) view;
                t39Var.w(tLObject3, null, str2, null, false, false);
                t39Var.P = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof uma) {
                    ((uma) view).c(j2, xo6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((wo3) rmaVar.y2.get(i - i4)).a;
            if (tLObject4 instanceof qzc) {
                qzc qzcVar2 = (qzc) tLObject4;
                j3 = qzcVar2.id;
                m = hx2.m(0, qzcVar2.first_name, qzcVar2.last_name);
            } else if (tLObject4 instanceof tub) {
                tub tubVar2 = (tub) tLObject4;
                j3 = -tubVar2.id;
                m = tubVar2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    qzc b2 = gj7.w1(rmaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                    if (b2 != null) {
                        j3 = b2.id;
                        m = hx2.m(0, b2.first_name, b2.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = mmaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (C12 = nm.C1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new at4(aje.k6, rmaVar.K0), C12, str5.length() + C12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof t39) {
            t39 t39Var2 = (t39) view;
            t39Var2.w(tLObject, tL_encryptedChat, charSequence, null, false, false);
            t39Var2.P = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof uma) {
                ((uma) view).c(j3, xo6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        rma rmaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                qje qjeVar = new qje(context, rmaVar.K0, (byte) 11);
                qjeVar.setItemAnimator(null);
                qjeVar.setLayoutAnimation(null);
                lt ltVar = new lt((byte) 17);
                ltVar.i1(0);
                qjeVar.setLayoutManager(ltVar);
                nma nmaVar = new nma(this, context, rmaVar.a, rmaVar.K0);
                this.L = nmaVar;
                qjeVar.setAdapter(nmaVar);
                qjeVar.setOnItemClickListener(new i79(this, (byte) 10));
                view2 = qjeVar;
            } else if (i == 3) {
                id5 id5Var = new id5(context, rmaVar.K0);
                id5Var.setTextColor(aje.Z6);
                cke.h(aje.Y6, rmaVar.K0, id5Var);
                id5Var.setText(ki6.M0(2131745934, null));
                view = id5Var;
            } else if (i == 4) {
                view2 = new cu8((byte) 8, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new wf9(-1, nm.M((!rmaVar.b2 || rmaVar.i2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View umaVar = new uma(0, rmaVar.K0, context);
                umaVar.setLayoutParams(new wf9(-1, nm.M(100.0f)));
                view = umaVar;
            }
            view = view2;
        } else {
            t39 t39Var = new t39(context, rmaVar.K0);
            t39Var.I0 = true;
            t39Var.p0 = true;
            view = t39Var;
        }
        return new ue9(view);
    }
}
