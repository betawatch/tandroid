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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class koa extends bh9 {
    public int K;
    public joa L;
    public int N;
    public final /* synthetic */ noa O;
    public final Context c;
    public final ioa e;
    public hoa f;
    public hoa h;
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

    public koa(noa noaVar, Context context) {
        this.O = noaVar;
        this.c = context;
        ioa ioaVar = new ioa(false);
        this.e = ioaVar;
        ioaVar.a = new xa8((Object) this, (byte) 23);
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            hoa hoaVar = this.h;
            if (hoaVar != null) {
                nm.r(hoaVar);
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
                js3 js3Var = Utilities.g;
                hoa hoaVar2 = new hoa(this, str, i, b);
                this.f = hoaVar2;
                js3Var.c(hoaVar2, 300L);
            }
            this.O.z0(false);
        }
    }

    @Override // gh9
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
        noa noaVar = this.O;
        if (noaVar.y2.size() > 0) {
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.y = i4;
            this.I = i5;
            this.K = noaVar.y2.size() + i5;
        }
        int i6 = this.K;
        int i7 = i6 + 1;
        this.K = i7;
        this.J = i6;
        this.N = i7;
        return i7;
    }

    @Override // gh9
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
    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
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
        noa noaVar = this.O;
        sp6 sp6Var = noaVar.O1;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((ch9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        ioa ioaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                coa coaVar = (coa) arrayList.get(i3);
                j2 = coaVar.a.id;
                str2 = coaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) ioaVar.d.get(i3);
                if (tLObject2 instanceof k2d) {
                    k2d k2dVar = (k2d) tLObject2;
                    j = k2dVar.id;
                    str = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                } else {
                    bxb bxbVar = (bxb) tLObject2;
                    j = -bxbVar.id;
                    str = bxbVar.title;
                }
                String str3 = ioaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (C1 = nm.C1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new bt4(yle.k6, noaVar.K0), C1, str3.length() + C1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof l59) {
                l59 l59Var = (l59) view;
                l59Var.w(tLObject3, null, str2, null, false, false);
                l59Var.P = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof qoa) {
                    ((qoa) view).c(j2, sp6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((xo3) noaVar.y2.get(i - i4)).a;
            if (tLObject4 instanceof k2d) {
                k2d k2dVar2 = (k2d) tLObject4;
                j3 = k2dVar2.id;
                m = jx2.m(0, k2dVar2.first_name, k2dVar2.last_name);
            } else if (tLObject4 instanceof bxb) {
                bxb bxbVar2 = (bxb) tLObject4;
                j3 = -bxbVar2.id;
                m = bxbVar2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    k2d b2 = mk7.w1(noaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                    if (b2 != null) {
                        j3 = b2.id;
                        m = jx2.m(0, b2.first_name, b2.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = ioaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (C12 = nm.C1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new bt4(yle.k6, noaVar.K0), C12, str5.length() + C12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof l59) {
            l59 l59Var2 = (l59) view;
            l59Var2.w(tLObject, tL_encryptedChat, charSequence, null, false, false);
            l59Var2.P = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof qoa) {
                ((qoa) view).c(j3, sp6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        noa noaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                ome omeVar = new ome(context, noaVar.K0, (byte) 11);
                omeVar.setItemAnimator(null);
                omeVar.setLayoutAnimation(null);
                lt ltVar = new lt((byte) 17);
                ltVar.i1(0);
                omeVar.setLayoutManager(ltVar);
                joa joaVar = new joa(this, context, noaVar.a, noaVar.K0);
                this.L = joaVar;
                omeVar.setAdapter(joaVar);
                omeVar.setOnItemClickListener(new c99(this, (byte) 10));
                view2 = omeVar;
            } else if (i == 3) {
                kd5 kd5Var = new kd5(context, noaVar.K0);
                kd5Var.setTextColor(yle.Z6);
                ane.h(yle.Y6, noaVar.K0, kd5Var);
                kd5Var.setText(fj6.M0(2131745901, null));
                view = kd5Var;
            } else if (i == 4) {
                view2 = new vv8((byte) 8, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new oh9(-1, nm.M((!noaVar.b2 || noaVar.i2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View qoaVar = new qoa(0, noaVar.K0, context);
                qoaVar.setLayoutParams(new oh9(-1, nm.M(100.0f)));
                view = qoaVar;
            }
            view = view2;
        } else {
            l59 l59Var = new l59(context, noaVar.K0);
            l59Var.I0 = true;
            l59Var.p0 = true;
            view = l59Var;
        }
        return new mg9(view);
    }
}
