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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f0 extends dg9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // jg9
    public final int b() {
        return this.e.O0;
    }

    @Override // jg9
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

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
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
        int i14 = fh9Var.f;
        View view = fh9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            wwb wwbVar = (wwb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (eyb.o == 0 || eyb.J == null) {
                    wwbVar.c(ii6.M0(2131753770, null), ii6.M0(2131753769, null), false, false);
                    return;
                } else {
                    wwbVar.c(ii6.M0(2131753770, null), eyb.z0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = eyb.r;
                int i16 = i15 / 60;
                wwbVar.c(ii6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = eyb.s;
                int i18 = i17 / 60;
                wwbVar.c(ii6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                wwbVar.c(ii6.M0(2131753767, "AutoNightUpdateLocation"), eyb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = mj7.e1().getInt("sortContactsBy", 0);
                wwbVar.c(ii6.M0(2131744925, "SortBy"), i19 == 0 ? ii6.M0(2131751559, "Default") : i19 == 1 ? ii6.M0(2131744921, "FirstName") : ii6.M0(2131744920, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                wwbVar.b(ii6.M0(2131748985, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = hoa.o1;
                wwbVar.c(ii6.M0(2131751326, "DistanceUnits"), i20 == 0 ? ii6.M0(2131751325, "DistanceUnitsAutomatic") : i20 == 1 ? ii6.M0(2131751324, "DistanceUnitsKilometers") : ii6.M0(2131751323, "DistanceUnitsMiles"), themeActivity.T0, themeActivity.I0 >= 0);
                themeActivity.T0 = false;
                return;
            } else if (i == themeActivity.M) {
                wwbVar.c(ii6.M0(2131745439, null), z4a.a().a, themeActivity.U0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    wwbVar.c(ii6.M0(2131748150, null), ii6.M0(hoa.q0 ? 2131748148 : 2131748149, null), themeActivity.S0, false);
                    themeActivity.S0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            ovb ovbVar = (ovb) view;
            ovbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                ovbVar.setText(ii6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (eyb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                ovbVar.setText(ThemeActivity.y0());
                return;
            }
            if (i == themeActivity.z0) {
                ovbVar.setText(ii6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                ovbVar.setText(ii6.M0(2131748583, "LiteModeInfo"));
                return;
            } else {
                ovbVar.setFixedSize(12);
                ovbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            k1c k1cVar = (k1c) view;
            if (i == themeActivity.S) {
                k1cVar.a(ii6.M0(2131753779, "AutoNightDisabled"), eyb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                k1cVar.a(ii6.M0(2131753773, "AutoNightScheduled"), eyb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                k1cVar.a(ii6.M0(2131753782, "AutoNightAdaptive"), eyb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    k1cVar.a(ii6.M0(2131753772, "AutoNightSystemDefault"), eyb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            wl5 wl5Var = (wl5) view;
            if (i == themeActivity.X) {
                wl5Var.setText(ii6.M0(2131753774, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                wl5Var.setText(ii6.M0(2131753781, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                wl5Var.setText(ii6.M0(2131753775, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                wl5Var.setText(ii6.M0(2131745623, "SETTINGS"));
                return;
            }
            if (i == themeActivity.n0) {
                if (themeActivity.f == 3) {
                    wl5Var.setText(ii6.M0(2131752814, "BuildMyOwnTheme"));
                    return;
                } else {
                    wl5Var.setText(ii6.M0(2131751970, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                wl5Var.setText(ii6.M0(2131743747, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.q0) {
                wl5Var.setText(ii6.M0(2131752184, "ChatList"));
                return;
            }
            if (i == themeActivity.o0) {
                wl5Var.setText(ii6.M0(2131752815, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.x0) {
                wl5Var.setText(ii6.M0(2131752181, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.A0) {
                wl5Var.setText(ii6.M0(2131745285, "SelectTheme"));
                return;
            }
            if (i == themeActivity.M0) {
                wl5Var.setText(ii6.M0(2131754225, null));
                return;
            }
            if (i == themeActivity.K0) {
                wl5Var.setText(ii6.M0(2131747407, "OtherSettings"));
                return;
            } else if (i == themeActivity.J0) {
                wl5Var.setText(ii6.M0(2131748378, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.j0) {
                    wl5Var.setText(ii6.M0(2131748189, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((l01) view).setProgress(eyb.q);
            return;
        }
        if (i14 == 7) {
            cvb cvbVar = (cvb) view;
            if (i == themeActivity.Y) {
                cvbVar.f(ii6.M0(2131753777, "AutoNightLocation"), eyb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                cvbVar.f(ii6.M0(2131751116, "EnableAnimations"), mj7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                cvbVar.f(ii6.M0(2131745266, "SendByEnter"), mj7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                cvbVar.g(ii6.M0(2131746067, "RaiseToSpeak"), ii6.M0(2131746066, "RaiseToSpeakInfo"), hoa.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                cvbVar.g(ii6.M0(2131746069, "RaiseToListen"), ii6.M0(2131746068, "RaiseToListenInfo"), hoa.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                cvbVar.g(ii6.M0(2131747895, "NextMediaTap"), ii6.M0(2131747894, "NextMediaTapInfo"), hoa.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                cvbVar.g(ii6.M0(2131747073, null), ii6.M0(2131747072, "PauseMusicOnRecordInfo"), hoa.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                cvbVar.f(ii6.M0(2131747074, null), hoa.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                cvbVar.g(ii6.M0(2131751397, "DirectShare"), ii6.M0(2131751396, "DirectShareInfo"), hoa.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                cvbVar.g(ii6.M0(2131744964, null), ii6.M0(2131744963, null), themeActivity.getMessagesController().h5(), true, true);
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
                kb9 kb9Var = (kb9) view;
                if (i == themeActivity.I) {
                    kb9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    kb9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((bc8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                vyb vybVar = (vyb) view;
                int i21 = themeActivity.m0;
                vybVar.d(ii6.M0(i21 == 1 ? 2131748183 : i21 == 2 ? 2131748185 : 2131748187, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    dx7 dx7Var = (dx7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            dx7Var.b(ii6.M0(2131748930, null), ii6.M0(2131748929, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = eyb.o != 0;
                        String z0 = z ? eyb.z0() : ii6.M0(2131753769, "AutoNightThemeOff");
                        if (z) {
                            int i22 = eyb.o;
                            z0 = jo4.x(i22 == 1 ? ii6.M0(2131753773, "AutoNightScheduled") : i22 == 3 ? ii6.M0(2131753772, "AutoNightSystemDefault") : ii6.M0(2131753782, "AutoNightAdaptive"), " ", z0);
                        }
                        dx7Var.b(ii6.M0(2131753770, "AutoNightTheme"), z0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    eg9 eg9Var = (eg9) view;
                    g0 g0Var = (g0) eg9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((ob6) eg9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        yub yubVar = (yub) view;
        yubVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            yubVar.setSubtitle(null);
            int i23 = eyb.k6;
            yubVar.g(i23, i23);
            String M0 = ii6.M0(2131752525, null);
            i11 = themeActivity.changeUserColor;
            yubVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.C0) {
            yubVar.setSubtitle(null);
            int i24 = eyb.k6;
            yubVar.g(i24, i24);
            yubVar.o(R.drawable.msg_theme, ii6.M0(2131751240, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            yubVar.setSubtitle(null);
            int i25 = eyb.k6;
            yubVar.g(i25, i25);
            yubVar.o(R.drawable.msg_colors, ii6.M0(2131751671, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            yubVar.g(eyb.D5, eyb.A6);
            yubVar.o(R.drawable.msg2_animations, ii6.M0(2131748584, null), true);
            yubVar.setSubtitle(ii6.M0(2131748583, null));
            yubVar.x = (byte) 60;
            yubVar.s = 64;
            yubVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            yubVar.g(eyb.D5, eyb.A6);
            yubVar.o(R.drawable.msg2_sticker, ii6.M0(2131744417, null), true);
            yubVar.setSubtitle(ii6.M0(2131744416, null));
            yubVar.s = 64;
            yubVar.x = (byte) 60;
            yubVar.y = 20;
            return;
        }
        if (i == themeActivity.E0) {
            yubVar.g(eyb.D5, eyb.A6);
            yubVar.o(R.drawable.msg2_speech, ii6.M0(2131744864, null), false);
            yubVar.setSubtitle(ii6.M0(2131744890, null));
            yubVar.s = 64;
            yubVar.x = (byte) 60;
            yubVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, k1c] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, mc8] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, vf3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, eg9, java.lang.Object, os] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, syb] */
    /* JADX WARN: Type inference failed for: r1v8, types: [pyb] */
    /* JADX WARN: Type inference failed for: r1v9, types: [qqb] */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ?? k1cVar;
        View view;
        int i2;
        gr5 gr5Var;
        int i3;
        int i4;
        ayb aybVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new wwb(context);
                break;
            case 2:
                view = new ovb(context);
                break;
            case 3:
                view = new ama(context, (qs9) null);
                break;
            case 4:
                k1cVar = new k1c(context);
                k1cVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                k1cVar.a = textView;
                gzb.X(textView, eyb.A6, null);
                dt8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((ii6.a0 ? 5 : 3) | 16);
                boolean z = ii6.a0;
                k1cVar.addView(textView, j3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                k1cVar.b = imageView;
                gzb.s(imageView, eyb.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                k1cVar.addView(imageView, j3f.d(19, 14.0f, (ii6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = k1cVar;
                break;
            case 5:
                view = new wl5(context);
                break;
            case 6:
                view = new ryb(this, context);
                break;
            case 7:
                view = new cvb(context);
                break;
            case 8:
                view = new zyb(themeActivity, context);
                break;
            case 9:
                k1cVar = new syb(context, (byte) 0);
                k1cVar.b = new rc2[2];
                k1cVar.setOrientation(0);
                k1cVar.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    rc2[] rc2VarArr = (rc2[]) k1cVar.b;
                    if (i5 >= rc2VarArr.length) {
                        view = k1cVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        rc2 rc2Var = new rc2(context, (byte) 0);
                        rc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rc2Var.e = textPaint;
                        rc2Var.setWillNotDraw(false);
                        rc2Var.c = z2;
                        rc2Var.setContentDescription(ii6.M0(z2 ? 2131752182 : 2131752183, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        qc2 qc2Var = new qc2(rc2Var, context);
                        rc2Var.d = qc2Var;
                        qc2Var.setSize(bm.M(20.0f));
                        rc2Var.addView(qc2Var, j3f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = hoa.l1;
                        qc2Var.a(!z2 ? z3 : !z3, false);
                        rc2VarArr[i5] = rc2Var;
                        k1cVar.addView(((rc2[]) k1cVar.b)[i5], j3f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((rc2[]) k1cVar.b)[i5].setOnClickListener(new x6(r0, k1cVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new dx7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                tyb tybVar = new tyb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = tybVar;
                tybVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new rg9(-1, bm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final uyb uybVar = new uyb(context, aybVar, b);
                uybVar.setFocusable(false);
                uybVar.setItemAnimator(null);
                uybVar.setLayoutAnimation(null);
                uybVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                uybVar.setClipToPadding(false);
                ob6 ob6Var = new ob6();
                ob6Var.i1(0);
                uybVar.setLayoutManager(ob6Var);
                final g0 g0Var = new g0(themeActivity, context);
                uybVar.setAdapter(g0Var);
                uybVar.setOnItemClickListener(new sf9() { // from class: org.telegram.ui.e0
                    @Override // sf9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        dyb A0 = b2 == 1 ? eyb.J : eyb.A0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new y0c(A0, false, 1, false, b2 == 1));
                        } else {
                            cyb cybVar = (cyb) g0Var2.e.get(i6);
                            int i7 = A0.Z;
                            int i8 = cybVar.a;
                            if (i7 != i8) {
                                eyb.J1(A0, b2 == 1, i8, view3);
                                f24.q(A0, cybVar.a);
                                eyb.L1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new y0c(A0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = bm.M(52.0f);
                        int i9 = left - M;
                        uyb uybVar2 = uybVar;
                        if (i9 < 0) {
                            uybVar2.B0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > uybVar2.getMeasuredWidth()) {
                                uybVar2.B0(i10 - uybVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = uybVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = uybVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                uybVar.setOnItemLongClickListener((uf9) new y0a(this, g0Var, (byte) 14));
                uybVar.setLayoutParams(new rg9(-1, bm.M(62.0f)));
                view = uybVar;
                break;
            case 13:
                k1cVar = new pyb(themeActivity, context);
                view = k1cVar;
                break;
            case 14:
            case 18:
            default:
                view = new yub(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                k1cVar = new qqb(context, i2);
                view = k1cVar;
                break;
            case 16:
                gr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                k1cVar = new mc8(context, gr5Var, 0);
                k1cVar.setImportantForAccessibility(4);
                view = k1cVar;
                break;
            case 17:
                k1cVar = new vf3(context, themeActivity, themeActivity.f);
                k1cVar.setFocusable(false);
                k1cVar.setLayoutParams(new rg9(-1, -2));
                view = k1cVar;
                break;
            case 19:
                view = new kb9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                k1cVar = new os(context, null);
                k1cVar.g3 = new ArrayList();
                k1cVar.i3 = i3;
                k1cVar.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                k1cVar.setFocusable(false);
                k1cVar.setItemAnimator(null);
                k1cVar.setLayoutAnimation(null);
                ob6 ob6Var2 = new ob6(0, false);
                k1cVar.h3 = ob6Var2;
                k1cVar.setLayoutManager(ob6Var2);
                k1cVar.setAdapter(new js(k1cVar, b));
                k1cVar.i(new ks(k1cVar, b));
                k1cVar.setOnItemClickListener(new is((Object) k1cVar, themeActivity, context, b));
                k1cVar.G1();
                view = k1cVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new bc8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                od7 od7Var = new od7(context);
                od7Var.setDelegate(new y0a(this, od7Var, (byte) 13));
                view = od7Var;
                break;
            case 23:
                vyb vybVar = new vyb(context);
                vybVar.E = -1;
                vybVar.F = 1.0f;
                view = vybVar;
                break;
        }
        return new of9(view);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        if (fh9Var.f == 4) {
            ((k1c) fh9Var.a).setTypeChecked(fh9Var.b() == eyb.o);
        }
    }
}
