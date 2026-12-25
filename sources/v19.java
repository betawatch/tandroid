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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v19 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final vg4 d;
    public final s19 e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ PremiumPreviewFragment n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v19(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        this.n = premiumPreviewFragment;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        boolean z = premiumPreviewFragment.k0;
        int i = z ? v28.E2 : v28.T2;
        addView(frameLayout, eff.r(i, i, 1));
        vg4 vg4Var = new vg4(this, context, premiumPreviewFragment.l0 ? 1 : 0, z ? 1 : 0, context);
        this.d = vg4Var;
        frameLayout.addView(vg4Var, eff.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        addView(textView, eff.q(-2, -2, 0.0f, 1, 16, z ? 8 : 20, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(cn.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, eff.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        s19 s19Var = new s19(this, context);
        this.e = s19Var;
        s19Var.setOverScrollMode(2);
        s19Var.setLayoutManager(new bi6());
        s19Var.setAdapter(new u19(this, context));
        s19Var.setOnItemClickListener(new cp4(this, (byte) 24));
        s19Var.setSelectorTransformer(new wx0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(s19Var, eff.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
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
                x19 x19Var = new x19(tL_premiumSubscriptionOption2);
                arrayList.add(x19Var);
                if (premiumPreviewFragment.n0 && tL_premiumSubscriptionOption2.months == 12) {
                    premiumPreviewFragment.e = arrayList.size() - 1;
                }
                if (tL_premiumSubscriptionOption2.current) {
                    premiumPreviewFragment.f = x19Var;
                }
                if (e41.b() && x19Var.i() > j) {
                    j = x19Var.i();
                }
            }
        } else {
            j = 0;
        }
        if (e41.b() && premiumPreviewFragment.getUserConfig().p()) {
            arrayList.clear();
            premiumPreviewFragment.f = null;
        } else {
            if (!e41.b() && premiumPreviewFragment.f != null) {
                String str = yk0.h().e;
                TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption3 = premiumPreviewFragment.f.a;
            }
            x19 x19Var2 = premiumPreviewFragment.f;
            if (x19Var2 != null) {
            }
        }
        if (e41.b()) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                ((x19) obj).e = j;
            }
        } else if (yk0.h().j() && yk0.l != null) {
            int size3 = arrayList.size();
            boolean z = false;
            int i3 = 0;
            long j2 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                x19 x19Var3 = (x19) obj2;
                x19Var3.f = yk0.l;
                if (x19Var3.i() > j2) {
                    j2 = x19Var3.i();
                }
                x19Var3.a();
                if (x19Var3.g != null) {
                    z = true;
                }
            }
            if (z) {
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    x19 x19Var4 = (x19) arrayList.get(i4);
                    x19Var4.a();
                    if (x19Var4.g == null) {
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
                ((x19) obj3).e = j2;
            }
        }
        if (premiumPreviewFragment.e == -1) {
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                if (((x19) arrayList.get(i6)).a.months == 12) {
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
        s19 s19Var;
        PremiumPreviewFragment premiumPreviewFragment = this.n;
        boolean z3 = premiumPreviewFragment.k0;
        TextView textView = this.a;
        TextView textView2 = this.b;
        if (!z3) {
            textView.setText(uo6.M0(premiumPreviewFragment.t0 ? 2131743677 : 2131743680, null));
            textView2.setText(cn.W2(uo6.M0((premiumPreviewFragment.getUserConfig().p() || premiumPreviewFragment.t0) ? 2131743678 : 2131743676, null)));
        } else if (z3) {
            textView.setText(uo6.M0(premiumPreviewFragment.t0 ? 2131743677 : 2131743701, null));
            textView2.setText(cn.W2(uo6.M0((premiumPreviewFragment.getUserConfig().p() || premiumPreviewFragment.t0) ? 2131743699 : 2131743696, null)));
        }
        textView2.getLayoutParams().width = Math.min(cn.q.x - cn.M(42.0f), ss5.a(textView2.getText(), textView2.getPaint()));
        if (!premiumPreviewFragment.t0) {
            boolean z4 = e41.a;
            if (premiumPreviewFragment.d.size() > 1) {
                z = false;
                z2 = this.f;
                s19Var = this.e;
                if (z2 || !z) {
                    s19Var.setVisibility(z ? 8 : 0);
                    this.f = true;
                } else if (s19Var.getVisibility() == 0 && z && this.h == z) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
                    byte b = 5;
                    duration.addUpdateListener(new im(this, s19Var, duration, b));
                    duration.addListener(new fg8((Object) this, (Object) s19Var, b));
                    duration.setInterpolator(k93.f);
                    duration.start();
                }
                this.h = !z;
            }
        }
        z = true;
        z2 = this.f;
        s19Var = this.e;
        if (z2) {
        }
        s19Var.setVisibility(z ? 8 : 0);
        this.f = true;
        this.h = !z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
