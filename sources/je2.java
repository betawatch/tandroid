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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class je2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final he2 f;
    public final int g;
    public o8 h;
    public final ie2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public je2(Context context, int i, cq8 cq8Var, boolean z, final ie2 ie2Var, nvb nvbVar) {
        final byte b = 1;
        this.g = i;
        this.i = ie2Var;
        final byte b2 = 0;
        he2 he2Var = new he2(z ? R.drawable.popup_fixed_alert : 0, 0, nvbVar, context);
        he2Var.U = new Path();
        this.f = he2Var;
        he2Var.setFitItems(true);
        if (cq8Var != null) {
            c8 c = t7.c(false, false, he2Var, R.drawable.msg_arrow_back, fg6.M0(2131753741, null), false, nvbVar);
            this.a = c;
            c.setOnClickListener(new a80(cq8Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, he2Var, R.drawable.msg_tone_on, fg6.M0(2131744948, null), false, nvbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ je2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ie2 ie2Var2 = ie2Var;
                je2 je2Var = this.b;
                switch (b3) {
                    case 0:
                        je2Var.a();
                        ie2Var2.o();
                        break;
                    case 1:
                        je2Var.a();
                        ie2Var2.r(je2Var.l);
                        break;
                    case 2:
                        je2Var.a();
                        ie2Var2.r(je2Var.k);
                        break;
                    case 3:
                        je2Var.a();
                        ie2Var2.m();
                        break;
                    case 4:
                        je2Var.a();
                        ul.e3(new ge2(ie2Var2, (byte) 0));
                        break;
                    default:
                        ie2Var2.h();
                        je2Var.a();
                        break;
                }
            }
        });
        c8 c3 = t7.c(false, false, he2Var, R.drawable.msg_mute_1h, fg6.M0(2131748055, null), false, nvbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ je2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ie2 ie2Var2 = ie2Var;
                je2 je2Var = this.b;
                switch (b3) {
                    case 0:
                        je2Var.a();
                        ie2Var2.o();
                        break;
                    case 1:
                        je2Var.a();
                        ie2Var2.r(je2Var.l);
                        break;
                    case 2:
                        je2Var.a();
                        ie2Var2.r(je2Var.k);
                        break;
                    case 3:
                        je2Var.a();
                        ie2Var2.m();
                        break;
                    case 4:
                        je2Var.a();
                        ul.e3(new ge2(ie2Var2, (byte) 0));
                        break;
                    default:
                        ie2Var2.h();
                        je2Var.a();
                        break;
                }
            }
        });
        c8 c4 = t7.c(false, false, he2Var, R.drawable.msg_mute_1h, fg6.M0(2131748055, null), false, nvbVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ je2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ie2 ie2Var2 = ie2Var;
                je2 je2Var = this.b;
                switch (b32) {
                    case 0:
                        je2Var.a();
                        ie2Var2.o();
                        break;
                    case 1:
                        je2Var.a();
                        ie2Var2.r(je2Var.l);
                        break;
                    case 2:
                        je2Var.a();
                        ie2Var2.r(je2Var.k);
                        break;
                    case 3:
                        je2Var.a();
                        ie2Var2.m();
                        break;
                    case 4:
                        je2Var.a();
                        ul.e3(new ge2(ie2Var2, (byte) 0));
                        break;
                    default:
                        ie2Var2.h();
                        je2Var.a();
                        break;
                }
            }
        });
        t7.c(false, false, he2Var, R.drawable.msg_mute_period, fg6.M0(2131748052, null), false, nvbVar).setOnClickListener(new fe2(this, context, nvbVar, i, ie2Var, (byte) 0));
        final byte b4 = 3;
        t7.c(false, false, he2Var, R.drawable.msg_customize, fg6.M0(2131747592, null), false, nvbVar).setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ je2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                ie2 ie2Var2 = ie2Var;
                je2 je2Var = this.b;
                switch (b32) {
                    case 0:
                        je2Var.a();
                        ie2Var2.o();
                        break;
                    case 1:
                        je2Var.a();
                        ie2Var2.r(je2Var.l);
                        break;
                    case 2:
                        je2Var.a();
                        ie2Var2.r(je2Var.k);
                        break;
                    case 3:
                        je2Var.a();
                        ie2Var2.m();
                        break;
                    case 4:
                        je2Var.a();
                        ul.e3(new ge2(ie2Var2, (byte) 0));
                        break;
                    default:
                        ie2Var2.h();
                        je2Var.a();
                        break;
                }
            }
        });
        c8 c5 = t7.c(false, false, he2Var, 0, "", false, nvbVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ je2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                ie2 ie2Var2 = ie2Var;
                je2 je2Var = this.b;
                switch (b32) {
                    case 0:
                        je2Var.a();
                        ie2Var2.o();
                        break;
                    case 1:
                        je2Var.a();
                        ie2Var2.r(je2Var.l);
                        break;
                    case 2:
                        je2Var.a();
                        ie2Var2.r(je2Var.k);
                        break;
                    case 3:
                        je2Var.a();
                        ie2Var2.m();
                        break;
                    case 4:
                        je2Var.a();
                        ul.e3(new ge2(ie2Var2, (byte) 0));
                        break;
                    default:
                        ie2Var2.h();
                        je2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        qwb.h(svb.H8, nvbVar, frameLayout);
        he2Var.a(frameLayout, n0f.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(ul.M(13.0f), ul.M(8.0f), ul.M(13.0f), ul.M(8.0f));
        textView.setTextSize(1, 13.0f);
        qwb.X(textView, svb.E8, nvbVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        he2Var.a(textView, n0f.o(-2, -2));
        int i2 = svb.I5;
        kg0 Y = svb.Y(svb.w0(i2, nvbVar), 0, 6);
        mwb M = qwb.M(i2);
        textView.setBackground(Y);
        qwb.j(textView, Y, null, M, nvbVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ee2
            public final /* synthetic */ je2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                ie2 ie2Var2 = ie2Var;
                je2 je2Var = this.b;
                switch (b32) {
                    case 0:
                        je2Var.a();
                        ie2Var2.o();
                        break;
                    case 1:
                        je2Var.a();
                        ie2Var2.r(je2Var.l);
                        break;
                    case 2:
                        je2Var.a();
                        ie2Var2.r(je2Var.k);
                        break;
                    case 3:
                        je2Var.a();
                        ie2Var2.m();
                        break;
                    case 4:
                        je2Var.a();
                        ul.e3(new ge2(ie2Var2, (byte) 0));
                        break;
                    default:
                        ie2Var2.h();
                        je2Var.a();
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
            sb.append(fg6.M0(2131745365, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(fg6.M0(2131745364, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(fg6.M0(2131745363, null));
        }
        return fg6.a0("MuteForButton", null, 2131748053, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int x0 = svb.x0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() == null || c8Var.getTextView().getCurrentTextColor() != x0) {
            c8Var.d(x0, x0);
            c8Var.setSelectorColor(svb.r1(0.1f, x0));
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
            he2 he2Var = this.f;
            o8 o8Var = new o8(he2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            he2Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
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
                measuredWidth = f - ul.O(8.0f);
                measuredHeight = ul.O(16.0f);
            } else {
                measuredWidth = f - (he2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = he2Var.getMeasuredHeight() / 2.0f;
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
            ul.e3(new q40((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = qh7.s1(i4).p2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (p2) {
            c8Var.k(fg6.M0(2131743445, null), R.drawable.msg_unmute, null);
            i = svb.x6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(fg6.M0(2131748050, null), R.drawable.msg_mute, null);
            int i5 = svb.q7;
            c8Var2.setVisibility(0);
            if (qh7.s1(i4).q2(j, j2)) {
                c8Var2.k(fg6.M0(2131744950, null), R.drawable.msg_tone_off, null);
            } else {
                c8Var2.k(fg6.M0(2131744948, null), R.drawable.msg_tone_on, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (p2 || this.o) {
            i2 = 0;
            i3 = 0;
        } else {
            SharedPreferences sharedPreferences = qh7.s1(i4).Z3;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        c8 c8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            c8Var3.setVisibility(0);
            c8Var3.getImageView().setImageDrawable(l0c.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(l0c.a(i2));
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
            textView.setText(ul.P2(fg6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), svb.n6, 1, null, null));
        }
    }
}
