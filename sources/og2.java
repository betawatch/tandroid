// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class og2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final mg2 f;
    public final int g;
    public o8 h;
    public final ng2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public og2(Context context, int i, dz8 dz8Var, boolean z, final ng2 ng2Var, bqd bqdVar) {
        final byte b = 1;
        this.g = i;
        this.i = ng2Var;
        final byte b2 = 0;
        mg2 mg2Var = new mg2(z ? R.drawable.popup_fixed_alert : 0, 0, bqdVar, context);
        mg2Var.a0 = new Path();
        this.f = mg2Var;
        mg2Var.setFitItems(true);
        if (dz8Var != null) {
            c8 c = t7.c(false, false, mg2Var, R.drawable.msg_arrow_back, oo6.M0(2131753710, null), false, bqdVar);
            this.a = c;
            c.setOnClickListener(new p90(dz8Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, mg2Var, R.drawable.msg_tone_on, oo6.M0(2131744802, null), false, bqdVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: kg2
            public final /* synthetic */ og2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ng2 ng2Var2 = ng2Var;
                og2 og2Var = this.b;
                switch (b3) {
                    case 0:
                        og2Var.a();
                        ng2Var2.v();
                        break;
                    case 1:
                        og2Var.a();
                        ng2Var2.w(og2Var.l);
                        break;
                    case 2:
                        og2Var.a();
                        ng2Var2.w(og2Var.k);
                        break;
                    case 3:
                        og2Var.a();
                        ng2Var2.r();
                        break;
                    case 4:
                        og2Var.a();
                        an.h3(new wc2(ng2Var2, (byte) 2));
                        break;
                    default:
                        ng2Var2.n();
                        og2Var.a();
                        break;
                }
            }
        });
        c8 c3 = t7.c(false, false, mg2Var, R.drawable.msg_mute_1h, oo6.M0(2131747945, null), false, bqdVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: kg2
            public final /* synthetic */ og2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ng2 ng2Var2 = ng2Var;
                og2 og2Var = this.b;
                switch (b3) {
                    case 0:
                        og2Var.a();
                        ng2Var2.v();
                        break;
                    case 1:
                        og2Var.a();
                        ng2Var2.w(og2Var.l);
                        break;
                    case 2:
                        og2Var.a();
                        ng2Var2.w(og2Var.k);
                        break;
                    case 3:
                        og2Var.a();
                        ng2Var2.r();
                        break;
                    case 4:
                        og2Var.a();
                        an.h3(new wc2(ng2Var2, (byte) 2));
                        break;
                    default:
                        ng2Var2.n();
                        og2Var.a();
                        break;
                }
            }
        });
        c8 c4 = t7.c(false, false, mg2Var, R.drawable.msg_mute_1h, oo6.M0(2131747945, null), false, bqdVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: kg2
            public final /* synthetic */ og2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ng2 ng2Var2 = ng2Var;
                og2 og2Var = this.b;
                switch (b32) {
                    case 0:
                        og2Var.a();
                        ng2Var2.v();
                        break;
                    case 1:
                        og2Var.a();
                        ng2Var2.w(og2Var.l);
                        break;
                    case 2:
                        og2Var.a();
                        ng2Var2.w(og2Var.k);
                        break;
                    case 3:
                        og2Var.a();
                        ng2Var2.r();
                        break;
                    case 4:
                        og2Var.a();
                        an.h3(new wc2(ng2Var2, (byte) 2));
                        break;
                    default:
                        ng2Var2.n();
                        og2Var.a();
                        break;
                }
            }
        });
        t7.c(false, false, mg2Var, R.drawable.msg_mute_period, oo6.M0(2131747942, null), false, bqdVar).setOnClickListener(new lg2(this, context, bqdVar, i, ng2Var, (byte) 0));
        final byte b4 = 3;
        t7.c(false, false, mg2Var, R.drawable.msg_customize, oo6.M0(2131747482, null), false, bqdVar).setOnClickListener(new View.OnClickListener(this) { // from class: kg2
            public final /* synthetic */ og2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                ng2 ng2Var2 = ng2Var;
                og2 og2Var = this.b;
                switch (b32) {
                    case 0:
                        og2Var.a();
                        ng2Var2.v();
                        break;
                    case 1:
                        og2Var.a();
                        ng2Var2.w(og2Var.l);
                        break;
                    case 2:
                        og2Var.a();
                        ng2Var2.w(og2Var.k);
                        break;
                    case 3:
                        og2Var.a();
                        ng2Var2.r();
                        break;
                    case 4:
                        og2Var.a();
                        an.h3(new wc2(ng2Var2, (byte) 2));
                        break;
                    default:
                        ng2Var2.n();
                        og2Var.a();
                        break;
                }
            }
        });
        c8 c5 = t7.c(false, false, mg2Var, 0, "", false, bqdVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: kg2
            public final /* synthetic */ og2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                ng2 ng2Var2 = ng2Var;
                og2 og2Var = this.b;
                switch (b32) {
                    case 0:
                        og2Var.a();
                        ng2Var2.v();
                        break;
                    case 1:
                        og2Var.a();
                        ng2Var2.w(og2Var.l);
                        break;
                    case 2:
                        og2Var.a();
                        ng2Var2.w(og2Var.k);
                        break;
                    case 3:
                        og2Var.a();
                        ng2Var2.r();
                        break;
                    case 4:
                        og2Var.a();
                        an.h3(new wc2(ng2Var2, (byte) 2));
                        break;
                    default:
                        ng2Var2.n();
                        og2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        hrd.h(fqd.B8, bqdVar, frameLayout);
        mg2Var.a(frameLayout, hyg.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        textView.setTextSize(1, 13.0f);
        hrd.X(textView, fqd.y8, bqdVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        mg2Var.a(textView, hyg.o(-2, -2));
        int i2 = fqd.C5;
        f3a W = fqd.W(fqd.u0(i2, bqdVar), 0, 6);
        drd M = hrd.M(i2);
        textView.setBackground(W);
        hrd.j(textView, W, null, M, bqdVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: kg2
            public final /* synthetic */ og2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                ng2 ng2Var2 = ng2Var;
                og2 og2Var = this.b;
                switch (b32) {
                    case 0:
                        og2Var.a();
                        ng2Var2.v();
                        break;
                    case 1:
                        og2Var.a();
                        ng2Var2.w(og2Var.l);
                        break;
                    case 2:
                        og2Var.a();
                        ng2Var2.w(og2Var.k);
                        break;
                    case 3:
                        og2Var.a();
                        ng2Var2.r();
                        break;
                    case 4:
                        og2Var.a();
                        an.h3(new wc2(ng2Var2, (byte) 2));
                        break;
                    default:
                        ng2Var2.n();
                        og2Var.a();
                        break;
                }
            }
        });
    }

    public static String b(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = (i3 - (i4 * 3600)) / 60;
        if (i2 != 0) {
            sb.append(i2);
            sb.append(oo6.M0(2131745254, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(oo6.M0(2131745253, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(oo6.M0(2131745252, null));
        }
        return oo6.a0("MuteForButton", null, 2131747943, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int v0 = fqd.v0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() == null || c8Var.getTextView().getCurrentTextColor() != v0) {
            c8Var.d(v0, v0);
            c8Var.setSelectorColor(fqd.q1(0.1f, v0));
        }
    }

    public final void a() {
        o8 o8Var = this.h;
        if (o8Var != null) {
            o8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            mg2 mg2Var = this.f;
            o8 o8Var = new o8(mg2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            mg2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
            this.h.setInputMethodMode(2);
            this.h.getContentView().setFocusableInTouchMode(true);
            while (view != eVar.getFragmentView()) {
                if (view.getParent() == null) {
                    return;
                }
                f += view.getX();
                f2 += view.getY();
                view = (View) view.getParent();
            }
            if (z) {
                measuredWidth = f - an.O(8.0f);
                measuredHeight = an.O(16.0f);
            } else {
                measuredWidth = f - (mg2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = mg2Var.getMeasuredHeight() / 2.0f;
            }
            this.h.showAtLocation(eVar.getFragmentView(), 0, (int) measuredWidth, (int) (f2 - measuredHeight));
            this.h.b();
        }
    }

    public final void e(long j, long j2, HashSet hashSet) {
        int i;
        int i2;
        int i3;
        if (System.currentTimeMillis() - this.j < 200) {
            an.h3(new e60((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean t2 = wp7.w1(i4).t2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (t2) {
            c8Var.k(oo6.M0(2131743297, null), R.drawable.msg_unmute, null);
            i = fqd.r6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(oo6.M0(2131747940, null), R.drawable.msg_mute, null);
            int i5 = fqd.k7;
            c8Var2.setVisibility(0);
            if (wp7.w1(i4).u2(j, j2)) {
                c8Var2.k(oo6.M0(2131744804, null), R.drawable.msg_tone_off, null);
            } else {
                c8Var2.k(oo6.M0(2131744802, null), R.drawable.msg_tone_on, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (t2 || this.o) {
            i2 = 0;
            i3 = 0;
        } else {
            SharedPreferences sharedPreferences = wp7.w1(i4).c4;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        c8 c8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            c8Var3.setVisibility(0);
            c8Var3.getImageView().setImageDrawable(ivd.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(ivd.a(i2));
            c8Var4.setText(b(i2));
        } else {
            c8Var4.setVisibility(8);
        }
        c(c8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet == null || hashSet.isEmpty()) {
            frameLayout.setVisibility(8);
            textView.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(an.S2(oo6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), fqd.h6, 1, null, null));
        }
    }
}
