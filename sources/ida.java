// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ida extends z79 {
    public int K;
    public hda L;
    public int N;
    public final /* synthetic */ lda O;
    public final Context c;
    public final gda e;
    public fda f;
    public fda h;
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

    public ida(lda ldaVar, Context context) {
        this.O = ldaVar;
        this.c = context;
        gda gdaVar = new gda(false);
        this.e = gdaVar;
        gdaVar.a = new i88(this, (byte) 23);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            fda fdaVar = this.h;
            if (fdaVar != null) {
                pm.r(fdaVar);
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
                kp3 kp3Var = Utilities.g;
                fda fdaVar2 = new fda(this, str, i, b);
                this.f = fdaVar2;
                kp3Var.c(fdaVar2, 300L);
            }
            this.O.z0(false);
        }
    }

    @Override // d89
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
        lda ldaVar = this.O;
        if (ldaVar.y2.size() > 0) {
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.y = i4;
            this.I = i5;
            this.K = ldaVar.y2.size() + i5;
        }
        int i6 = this.K;
        int i7 = i6 + 1;
        this.K = i7;
        this.J = i6;
        this.N = i7;
        return i7;
    }

    @Override // d89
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
    @Override // d89
    public final void t(z89 z89Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int C1;
        TLObject tLObject;
        CharSequence charSequence;
        fub fubVar;
        long j3;
        int C12;
        lda ldaVar = this.O;
        xj6 xj6Var = ldaVar.O1;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((a89) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        gda gdaVar = this.e;
        fub fubVar2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                bda bdaVar = (bda) arrayList.get(i3);
                j2 = bdaVar.a.id;
                str2 = bdaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) gdaVar.d.get(i3);
                if (tLObject2 instanceof w8d) {
                    w8d w8dVar = (w8d) tLObject2;
                    j = w8dVar.id;
                    str = wu2.m(0, w8dVar.first_name, w8dVar.last_name);
                } else {
                    jlb jlbVar = (jlb) tLObject2;
                    j = -jlbVar.id;
                    str = jlbVar.title;
                }
                String str3 = gdaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (C1 = pm.C1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new to4(eve.k6, ldaVar.K0), C1, str3.length() + C1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof ww8) {
                ww8 ww8Var = (ww8) view;
                ww8Var.v(tLObject3, null, str2, null, false, false);
                ww8Var.P = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof oda) {
                    ((oda) view).c(j2, xj6Var.h(j2) >= 0, str4);
                    return;
                }
                return;
            }
        }
        int i4 = this.I;
        if (i4 < 0 || i < i4) {
            tLObject = null;
            charSequence = null;
            fubVar = null;
            j3 = 0;
        } else {
            TLObject tLObject4 = ((am3) ldaVar.y2.get(i - i4)).a;
            if (tLObject4 instanceof w8d) {
                w8d w8dVar2 = (w8d) tLObject4;
                j3 = w8dVar2.id;
                m = wu2.m(0, w8dVar2.first_name, w8dVar2.last_name);
            } else if (tLObject4 instanceof jlb) {
                jlb jlbVar2 = (jlb) tLObject4;
                j3 = -jlbVar2.id;
                m = jlbVar2.title;
            } else {
                if (tLObject4 instanceof fub) {
                    fubVar2 = (fub) tLObject4;
                    w8d b2 = rd7.w1(ldaVar.a).b2(Long.valueOf(fubVar2.user_id));
                    if (b2 != null) {
                        j3 = b2.id;
                        m = wu2.m(0, b2.first_name, b2.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = gdaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (C12 = pm.C1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new to4(eve.k6, ldaVar.K0), C12, str5.length() + C12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            fubVar = fubVar2;
        }
        if (view instanceof ww8) {
            ww8 ww8Var2 = (ww8) view;
            ww8Var2.v(tLObject, fubVar, charSequence, null, false, false);
            ww8Var2.P = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof oda) {
                ((oda) view).c(j3, xj6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        lda ldaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            byte b = 11;
            if (i == 2) {
                tve tveVar = new tve(context, ldaVar.K0, b);
                tveVar.setItemAnimator(null);
                tveVar.setLayoutAnimation(null);
                nt ntVar = new nt((byte) 17);
                ntVar.i1(0);
                tveVar.setLayoutManager(ntVar);
                hda hdaVar = new hda(this, context, ldaVar.a, ldaVar.K0);
                this.L = hdaVar;
                tveVar.setAdapter(hdaVar);
                tveVar.setOnItemClickListener(new k09(this, (byte) 10));
                view2 = tveVar;
            } else if (i == 3) {
                u85 u85Var = new u85(context, ldaVar.K0);
                u85Var.setTextColor(eve.Z6);
                fwe.h(eve.Y6, ldaVar.K0, u85Var);
                u85Var.setText(md6.M0(2131745901, null));
                view = u85Var;
            } else if (i == 4) {
                view2 = new zf8(b, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new l89(-1, pm.M((!ldaVar.b2 || ldaVar.i2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View odaVar = new oda(0, ldaVar.K0, context);
                odaVar.setLayoutParams(new l89(-1, pm.M(100.0f)));
                view = odaVar;
            }
            view = view2;
        } else {
            ww8 ww8Var = new ww8(context, ldaVar.K0);
            ww8Var.I0 = true;
            ww8Var.p0 = true;
            view = ww8Var;
        }
        return new k79(view);
    }
}
