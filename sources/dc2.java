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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dc2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final bc2 f;
    public final int g;
    public o8 h;
    public final cc2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public dc2(Context context, int i, ol8 ol8Var, boolean z, final cc2 cc2Var, ave aveVar) {
        final byte b = 1;
        this.g = i;
        this.i = cc2Var;
        final byte b2 = 0;
        bc2 bc2Var = new bc2(z ? R.drawable.popup_fixed_alert : 0, 0, aveVar, context);
        bc2Var.a0 = new Path();
        this.f = bc2Var;
        bc2Var.setFitItems(true);
        if (ol8Var != null) {
            c8 c = t7.c(false, false, bc2Var, R.drawable.msg_arrow_back, md6.M0(2131753710, null), false, aveVar);
            this.a = c;
            c.setOnClickListener(new t80(ol8Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, bc2Var, R.drawable.msg_tone_on, md6.M0(2131744766, null), false, aveVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: zb2
            public final /* synthetic */ dc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                cc2 cc2Var2 = cc2Var;
                dc2 dc2Var = this.b;
                switch (b3) {
                    case 0:
                        dc2Var.a();
                        cc2Var2.D();
                        break;
                    case 1:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.l);
                        break;
                    case 2:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.k);
                        break;
                    case 3:
                        dc2Var.a();
                        cc2Var2.z();
                        break;
                    case 4:
                        dc2Var.a();
                        pm.h3(new w82(cc2Var2, (byte) 2));
                        break;
                    default:
                        cc2Var2.w();
                        dc2Var.a();
                        break;
                }
            }
        });
        c8 c3 = t7.c(false, false, bc2Var, R.drawable.msg_mute_1h, md6.M0(2131747912, null), false, aveVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: zb2
            public final /* synthetic */ dc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                cc2 cc2Var2 = cc2Var;
                dc2 dc2Var = this.b;
                switch (b3) {
                    case 0:
                        dc2Var.a();
                        cc2Var2.D();
                        break;
                    case 1:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.l);
                        break;
                    case 2:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.k);
                        break;
                    case 3:
                        dc2Var.a();
                        cc2Var2.z();
                        break;
                    case 4:
                        dc2Var.a();
                        pm.h3(new w82(cc2Var2, (byte) 2));
                        break;
                    default:
                        cc2Var2.w();
                        dc2Var.a();
                        break;
                }
            }
        });
        c8 c4 = t7.c(false, false, bc2Var, R.drawable.msg_mute_1h, md6.M0(2131747912, null), false, aveVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: zb2
            public final /* synthetic */ dc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                cc2 cc2Var2 = cc2Var;
                dc2 dc2Var = this.b;
                switch (b32) {
                    case 0:
                        dc2Var.a();
                        cc2Var2.D();
                        break;
                    case 1:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.l);
                        break;
                    case 2:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.k);
                        break;
                    case 3:
                        dc2Var.a();
                        cc2Var2.z();
                        break;
                    case 4:
                        dc2Var.a();
                        pm.h3(new w82(cc2Var2, (byte) 2));
                        break;
                    default:
                        cc2Var2.w();
                        dc2Var.a();
                        break;
                }
            }
        });
        t7.c(false, false, bc2Var, R.drawable.msg_mute_period, md6.M0(2131747909, null), false, aveVar).setOnClickListener(new ac2(this, context, aveVar, i, cc2Var, (byte) 0));
        final byte b4 = 3;
        t7.c(false, false, bc2Var, R.drawable.msg_customize, md6.M0(2131747449, null), false, aveVar).setOnClickListener(new View.OnClickListener(this) { // from class: zb2
            public final /* synthetic */ dc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                cc2 cc2Var2 = cc2Var;
                dc2 dc2Var = this.b;
                switch (b32) {
                    case 0:
                        dc2Var.a();
                        cc2Var2.D();
                        break;
                    case 1:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.l);
                        break;
                    case 2:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.k);
                        break;
                    case 3:
                        dc2Var.a();
                        cc2Var2.z();
                        break;
                    case 4:
                        dc2Var.a();
                        pm.h3(new w82(cc2Var2, (byte) 2));
                        break;
                    default:
                        cc2Var2.w();
                        dc2Var.a();
                        break;
                }
            }
        });
        c8 c5 = t7.c(false, false, bc2Var, 0, "", false, aveVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: zb2
            public final /* synthetic */ dc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                cc2 cc2Var2 = cc2Var;
                dc2 dc2Var = this.b;
                switch (b32) {
                    case 0:
                        dc2Var.a();
                        cc2Var2.D();
                        break;
                    case 1:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.l);
                        break;
                    case 2:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.k);
                        break;
                    case 3:
                        dc2Var.a();
                        cc2Var2.z();
                        break;
                    case 4:
                        dc2Var.a();
                        pm.h3(new w82(cc2Var2, (byte) 2));
                        break;
                    default:
                        cc2Var2.w();
                        dc2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        fwe.h(eve.B8, aveVar, frameLayout);
        bc2Var.a(frameLayout, f2i.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
        textView.setTextSize(1, 13.0f);
        fwe.X(textView, eve.y8, aveVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        bc2Var.a(textView, f2i.o(-2, -2));
        int i2 = eve.C5;
        km9 W = eve.W(eve.u0(i2, aveVar), 0, 6);
        bwe M = fwe.M(i2);
        textView.setBackground(W);
        fwe.j(textView, W, null, M, aveVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: zb2
            public final /* synthetic */ dc2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                cc2 cc2Var2 = cc2Var;
                dc2 dc2Var = this.b;
                switch (b32) {
                    case 0:
                        dc2Var.a();
                        cc2Var2.D();
                        break;
                    case 1:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.l);
                        break;
                    case 2:
                        dc2Var.a();
                        cc2Var2.F(dc2Var.k);
                        break;
                    case 3:
                        dc2Var.a();
                        cc2Var2.z();
                        break;
                    case 4:
                        dc2Var.a();
                        pm.h3(new w82(cc2Var2, (byte) 2));
                        break;
                    default:
                        cc2Var2.w();
                        dc2Var.a();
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
            sb.append(md6.M0(2131745221, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(md6.M0(2131745220, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(md6.M0(2131745219, null));
        }
        return md6.a0("MuteForButton", null, 2131747910, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int v0 = eve.v0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() == null || c8Var.getTextView().getCurrentTextColor() != v0) {
            c8Var.d(v0, v0);
            c8Var.setSelectorColor(eve.q1(0.1f, v0));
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
            bc2 bc2Var = this.f;
            o8 o8Var = new o8(bc2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            bc2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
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
                measuredWidth = f - pm.O(8.0f);
                measuredHeight = pm.O(16.0f);
            } else {
                measuredWidth = f - (bc2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = bc2Var.getMeasuredHeight() / 2.0f;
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
            pm.h3(new j50((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean t2 = rd7.w1(i4).t2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (t2) {
            c8Var.k(md6.M0(2131743199, null), R.drawable.msg_unmute, null);
            i = eve.r6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(md6.M0(2131747907, null), R.drawable.msg_mute, null);
            int i5 = eve.k7;
            c8Var2.setVisibility(0);
            if (rd7.w1(i4).u2(j, j2)) {
                c8Var2.k(md6.M0(2131744768, null), R.drawable.msg_tone_off, null);
            } else {
                c8Var2.k(md6.M0(2131744766, null), R.drawable.msg_tone_on, null);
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
            SharedPreferences sharedPreferences = rd7.w1(i4).c4;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        c8 c8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            c8Var3.setVisibility(0);
            c8Var3.getImageView().setImageDrawable(zze.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(zze.a(i2));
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
            textView.setText(pm.S2(md6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), eve.h6, 1, null, null));
        }
    }
}
