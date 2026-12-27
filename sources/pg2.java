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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pg2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final ng2 f;
    public final int g;
    public o8 h;
    public final og2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public pg2(Context context, int i, d09 d09Var, boolean z, final og2 og2Var, krd krdVar) {
        final byte b = 1;
        this.g = i;
        this.i = og2Var;
        final byte b2 = 0;
        ng2 ng2Var = new ng2(z ? R.drawable.popup_fixed_alert : 0, 0, krdVar, context);
        ng2Var.a0 = new Path();
        this.f = ng2Var;
        ng2Var.setFitItems(true);
        if (d09Var != null) {
            c8 c = t7.c(false, false, ng2Var, R.drawable.msg_arrow_back, qo6.M0(2131753710, null), false, krdVar);
            this.a = c;
            c.setOnClickListener(new p90(d09Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, ng2Var, R.drawable.msg_tone_on, qo6.M0(2131744802, null), false, krdVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: lg2
            public final /* synthetic */ pg2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b3) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        break;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        break;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        break;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        break;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        break;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        break;
                }
            }
        });
        c8 c3 = t7.c(false, false, ng2Var, R.drawable.msg_mute_1h, qo6.M0(2131747945, null), false, krdVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: lg2
            public final /* synthetic */ pg2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b3) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        break;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        break;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        break;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        break;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        break;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        break;
                }
            }
        });
        c8 c4 = t7.c(false, false, ng2Var, R.drawable.msg_mute_1h, qo6.M0(2131747945, null), false, krdVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: lg2
            public final /* synthetic */ pg2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b32) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        break;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        break;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        break;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        break;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        break;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        break;
                }
            }
        });
        t7.c(false, false, ng2Var, R.drawable.msg_mute_period, qo6.M0(2131747942, null), false, krdVar).setOnClickListener(new mg2(this, context, krdVar, i, og2Var, (byte) 0));
        final byte b4 = 3;
        t7.c(false, false, ng2Var, R.drawable.msg_customize, qo6.M0(2131747482, null), false, krdVar).setOnClickListener(new View.OnClickListener(this) { // from class: lg2
            public final /* synthetic */ pg2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b32) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        break;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        break;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        break;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        break;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        break;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        break;
                }
            }
        });
        c8 c5 = t7.c(false, false, ng2Var, 0, "", false, krdVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: lg2
            public final /* synthetic */ pg2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b32) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        break;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        break;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        break;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        break;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        break;
                    default:
                        og2Var2.n();
                        pg2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        qsd.h(ord.B8, krdVar, frameLayout);
        ng2Var.a(frameLayout, tzg.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(an.M(13.0f), an.M(8.0f), an.M(13.0f), an.M(8.0f));
        textView.setTextSize(1, 13.0f);
        qsd.X(textView, ord.y8, krdVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        ng2Var.a(textView, tzg.o(-2, -2));
        int i2 = ord.C5;
        e4a W = ord.W(ord.u0(i2, krdVar), 0, 6);
        msd M = qsd.M(i2);
        textView.setBackground(W);
        qsd.j(textView, W, null, M, krdVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: lg2
            public final /* synthetic */ pg2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                og2 og2Var2 = og2Var;
                pg2 pg2Var = this.b;
                switch (b32) {
                    case 0:
                        pg2Var.a();
                        og2Var2.v();
                        break;
                    case 1:
                        pg2Var.a();
                        og2Var2.w(pg2Var.l);
                        break;
                    case 2:
                        pg2Var.a();
                        og2Var2.w(pg2Var.k);
                        break;
                    case 3:
                        pg2Var.a();
                        og2Var2.r();
                        break;
                    case 4:
                        pg2Var.a();
                        an.h3(new xc2(og2Var2, (byte) 2));
                        break;
                    default:
                        og2Var2.n();
                        pg2Var.a();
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
            sb.append(qo6.M0(2131745254, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(qo6.M0(2131745253, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(qo6.M0(2131745252, null));
        }
        return qo6.a0("MuteForButton", null, 2131747943, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int v0 = ord.v0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() == null || c8Var.getTextView().getCurrentTextColor() != v0) {
            c8Var.d(v0, v0);
            c8Var.setSelectorColor(ord.q1(0.1f, v0));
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
            ng2 ng2Var = this.f;
            o8 o8Var = new o8(ng2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            ng2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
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
                measuredWidth = f - (ng2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = ng2Var.getMeasuredHeight() / 2.0f;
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
        boolean t2 = kq7.w1(i4).t2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (t2) {
            c8Var.k(qo6.M0(2131743297, null), R.drawable.msg_unmute, null);
            i = ord.r6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(qo6.M0(2131747940, null), R.drawable.msg_mute, null);
            int i5 = ord.k7;
            c8Var2.setVisibility(0);
            if (kq7.w1(i4).u2(j, j2)) {
                c8Var2.k(qo6.M0(2131744804, null), R.drawable.msg_tone_off, null);
            } else {
                c8Var2.k(qo6.M0(2131744802, null), R.drawable.msg_tone_on, null);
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
            SharedPreferences sharedPreferences = kq7.w1(i4).c4;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        c8 c8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            c8Var3.setVisibility(0);
            c8Var3.getImageView().setImageDrawable(vwd.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(vwd.a(i2));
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
            textView.setText(an.S2(qo6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), ord.h6, 1, null, null));
        }
    }
}
