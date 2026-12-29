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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ie2 {
    public final a8 a;
    public final a8 b;
    public final a8 c;
    public final a8 d;
    public final a8 e;
    public final ge2 f;
    public final int g;
    public m8 h;
    public final he2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public ie2(Context context, int i, lt8 lt8Var, boolean z, final he2 he2Var, ule uleVar) {
        final byte b = 1;
        this.g = i;
        this.i = he2Var;
        final byte b2 = 0;
        ge2 ge2Var = new ge2(z ? R.drawable.popup_fixed_alert : 0, 0, uleVar, context);
        ge2Var.a0 = new Path();
        this.f = ge2Var;
        ge2Var.setFitItems(true);
        if (lt8Var != null) {
            a8 c = r7.c(false, false, ge2Var, R.drawable.msg_arrow_back, fj6.M0(2131753710, null), false, uleVar);
            this.a = c;
            c.setOnClickListener(new z80(lt8Var, (byte) 1));
        }
        a8 c2 = r7.c(false, false, ge2Var, R.drawable.msg_tone_on, fj6.M0(2131744769, null), false, uleVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ ie2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b3) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        break;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        break;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        break;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        break;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        break;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        break;
                }
            }
        });
        a8 c3 = r7.c(false, false, ge2Var, R.drawable.msg_mute_1h, fj6.M0(2131747912, null), false, uleVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ ie2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b3) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        break;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        break;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        break;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        break;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        break;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        break;
                }
            }
        });
        a8 c4 = r7.c(false, false, ge2Var, R.drawable.msg_mute_1h, fj6.M0(2131747912, null), false, uleVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ ie2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b32) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        break;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        break;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        break;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        break;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        break;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        break;
                }
            }
        });
        r7.c(false, false, ge2Var, R.drawable.msg_mute_period, fj6.M0(2131747909, null), false, uleVar).setOnClickListener(new fe2(this, context, uleVar, i, he2Var, (byte) 0));
        final byte b4 = 3;
        r7.c(false, false, ge2Var, R.drawable.msg_customize, fj6.M0(2131747449, null), false, uleVar).setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ ie2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b32) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        break;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        break;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        break;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        break;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        break;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        break;
                }
            }
        });
        a8 c5 = r7.c(false, false, ge2Var, 0, "", false, uleVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ ie2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b32) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        break;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        break;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        break;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        break;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        break;
                    default:
                        he2Var2.n();
                        ie2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        ane.h(yle.B8, uleVar, frameLayout);
        ge2Var.a(frameLayout, euh.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        textView.setTextSize(1, 13.0f);
        ane.X(textView, yle.y8, uleVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        ge2Var.a(textView, euh.o(-2, -2));
        int i2 = yle.C5;
        qw9 W = yle.W(yle.u0(i2, uleVar), 0, 6);
        wme M = ane.M(i2);
        textView.setBackground(W);
        ane.j(textView, W, null, M, uleVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ ie2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                he2 he2Var2 = he2Var;
                ie2 ie2Var = this.b;
                switch (b32) {
                    case 0:
                        ie2Var.a();
                        he2Var2.w();
                        break;
                    case 1:
                        ie2Var.a();
                        he2Var2.z(ie2Var.l);
                        break;
                    case 2:
                        ie2Var.a();
                        he2Var2.z(ie2Var.k);
                        break;
                    case 3:
                        ie2Var.a();
                        he2Var2.r();
                        break;
                    case 4:
                        ie2Var.a();
                        nm.h3(new wa2(he2Var2, (byte) 2));
                        break;
                    default:
                        he2Var2.n();
                        ie2Var.a();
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
            sb.append(fj6.M0(2131745221, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(fj6.M0(2131745220, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(fj6.M0(2131745219, null));
        }
        return fj6.a0("MuteForButton", null, 2131747910, sb.toString());
    }

    public static void c(a8 a8Var, int i) {
        int v0 = yle.v0(null, i, false);
        a8Var.c(i, i);
        a8Var.i(0.1f, i);
        if (a8Var.getTextView() == null || a8Var.getTextView().getCurrentTextColor() != v0) {
            a8Var.d(v0, v0);
            a8Var.setSelectorColor(yle.q1(0.1f, v0));
        }
    }

    public final void a() {
        m8 m8Var = this.h;
        if (m8Var != null) {
            m8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            ge2 ge2Var = this.f;
            m8 m8Var = new m8(ge2Var, -2, -2);
            this.h = m8Var;
            m8Var.e = true;
            m8Var.c = (short) 220;
            m8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            ge2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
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
                measuredWidth = f - nm.O(8.0f);
                measuredHeight = nm.O(16.0f);
            } else {
                measuredWidth = f - (ge2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = ge2Var.getMeasuredHeight() / 2.0f;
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
            nm.h3(new p50((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean t2 = mk7.w1(i4).t2(j, j2, null);
        a8 a8Var = this.c;
        a8 a8Var2 = this.b;
        if (t2) {
            a8Var.k(fj6.M0(2131743263, null), R.drawable.msg_unmute, null);
            i = yle.r6;
            a8Var2.setVisibility(8);
        } else {
            a8Var.k(fj6.M0(2131747907, null), R.drawable.msg_mute, null);
            int i5 = yle.k7;
            a8Var2.setVisibility(0);
            if (mk7.w1(i4).u2(j, j2)) {
                a8Var2.k(fj6.M0(2131744771, null), R.drawable.msg_tone_off, null);
            } else {
                a8Var2.k(fj6.M0(2131744769, null), R.drawable.msg_tone_on, null);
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
            SharedPreferences sharedPreferences = mk7.w1(i4).c4;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        a8 a8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            a8Var3.setVisibility(0);
            a8Var3.getImageView().setImageDrawable(yqe.a(i3));
            a8Var3.setText(b(i3));
        } else {
            a8Var3.setVisibility(8);
        }
        a8 a8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            a8Var4.setVisibility(0);
            a8Var4.getImageView().setImageDrawable(yqe.a(i2));
            a8Var4.setText(b(i2));
        } else {
            a8Var4.setVisibility(8);
        }
        c(a8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet == null || hashSet.isEmpty()) {
            frameLayout.setVisibility(8);
            textView.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(nm.S2(fj6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), yle.h6, 1, null, null));
        }
    }
}
