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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ne2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final le2 f;
    public final int g;
    public o8 h;
    public final me2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public ne2(Context context, int i, hr8 hr8Var, boolean z, final me2 me2Var, iwb iwbVar) {
        final byte b = 1;
        this.g = i;
        this.i = me2Var;
        final byte b2 = 0;
        le2 le2Var = new le2(z ? R.drawable.popup_fixed_alert : 0, 0, iwbVar, context);
        le2Var.U = new Path();
        this.f = le2Var;
        le2Var.setFitItems(true);
        if (hr8Var != null) {
            c8 c = t7.c(false, false, le2Var, R.drawable.msg_arrow_back, kh6.M0(2131753741, null), false, iwbVar);
            this.a = c;
            c.setOnClickListener(new f80(hr8Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, le2Var, R.drawable.msg_tone_on, kh6.M0(2131744939, null), false, iwbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: je2
            public final /* synthetic */ ne2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                me2 me2Var2 = me2Var;
                ne2 ne2Var = this.b;
                switch (b3) {
                    case 0:
                        ne2Var.a();
                        me2Var2.p();
                        break;
                    case 1:
                        ne2Var.a();
                        me2Var2.t(ne2Var.l);
                        break;
                    case 2:
                        ne2Var.a();
                        me2Var2.t(ne2Var.k);
                        break;
                    case 3:
                        ne2Var.a();
                        me2Var2.n();
                        break;
                    case 4:
                        ne2Var.a();
                        bm.f3(new ab2(me2Var2, (byte) 2));
                        break;
                    default:
                        me2Var2.h();
                        ne2Var.a();
                        break;
                }
            }
        });
        c8 c3 = t7.c(false, false, le2Var, R.drawable.msg_mute_1h, kh6.M0(2131748046, null), false, iwbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: je2
            public final /* synthetic */ ne2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                me2 me2Var2 = me2Var;
                ne2 ne2Var = this.b;
                switch (b3) {
                    case 0:
                        ne2Var.a();
                        me2Var2.p();
                        break;
                    case 1:
                        ne2Var.a();
                        me2Var2.t(ne2Var.l);
                        break;
                    case 2:
                        ne2Var.a();
                        me2Var2.t(ne2Var.k);
                        break;
                    case 3:
                        ne2Var.a();
                        me2Var2.n();
                        break;
                    case 4:
                        ne2Var.a();
                        bm.f3(new ab2(me2Var2, (byte) 2));
                        break;
                    default:
                        me2Var2.h();
                        ne2Var.a();
                        break;
                }
            }
        });
        c8 c4 = t7.c(false, false, le2Var, R.drawable.msg_mute_1h, kh6.M0(2131748046, null), false, iwbVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: je2
            public final /* synthetic */ ne2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                me2 me2Var2 = me2Var;
                ne2 ne2Var = this.b;
                switch (b32) {
                    case 0:
                        ne2Var.a();
                        me2Var2.p();
                        break;
                    case 1:
                        ne2Var.a();
                        me2Var2.t(ne2Var.l);
                        break;
                    case 2:
                        ne2Var.a();
                        me2Var2.t(ne2Var.k);
                        break;
                    case 3:
                        ne2Var.a();
                        me2Var2.n();
                        break;
                    case 4:
                        ne2Var.a();
                        bm.f3(new ab2(me2Var2, (byte) 2));
                        break;
                    default:
                        me2Var2.h();
                        ne2Var.a();
                        break;
                }
            }
        });
        t7.c(false, false, le2Var, R.drawable.msg_mute_period, kh6.M0(2131748043, null), false, iwbVar).setOnClickListener(new ke2(this, context, iwbVar, i, me2Var, (byte) 0));
        final byte b4 = 3;
        t7.c(false, false, le2Var, R.drawable.msg_customize, kh6.M0(2131747583, null), false, iwbVar).setOnClickListener(new View.OnClickListener(this) { // from class: je2
            public final /* synthetic */ ne2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                me2 me2Var2 = me2Var;
                ne2 ne2Var = this.b;
                switch (b32) {
                    case 0:
                        ne2Var.a();
                        me2Var2.p();
                        break;
                    case 1:
                        ne2Var.a();
                        me2Var2.t(ne2Var.l);
                        break;
                    case 2:
                        ne2Var.a();
                        me2Var2.t(ne2Var.k);
                        break;
                    case 3:
                        ne2Var.a();
                        me2Var2.n();
                        break;
                    case 4:
                        ne2Var.a();
                        bm.f3(new ab2(me2Var2, (byte) 2));
                        break;
                    default:
                        me2Var2.h();
                        ne2Var.a();
                        break;
                }
            }
        });
        c8 c5 = t7.c(false, false, le2Var, 0, "", false, iwbVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: je2
            public final /* synthetic */ ne2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                me2 me2Var2 = me2Var;
                ne2 ne2Var = this.b;
                switch (b32) {
                    case 0:
                        ne2Var.a();
                        me2Var2.p();
                        break;
                    case 1:
                        ne2Var.a();
                        me2Var2.t(ne2Var.l);
                        break;
                    case 2:
                        ne2Var.a();
                        me2Var2.t(ne2Var.k);
                        break;
                    case 3:
                        ne2Var.a();
                        me2Var2.n();
                        break;
                    case 4:
                        ne2Var.a();
                        bm.f3(new ab2(me2Var2, (byte) 2));
                        break;
                    default:
                        me2Var2.h();
                        ne2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        lxb.h(nwb.H8, iwbVar, frameLayout);
        le2Var.a(frameLayout, k1f.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setTextSize(1, 13.0f);
        lxb.X(textView, nwb.E8, iwbVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        le2Var.a(textView, k1f.o(-2, -2));
        int i2 = nwb.I5;
        pg0 Y = nwb.Y(nwb.w0(i2, iwbVar), 0, 6);
        hxb M = lxb.M(i2);
        textView.setBackground(Y);
        lxb.j(textView, Y, null, M, iwbVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: je2
            public final /* synthetic */ ne2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                me2 me2Var2 = me2Var;
                ne2 ne2Var = this.b;
                switch (b32) {
                    case 0:
                        ne2Var.a();
                        me2Var2.p();
                        break;
                    case 1:
                        ne2Var.a();
                        me2Var2.t(ne2Var.l);
                        break;
                    case 2:
                        ne2Var.a();
                        me2Var2.t(ne2Var.k);
                        break;
                    case 3:
                        ne2Var.a();
                        me2Var2.n();
                        break;
                    case 4:
                        ne2Var.a();
                        bm.f3(new ab2(me2Var2, (byte) 2));
                        break;
                    default:
                        me2Var2.h();
                        ne2Var.a();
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
            sb.append(kh6.M0(2131745356, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(kh6.M0(2131745355, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(kh6.M0(2131745354, null));
        }
        return kh6.a0("MuteForButton", null, 2131748044, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int x0 = nwb.x0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() == null || c8Var.getTextView().getCurrentTextColor() != x0) {
            c8Var.d(x0, x0);
            c8Var.setSelectorColor(nwb.r1(0.1f, x0));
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
            le2 le2Var = this.f;
            o8 o8Var = new o8(le2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            le2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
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
                measuredWidth = f - bm.O(8.0f);
                measuredHeight = bm.O(16.0f);
            } else {
                measuredWidth = f - (le2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = le2Var.getMeasuredHeight() / 2.0f;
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
            bm.f3(new v40((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = xi7.s1(i4).p2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (p2) {
            c8Var.k(kh6.M0(2131743436, null), R.drawable.msg_unmute, null);
            i = nwb.x6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(kh6.M0(2131748041, null), R.drawable.msg_mute, null);
            int i5 = nwb.q7;
            c8Var2.setVisibility(0);
            if (xi7.s1(i4).q2(j, j2)) {
                c8Var2.k(kh6.M0(2131744941, null), R.drawable.msg_tone_off, null);
            } else {
                c8Var2.k(kh6.M0(2131744939, null), R.drawable.msg_tone_on, null);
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
            SharedPreferences sharedPreferences = xi7.s1(i4).Z3;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        c8 c8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            c8Var3.setVisibility(0);
            c8Var3.getImageView().setImageDrawable(f1c.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(f1c.a(i2));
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
            textView.setText(bm.Q2(kh6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), nwb.n6, 1, null, null));
        }
    }
}
