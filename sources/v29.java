// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v29 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final xg4 d;
    public final s29 e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ PremiumPreviewFragment n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v29(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        this.n = premiumPreviewFragment;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        boolean z = premiumPreviewFragment.k0;
        int i = z ? j38.E2 : j38.T2;
        addView(frameLayout, mgf.r(i, i, 1));
        xg4 xg4Var = new xg4(this, context, premiumPreviewFragment.l0 ? 1 : 0, z ? 1 : 0, context);
        this.d = xg4Var;
        frameLayout.addView(xg4Var, mgf.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        addView(textView, mgf.q(-2, -2, 0.0f, 1, 16, z ? 8 : 20, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, mgf.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        s29 s29Var = new s29(this, context);
        this.e = s29Var;
        s29Var.setOverScrollMode(2);
        s29Var.setLayoutManager(new di6());
        s29Var.setAdapter(new u29(this, context));
        s29Var.setOnItemClickListener(new ep4(this, (byte) 24));
        s29Var.setSelectorTransformer(new xx0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(s29Var, mgf.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00c0, code lost:
    
        if (j$.util.Objects.equals(r5, (r7 == null || (r7 = r7.transaction) == null) ? null : r7.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1")) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00cc, code lost:
    
        r2.clear();
        r1.f = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00ca, code lost:
    
        if (r5.a.months == 12) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        long j;
        PremiumPreviewFragment premiumPreviewFragment = this.n;
        ArrayList arrayList = premiumPreviewFragment.d;
        arrayList.clear();
        premiumPreviewFragment.e = -1;
        premiumPreviewFragment.f = null;
        if (premiumPreviewFragment.getMediaDataController().H != null) {
            ArrayList<TLRPC.TL_premiumSubscriptionOption> arrayList2 = premiumPreviewFragment.getMediaDataController().H.period_options;
            int size = arrayList2.size();
            int i = 0;
            j = 0;
            while (i < size) {
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = arrayList2.get(i);
                i++;
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption2 = tL_premiumSubscriptionOption;
                if (premiumPreviewFragment.getUserConfig().p() && !tL_premiumSubscriptionOption2.can_purchase_upgrade && !tL_premiumSubscriptionOption2.current) {
                }
                x29 x29Var = new x29(tL_premiumSubscriptionOption2);
                arrayList.add(x29Var);
                if (premiumPreviewFragment.n0 && tL_premiumSubscriptionOption2.months == 12) {
                    premiumPreviewFragment.e = arrayList.size() - 1;
                }
                if (tL_premiumSubscriptionOption2.current) {
                    premiumPreviewFragment.f = x29Var;
                }
                if (g41.b() && x29Var.i() > j) {
                    j = x29Var.i();
                }
            }
        } else {
            j = 0;
        }
        if (g41.b() && premiumPreviewFragment.getUserConfig().p()) {
            arrayList.clear();
            premiumPreviewFragment.f = null;
        } else {
            if (!g41.b() && premiumPreviewFragment.f != null) {
                String str = yk0.h().e;
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = premiumPreviewFragment.f.a;
            }
            x29 x29Var2 = premiumPreviewFragment.f;
            if (x29Var2 != null) {
            }
        }
        if (g41.b()) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                ((x29) obj).e = j;
            }
        } else if (yk0.h().j() && yk0.l != null) {
            int size3 = arrayList.size();
            boolean z = false;
            int i3 = 0;
            long j2 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                x29 x29Var3 = (x29) obj2;
                x29Var3.f = yk0.l;
                if (x29Var3.i() > j2) {
                    j2 = x29Var3.i();
                }
                x29Var3.a();
                if (x29Var3.g != null) {
                    z = true;
                }
            }
            if (z) {
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    x29 x29Var4 = (x29) arrayList.get(i4);
                    x29Var4.a();
                    if (x29Var4.g == null) {
                        arrayList.remove(i4);
                        i4--;
                    }
                    i4++;
                }
            }
            int size4 = arrayList.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList.get(i5);
                i5++;
                ((x29) obj3).e = j2;
            }
        }
        if (premiumPreviewFragment.e == -1) {
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                if (((x29) arrayList.get(i6)).a.months == 12) {
                    premiumPreviewFragment.e = i6;
                    break;
                }
                i6++;
            }
            if (premiumPreviewFragment.e == -1) {
                premiumPreviewFragment.e = 0;
            }
        }
        premiumPreviewFragment.G0(false);
        this.e.getAdapter().f();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        boolean z2;
        s29 s29Var;
        PremiumPreviewFragment premiumPreviewFragment = this.n;
        boolean z3 = premiumPreviewFragment.k0;
        TextView textView = this.a;
        TextView textView2 = this.b;
        if (!z3) {
            textView.setText(xo6.M0(premiumPreviewFragment.t0 ? 2131743674 : 2131743677, null));
            textView2.setText(cn.W2(xo6.M0((premiumPreviewFragment.getUserConfig().p() || premiumPreviewFragment.t0) ? 2131743675 : 2131743673, null)));
        } else if (z3) {
            textView.setText(xo6.M0(premiumPreviewFragment.t0 ? 2131743674 : 2131743698, null));
            textView2.setText(cn.W2(xo6.M0((premiumPreviewFragment.getUserConfig().p() || premiumPreviewFragment.t0) ? 2131743696 : 2131743693, null)));
        }
        textView2.getLayoutParams().width = Math.min(cn.q.x - cn.M(42.0f), ws5.a(textView2.getText(), textView2.getPaint()));
        if (!premiumPreviewFragment.t0) {
            boolean z4 = g41.a;
            if (premiumPreviewFragment.d.size() > 1) {
                z = false;
                z2 = this.f;
                s29Var = this.e;
                if (z2 || !z) {
                    s29Var.setVisibility(z ? 8 : 0);
                    this.f = true;
                } else if (s29Var.getVisibility() == 0 && z && this.h == z) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
                    byte b = 5;
                    duration.addUpdateListener(new im(this, s29Var, duration, b));
                    duration.addListener(new fh8((Object) this, (Object) s29Var, b));
                    duration.setInterpolator(m93.f);
                    duration.start();
                }
                this.h = !z;
            }
        }
        z = true;
        z2 = this.f;
        s29Var = this.e;
        if (z2) {
        }
        s29Var.setVisibility(z ? 8 : 0);
        this.f = true;
        this.h = !z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
