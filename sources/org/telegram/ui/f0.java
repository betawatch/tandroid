package org.telegram.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f0 extends fg9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // lg9
    public final int b() {
        return this.e.O0;
    }

    @Override // lg9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ThemeActivity themeActivity = this.e;
        if (i == themeActivity.b0 || i == themeActivity.L || i == themeActivity.c0 || i == themeActivity.Z || i == themeActivity.Q || i == themeActivity.R || i == themeActivity.N || i == themeActivity.M) {
            return 1;
        }
        if (i == themeActivity.g0 || i == themeActivity.a0 || i == themeActivity.z0 || i == themeActivity.F0 || i == themeActivity.L0) {
            return 2;
        }
        if (i == themeActivity.w0 || i == themeActivity.W || i == themeActivity.d0 || i == themeActivity.P || i == themeActivity.i0 || i == themeActivity.s0 || i == themeActivity.p0 || i == themeActivity.K || i == themeActivity.N0 || i == themeActivity.D0 || i == themeActivity.G0 || i == themeActivity.H0 || i == themeActivity.I0) {
            return 3;
        }
        if (i == themeActivity.S || i == themeActivity.T || i == themeActivity.U || i == themeActivity.V) {
            return 4;
        }
        if (i == themeActivity.X || i == themeActivity.e0 || i == themeActivity.h0 || i == themeActivity.y || i == themeActivity.n0 || i == themeActivity.x || i == themeActivity.q0 || i == themeActivity.o0 || i == themeActivity.x0 || i == themeActivity.A0 || i == themeActivity.M0 || i == themeActivity.J0 || i == themeActivity.K0 || i == themeActivity.j0) {
            return 5;
        }
        if (i == themeActivity.f0) {
            return 6;
        }
        if (i == themeActivity.Y || i == themeActivity.H || i == themeActivity.F) {
            return 7;
        }
        i2 = themeActivity.raiseToListenRow;
        if (i == i2) {
            return 7;
        }
        i3 = themeActivity.pauseOnRecordRow;
        if (i == i3 || i == themeActivity.E) {
            return 7;
        }
        i4 = themeActivity.pauseOnMediaRow;
        if (i == i4 || i == themeActivity.G) {
            return 7;
        }
        i5 = themeActivity.sensitiveContentRow;
        if (i == i5) {
            return 7;
        }
        i6 = themeActivity.textSizeRow;
        if (i == i6) {
            return 8;
        }
        if (i == themeActivity.r0) {
            return 9;
        }
        i7 = themeActivity.nightThemeRow;
        if (i == i7) {
            return 10;
        }
        i8 = themeActivity.browserRow;
        if (i == i8) {
            return 10;
        }
        if (i == themeActivity.t0) {
            return 11;
        }
        if (i == themeActivity.v0) {
            return 12;
        }
        i9 = themeActivity.bubbleRadiusRow;
        if (i == i9) {
            return 13;
        }
        i10 = themeActivity.backgroundRow;
        if (i == i10 || i == themeActivity.C0) {
            return 14;
        }
        i11 = themeActivity.createNewThemeRow;
        if (i == i11) {
            return 14;
        }
        i12 = themeActivity.liteModeRow;
        if (i == i12) {
            return 14;
        }
        i13 = themeActivity.stickersRow;
        if (i == i13 || i == themeActivity.E0) {
            return 14;
        }
        if (i == themeActivity.y0) {
            return 15;
        }
        if (i == themeActivity.B0) {
            return 16;
        }
        if (i == themeActivity.u0) {
            return 17;
        }
        if (i == themeActivity.I || i == themeActivity.J) {
            return 19;
        }
        i14 = themeActivity.appIconSelectorRow;
        if (i == i14) {
            return 20;
        }
        i15 = themeActivity.changeUserColor;
        if (i == i15) {
            return 21;
        }
        if (i == themeActivity.k0) {
            return 22;
        }
        return i == themeActivity.l0 ? 23 : 1;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = hh9Var.f;
        View view = hh9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            ywb ywbVar = (ywb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (gyb.o == 0 || gyb.J == null) {
                    ywbVar.c(ki6.M0(2131753770, null), ki6.M0(2131753769, null), false, false);
                    return;
                } else {
                    ywbVar.c(ki6.M0(2131753770, null), gyb.z0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = gyb.r;
                int i16 = i15 / 60;
                ywbVar.c(ki6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = gyb.s;
                int i18 = i17 / 60;
                ywbVar.c(ki6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                ywbVar.c(ki6.M0(2131753767, "AutoNightUpdateLocation"), gyb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = oj7.e1().getInt("sortContactsBy", 0);
                ywbVar.c(ki6.M0(2131744925, "SortBy"), i19 == 0 ? ki6.M0(2131751559, "Default") : i19 == 1 ? ki6.M0(2131744921, "FirstName") : ki6.M0(2131744920, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                ywbVar.b(ki6.M0(2131748985, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = joa.o1;
                ywbVar.c(ki6.M0(2131751326, "DistanceUnits"), i20 == 0 ? ki6.M0(2131751325, "DistanceUnitsAutomatic") : i20 == 1 ? ki6.M0(2131751324, "DistanceUnitsKilometers") : ki6.M0(2131751323, "DistanceUnitsMiles"), themeActivity.T0, themeActivity.I0 >= 0);
                themeActivity.T0 = false;
                return;
            } else if (i == themeActivity.M) {
                ywbVar.c(ki6.M0(2131745439, null), b5a.a().a, themeActivity.U0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    ywbVar.c(ki6.M0(2131748150, null), ki6.M0(joa.q0 ? 2131748148 : 2131748149, null), themeActivity.S0, false);
                    themeActivity.S0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            qvb qvbVar = (qvb) view;
            qvbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                qvbVar.setText(ki6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (gyb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                qvbVar.setText(ThemeActivity.y0());
                return;
            }
            if (i == themeActivity.z0) {
                qvbVar.setText(ki6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                qvbVar.setText(ki6.M0(2131748583, "LiteModeInfo"));
                return;
            } else {
                qvbVar.setFixedSize(12);
                qvbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            m1c m1cVar = (m1c) view;
            if (i == themeActivity.S) {
                m1cVar.a(ki6.M0(2131753779, "AutoNightDisabled"), gyb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                m1cVar.a(ki6.M0(2131753773, "AutoNightScheduled"), gyb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                m1cVar.a(ki6.M0(2131753782, "AutoNightAdaptive"), gyb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    m1cVar.a(ki6.M0(2131753772, "AutoNightSystemDefault"), gyb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            yl5 yl5Var = (yl5) view;
            if (i == themeActivity.X) {
                yl5Var.setText(ki6.M0(2131753774, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                yl5Var.setText(ki6.M0(2131753781, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                yl5Var.setText(ki6.M0(2131753775, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                yl5Var.setText(ki6.M0(2131745623, "SETTINGS"));
                return;
            }
            if (i == themeActivity.n0) {
                if (themeActivity.f == 3) {
                    yl5Var.setText(ki6.M0(2131752814, "BuildMyOwnTheme"));
                    return;
                } else {
                    yl5Var.setText(ki6.M0(2131751970, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                yl5Var.setText(ki6.M0(2131743747, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.q0) {
                yl5Var.setText(ki6.M0(2131752184, "ChatList"));
                return;
            }
            if (i == themeActivity.o0) {
                yl5Var.setText(ki6.M0(2131752815, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.x0) {
                yl5Var.setText(ki6.M0(2131752181, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.A0) {
                yl5Var.setText(ki6.M0(2131745285, "SelectTheme"));
                return;
            }
            if (i == themeActivity.M0) {
                yl5Var.setText(ki6.M0(2131754225, null));
                return;
            }
            if (i == themeActivity.K0) {
                yl5Var.setText(ki6.M0(2131747407, "OtherSettings"));
                return;
            } else if (i == themeActivity.J0) {
                yl5Var.setText(ki6.M0(2131748378, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.j0) {
                    yl5Var.setText(ki6.M0(2131748189, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((l01) view).setProgress(gyb.q);
            return;
        }
        if (i14 == 7) {
            evb evbVar = (evb) view;
            if (i == themeActivity.Y) {
                evbVar.f(ki6.M0(2131753777, "AutoNightLocation"), gyb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                evbVar.f(ki6.M0(2131751116, "EnableAnimations"), oj7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                evbVar.f(ki6.M0(2131745266, "SendByEnter"), oj7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                evbVar.g(ki6.M0(2131746067, "RaiseToSpeak"), ki6.M0(2131746066, "RaiseToSpeakInfo"), joa.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                evbVar.g(ki6.M0(2131746069, "RaiseToListen"), ki6.M0(2131746068, "RaiseToListenInfo"), joa.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                evbVar.g(ki6.M0(2131747895, "NextMediaTap"), ki6.M0(2131747894, "NextMediaTapInfo"), joa.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                evbVar.g(ki6.M0(2131747073, null), ki6.M0(2131747072, "PauseMusicOnRecordInfo"), joa.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                evbVar.f(ki6.M0(2131747074, null), joa.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                evbVar.g(ki6.M0(2131751397, "DirectShare"), ki6.M0(2131751396, "DirectShareInfo"), joa.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                evbVar.g(ki6.M0(2131744964, null), ki6.M0(2131744963, null), themeActivity.getMessagesController().h5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((vf3) view).a();
                return;
            }
            if (i14 == 19) {
                mb9 mb9Var = (mb9) view;
                if (i == themeActivity.I) {
                    mb9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    mb9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((dc8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                xyb xybVar = (xyb) view;
                int i21 = themeActivity.m0;
                xybVar.d(ki6.M0(i21 == 1 ? 2131748183 : i21 == 2 ? 2131748185 : 2131748187, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    fx7 fx7Var = (fx7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            fx7Var.b(ki6.M0(2131748930, null), ki6.M0(2131748929, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = gyb.o != 0;
                        String z0 = z ? gyb.z0() : ki6.M0(2131753769, "AutoNightThemeOff");
                        if (z) {
                            int i22 = gyb.o;
                            z0 = jo4.x(i22 == 1 ? ki6.M0(2131753773, "AutoNightScheduled") : i22 == 3 ? ki6.M0(2131753772, "AutoNightSystemDefault") : ki6.M0(2131753782, "AutoNightAdaptive"), " ", z0);
                        }
                        fx7Var.b(ki6.M0(2131753770, "AutoNightTheme"), z0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    gg9 gg9Var = (gg9) view;
                    g0 g0Var = (g0) gg9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((qb6) gg9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        avb avbVar = (avb) view;
        avbVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            avbVar.setSubtitle(null);
            int i23 = gyb.k6;
            avbVar.g(i23, i23);
            String M0 = ki6.M0(2131752525, null);
            i11 = themeActivity.changeUserColor;
            avbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.C0) {
            avbVar.setSubtitle(null);
            int i24 = gyb.k6;
            avbVar.g(i24, i24);
            avbVar.o(R.drawable.msg_theme, ki6.M0(2131751240, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            avbVar.setSubtitle(null);
            int i25 = gyb.k6;
            avbVar.g(i25, i25);
            avbVar.o(R.drawable.msg_colors, ki6.M0(2131751671, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            avbVar.g(gyb.D5, gyb.A6);
            avbVar.o(R.drawable.msg2_animations, ki6.M0(2131748584, null), true);
            avbVar.setSubtitle(ki6.M0(2131748583, null));
            avbVar.x = (byte) 60;
            avbVar.s = 64;
            avbVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            avbVar.g(gyb.D5, gyb.A6);
            avbVar.o(R.drawable.msg2_sticker, ki6.M0(2131744417, null), true);
            avbVar.setSubtitle(ki6.M0(2131744416, null));
            avbVar.s = 64;
            avbVar.x = (byte) 60;
            avbVar.y = 20;
            return;
        }
        if (i == themeActivity.E0) {
            avbVar.g(gyb.D5, gyb.A6);
            avbVar.o(R.drawable.msg2_speech, ki6.M0(2131744864, null), false);
            avbVar.setSubtitle(ki6.M0(2131744890, null));
            avbVar.s = 64;
            avbVar.x = (byte) 60;
            avbVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, m1c] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, oc8] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, vf3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, gg9, java.lang.Object, os] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, uyb] */
    /* JADX WARN: Type inference failed for: r1v8, types: [ryb] */
    /* JADX WARN: Type inference failed for: r1v9, types: [sqb] */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        ?? m1cVar;
        View view;
        int i2;
        ir5 ir5Var;
        int i3;
        int i4;
        cyb cybVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new ywb(context);
                break;
            case 2:
                view = new qvb(context);
                break;
            case 3:
                view = new cma(context, (ss9) null);
                break;
            case 4:
                m1cVar = new m1c(context);
                m1cVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                m1cVar.a = textView;
                izb.X(textView, gyb.A6, null);
                ft8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((ki6.a0 ? 5 : 3) | 16);
                boolean z = ki6.a0;
                m1cVar.addView(textView, l3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                m1cVar.b = imageView;
                izb.s(imageView, gyb.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                m1cVar.addView(imageView, l3f.d(19, 14.0f, (ki6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = m1cVar;
                break;
            case 5:
                view = new yl5(context);
                break;
            case 6:
                view = new tyb(this, context);
                break;
            case 7:
                view = new evb(context);
                break;
            case 8:
                view = new bzb(themeActivity, context);
                break;
            case 9:
                m1cVar = new uyb(context, (byte) 0);
                m1cVar.b = new rc2[2];
                m1cVar.setOrientation(0);
                m1cVar.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    rc2[] rc2VarArr = (rc2[]) m1cVar.b;
                    if (i5 >= rc2VarArr.length) {
                        view = m1cVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        rc2 rc2Var = new rc2(context, (byte) 0);
                        rc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rc2Var.e = textPaint;
                        rc2Var.setWillNotDraw(false);
                        rc2Var.c = z2;
                        rc2Var.setContentDescription(ki6.M0(z2 ? 2131752182 : 2131752183, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        qc2 qc2Var = new qc2(rc2Var, context);
                        rc2Var.d = qc2Var;
                        qc2Var.setSize(bm.M(20.0f));
                        rc2Var.addView(qc2Var, l3f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = joa.l1;
                        qc2Var.a(!z2 ? z3 : !z3, false);
                        rc2VarArr[i5] = rc2Var;
                        m1cVar.addView(((rc2[]) m1cVar.b)[i5], l3f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((rc2[]) m1cVar.b)[i5].setOnClickListener(new x6(r0, m1cVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new fx7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                vyb vybVar = new vyb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = vybVar;
                vybVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new tg9(-1, bm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final wyb wybVar = new wyb(context, cybVar, b);
                wybVar.setFocusable(false);
                wybVar.setItemAnimator(null);
                wybVar.setLayoutAnimation(null);
                wybVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                wybVar.setClipToPadding(false);
                qb6 qb6Var = new qb6();
                qb6Var.i1(0);
                wybVar.setLayoutManager(qb6Var);
                final g0 g0Var = new g0(themeActivity, context);
                wybVar.setAdapter(g0Var);
                wybVar.setOnItemClickListener(new uf9() { // from class: org.telegram.ui.e0
                    @Override // uf9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        fyb A0 = b2 == 1 ? gyb.J : gyb.A0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new a1c(A0, false, 1, false, b2 == 1));
                        } else {
                            eyb eybVar = (eyb) g0Var2.e.get(i6);
                            int i7 = A0.Z;
                            int i8 = eybVar.a;
                            if (i7 != i8) {
                                gyb.J1(A0, b2 == 1, i8, view3);
                                f24.q(A0, eybVar.a);
                                gyb.L1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new a1c(A0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = bm.M(52.0f);
                        int i9 = left - M;
                        wyb wybVar2 = wybVar;
                        if (i9 < 0) {
                            wybVar2.B0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > wybVar2.getMeasuredWidth()) {
                                wybVar2.B0(i10 - wybVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = wybVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = wybVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                wybVar.setOnItemLongClickListener((wf9) new a1a(this, g0Var, (byte) 14));
                wybVar.setLayoutParams(new tg9(-1, bm.M(62.0f)));
                view = wybVar;
                break;
            case 13:
                m1cVar = new ryb(themeActivity, context);
                view = m1cVar;
                break;
            case 14:
            case 18:
            default:
                view = new avb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                m1cVar = new sqb(context, i2);
                view = m1cVar;
                break;
            case 16:
                ir5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                m1cVar = new oc8(context, ir5Var, 0);
                m1cVar.setImportantForAccessibility(4);
                view = m1cVar;
                break;
            case 17:
                m1cVar = new vf3(context, themeActivity, themeActivity.f);
                m1cVar.setFocusable(false);
                m1cVar.setLayoutParams(new tg9(-1, -2));
                view = m1cVar;
                break;
            case 19:
                view = new mb9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                m1cVar = new os(context, null);
                m1cVar.g3 = new ArrayList();
                m1cVar.i3 = i3;
                m1cVar.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                m1cVar.setFocusable(false);
                m1cVar.setItemAnimator(null);
                m1cVar.setLayoutAnimation(null);
                qb6 qb6Var2 = new qb6(0, false);
                m1cVar.h3 = qb6Var2;
                m1cVar.setLayoutManager(qb6Var2);
                m1cVar.setAdapter(new js(m1cVar, b));
                m1cVar.i(new ks(m1cVar, b));
                m1cVar.setOnItemClickListener(new is((Object) m1cVar, themeActivity, context, b));
                m1cVar.G1();
                view = m1cVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new dc8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                qd7 qd7Var = new qd7(context);
                qd7Var.setDelegate(new a1a(this, qd7Var, (byte) 13));
                view = qd7Var;
                break;
            case 23:
                xyb xybVar = new xyb(context);
                xybVar.E = -1;
                xybVar.F = 1.0f;
                view = xybVar;
                break;
        }
        return new qf9(view);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        if (hh9Var.f == 4) {
            ((m1c) hh9Var.a).setTypeChecked(hh9Var.b() == gyb.o);
        }
    }
}
