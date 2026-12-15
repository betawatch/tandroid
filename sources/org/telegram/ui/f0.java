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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f0 extends cg9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // ig9
    public final int b() {
        return this.e.O0;
    }

    @Override // ig9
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

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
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
        int i14 = eh9Var.f;
        View view = eh9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            uwb uwbVar = (uwb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (cyb.o == 0 || cyb.J == null) {
                    uwbVar.c(hi6.M0(2131753770, null), hi6.M0(2131753769, null), false, false);
                    return;
                } else {
                    uwbVar.c(hi6.M0(2131753770, null), cyb.z0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = cyb.r;
                int i16 = i15 / 60;
                uwbVar.c(hi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = cyb.s;
                int i18 = i17 / 60;
                uwbVar.c(hi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                uwbVar.c(hi6.M0(2131753767, "AutoNightUpdateLocation"), cyb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = lj7.e1().getInt("sortContactsBy", 0);
                uwbVar.c(hi6.M0(2131744925, "SortBy"), i19 == 0 ? hi6.M0(2131751559, "Default") : i19 == 1 ? hi6.M0(2131744921, "FirstName") : hi6.M0(2131744920, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                uwbVar.b(hi6.M0(2131748985, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = goa.o1;
                uwbVar.c(hi6.M0(2131751326, "DistanceUnits"), i20 == 0 ? hi6.M0(2131751325, "DistanceUnitsAutomatic") : i20 == 1 ? hi6.M0(2131751324, "DistanceUnitsKilometers") : hi6.M0(2131751323, "DistanceUnitsMiles"), themeActivity.T0, themeActivity.I0 >= 0);
                themeActivity.T0 = false;
                return;
            } else if (i == themeActivity.M) {
                uwbVar.c(hi6.M0(2131745439, null), y4a.a().a, themeActivity.U0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    uwbVar.c(hi6.M0(2131748150, null), hi6.M0(goa.q0 ? 2131748148 : 2131748149, null), themeActivity.S0, false);
                    themeActivity.S0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            mvb mvbVar = (mvb) view;
            mvbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                mvbVar.setText(hi6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (cyb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                mvbVar.setText(ThemeActivity.y0());
                return;
            }
            if (i == themeActivity.z0) {
                mvbVar.setText(hi6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                mvbVar.setText(hi6.M0(2131748583, "LiteModeInfo"));
                return;
            } else {
                mvbVar.setFixedSize(12);
                mvbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            i1c i1cVar = (i1c) view;
            if (i == themeActivity.S) {
                i1cVar.a(hi6.M0(2131753779, "AutoNightDisabled"), cyb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                i1cVar.a(hi6.M0(2131753773, "AutoNightScheduled"), cyb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                i1cVar.a(hi6.M0(2131753782, "AutoNightAdaptive"), cyb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    i1cVar.a(hi6.M0(2131753772, "AutoNightSystemDefault"), cyb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            vl5 vl5Var = (vl5) view;
            if (i == themeActivity.X) {
                vl5Var.setText(hi6.M0(2131753774, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                vl5Var.setText(hi6.M0(2131753781, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                vl5Var.setText(hi6.M0(2131753775, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                vl5Var.setText(hi6.M0(2131745623, "SETTINGS"));
                return;
            }
            if (i == themeActivity.n0) {
                if (themeActivity.f == 3) {
                    vl5Var.setText(hi6.M0(2131752814, "BuildMyOwnTheme"));
                    return;
                } else {
                    vl5Var.setText(hi6.M0(2131751970, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                vl5Var.setText(hi6.M0(2131743747, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.q0) {
                vl5Var.setText(hi6.M0(2131752184, "ChatList"));
                return;
            }
            if (i == themeActivity.o0) {
                vl5Var.setText(hi6.M0(2131752815, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.x0) {
                vl5Var.setText(hi6.M0(2131752181, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.A0) {
                vl5Var.setText(hi6.M0(2131745285, "SelectTheme"));
                return;
            }
            if (i == themeActivity.M0) {
                vl5Var.setText(hi6.M0(2131754225, null));
                return;
            }
            if (i == themeActivity.K0) {
                vl5Var.setText(hi6.M0(2131747407, "OtherSettings"));
                return;
            } else if (i == themeActivity.J0) {
                vl5Var.setText(hi6.M0(2131748378, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.j0) {
                    vl5Var.setText(hi6.M0(2131748189, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((l01) view).setProgress(cyb.q);
            return;
        }
        if (i14 == 7) {
            avb avbVar = (avb) view;
            if (i == themeActivity.Y) {
                avbVar.f(hi6.M0(2131753777, "AutoNightLocation"), cyb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                avbVar.f(hi6.M0(2131751116, "EnableAnimations"), lj7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                avbVar.f(hi6.M0(2131745266, "SendByEnter"), lj7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                avbVar.g(hi6.M0(2131746067, "RaiseToSpeak"), hi6.M0(2131746066, "RaiseToSpeakInfo"), goa.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                avbVar.g(hi6.M0(2131746069, "RaiseToListen"), hi6.M0(2131746068, "RaiseToListenInfo"), goa.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                avbVar.g(hi6.M0(2131747895, "NextMediaTap"), hi6.M0(2131747894, "NextMediaTapInfo"), goa.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                avbVar.g(hi6.M0(2131747073, null), hi6.M0(2131747072, "PauseMusicOnRecordInfo"), goa.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                avbVar.f(hi6.M0(2131747074, null), goa.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                avbVar.g(hi6.M0(2131751397, "DirectShare"), hi6.M0(2131751396, "DirectShareInfo"), goa.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                avbVar.g(hi6.M0(2131744964, null), hi6.M0(2131744963, null), themeActivity.getMessagesController().h5(), true, true);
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
                jb9 jb9Var = (jb9) view;
                if (i == themeActivity.I) {
                    jb9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    jb9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((ac8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                tyb tybVar = (tyb) view;
                int i21 = themeActivity.m0;
                tybVar.d(hi6.M0(i21 == 1 ? 2131748183 : i21 == 2 ? 2131748185 : 2131748187, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    cx7 cx7Var = (cx7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            cx7Var.b(hi6.M0(2131748930, null), hi6.M0(2131748929, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = cyb.o != 0;
                        String z0 = z ? cyb.z0() : hi6.M0(2131753769, "AutoNightThemeOff");
                        if (z) {
                            int i22 = cyb.o;
                            z0 = io4.x(i22 == 1 ? hi6.M0(2131753773, "AutoNightScheduled") : i22 == 3 ? hi6.M0(2131753772, "AutoNightSystemDefault") : hi6.M0(2131753782, "AutoNightAdaptive"), " ", z0);
                        }
                        cx7Var.b(hi6.M0(2131753770, "AutoNightTheme"), z0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    dg9 dg9Var = (dg9) view;
                    g0 g0Var = (g0) dg9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((nb6) dg9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        wub wubVar = (wub) view;
        wubVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            wubVar.setSubtitle(null);
            int i23 = cyb.k6;
            wubVar.g(i23, i23);
            String M0 = hi6.M0(2131752525, null);
            i11 = themeActivity.changeUserColor;
            wubVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.C0) {
            wubVar.setSubtitle(null);
            int i24 = cyb.k6;
            wubVar.g(i24, i24);
            wubVar.o(R.drawable.msg_theme, hi6.M0(2131751240, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            wubVar.setSubtitle(null);
            int i25 = cyb.k6;
            wubVar.g(i25, i25);
            wubVar.o(R.drawable.msg_colors, hi6.M0(2131751671, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            wubVar.g(cyb.D5, cyb.A6);
            wubVar.o(R.drawable.msg2_animations, hi6.M0(2131748584, null), true);
            wubVar.setSubtitle(hi6.M0(2131748583, null));
            wubVar.x = (byte) 60;
            wubVar.s = 64;
            wubVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            wubVar.g(cyb.D5, cyb.A6);
            wubVar.o(R.drawable.msg2_sticker, hi6.M0(2131744417, null), true);
            wubVar.setSubtitle(hi6.M0(2131744416, null));
            wubVar.s = 64;
            wubVar.x = (byte) 60;
            wubVar.y = 20;
            return;
        }
        if (i == themeActivity.E0) {
            wubVar.g(cyb.D5, cyb.A6);
            wubVar.o(R.drawable.msg2_speech, hi6.M0(2131744864, null), false);
            wubVar.setSubtitle(hi6.M0(2131744890, null));
            wubVar.s = 64;
            wubVar.x = (byte) 60;
            wubVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, i1c] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, lc8] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, vf3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, dg9, java.lang.Object, os] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, qyb] */
    /* JADX WARN: Type inference failed for: r1v8, types: [nyb] */
    /* JADX WARN: Type inference failed for: r1v9, types: [mqb] */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        ?? i1cVar;
        View view;
        int i2;
        fr5 fr5Var;
        int i3;
        int i4;
        yxb yxbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new uwb(context);
                break;
            case 2:
                view = new mvb(context);
                break;
            case 3:
                view = new zla(context, (ps9) null);
                break;
            case 4:
                i1cVar = new i1c(context);
                i1cVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                i1cVar.a = textView;
                ezb.X(textView, cyb.A6, null);
                ct8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((hi6.a0 ? 5 : 3) | 16);
                boolean z = hi6.a0;
                i1cVar.addView(textView, h3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                i1cVar.b = imageView;
                ezb.s(imageView, cyb.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                i1cVar.addView(imageView, h3f.d(19, 14.0f, (hi6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = i1cVar;
                break;
            case 5:
                view = new vl5(context);
                break;
            case 6:
                view = new pyb(this, context);
                break;
            case 7:
                view = new avb(context);
                break;
            case 8:
                view = new xyb(themeActivity, context);
                break;
            case 9:
                i1cVar = new qyb(context, (byte) 0);
                i1cVar.b = new rc2[2];
                i1cVar.setOrientation(0);
                i1cVar.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    rc2[] rc2VarArr = (rc2[]) i1cVar.b;
                    if (i5 >= rc2VarArr.length) {
                        view = i1cVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        rc2 rc2Var = new rc2(context, (byte) 0);
                        rc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rc2Var.e = textPaint;
                        rc2Var.setWillNotDraw(false);
                        rc2Var.c = z2;
                        rc2Var.setContentDescription(hi6.M0(z2 ? 2131752182 : 2131752183, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        qc2 qc2Var = new qc2(rc2Var, context);
                        rc2Var.d = qc2Var;
                        qc2Var.setSize(bm.M(20.0f));
                        rc2Var.addView(qc2Var, h3f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = goa.l1;
                        qc2Var.a(!z2 ? z3 : !z3, false);
                        rc2VarArr[i5] = rc2Var;
                        i1cVar.addView(((rc2[]) i1cVar.b)[i5], h3f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((rc2[]) i1cVar.b)[i5].setOnClickListener(new x6(r0, i1cVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new cx7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                ryb rybVar = new ryb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = rybVar;
                rybVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new qg9(-1, bm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final syb sybVar = new syb(context, yxbVar, b);
                sybVar.setFocusable(false);
                sybVar.setItemAnimator(null);
                sybVar.setLayoutAnimation(null);
                sybVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                sybVar.setClipToPadding(false);
                nb6 nb6Var = new nb6();
                nb6Var.i1(0);
                sybVar.setLayoutManager(nb6Var);
                final g0 g0Var = new g0(themeActivity, context);
                sybVar.setAdapter(g0Var);
                sybVar.setOnItemClickListener(new rf9() { // from class: org.telegram.ui.e0
                    @Override // rf9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        byb A0 = b2 == 1 ? cyb.J : cyb.A0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new w0c(A0, false, 1, false, b2 == 1));
                        } else {
                            ayb aybVar = (ayb) g0Var2.e.get(i6);
                            int i7 = A0.Z;
                            int i8 = aybVar.a;
                            if (i7 != i8) {
                                cyb.J1(A0, b2 == 1, i8, view3);
                                e24.q(A0, aybVar.a);
                                cyb.L1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new w0c(A0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = bm.M(52.0f);
                        int i9 = left - M;
                        syb sybVar2 = sybVar;
                        if (i9 < 0) {
                            sybVar2.B0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > sybVar2.getMeasuredWidth()) {
                                sybVar2.B0(i10 - sybVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = sybVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = sybVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                sybVar.setOnItemLongClickListener((tf9) new x0a(this, g0Var, (byte) 14));
                sybVar.setLayoutParams(new qg9(-1, bm.M(62.0f)));
                view = sybVar;
                break;
            case 13:
                i1cVar = new nyb(themeActivity, context);
                view = i1cVar;
                break;
            case 14:
            case 18:
            default:
                view = new wub(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                i1cVar = new mqb(context, i2);
                view = i1cVar;
                break;
            case 16:
                fr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                i1cVar = new lc8(context, fr5Var, 0);
                i1cVar.setImportantForAccessibility(4);
                view = i1cVar;
                break;
            case 17:
                i1cVar = new vf3(context, themeActivity, themeActivity.f);
                i1cVar.setFocusable(false);
                i1cVar.setLayoutParams(new qg9(-1, -2));
                view = i1cVar;
                break;
            case 19:
                view = new jb9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                i1cVar = new os(context, null);
                i1cVar.g3 = new ArrayList();
                i1cVar.i3 = i3;
                i1cVar.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                i1cVar.setFocusable(false);
                i1cVar.setItemAnimator(null);
                i1cVar.setLayoutAnimation(null);
                nb6 nb6Var2 = new nb6(0, false);
                i1cVar.h3 = nb6Var2;
                i1cVar.setLayoutManager(nb6Var2);
                i1cVar.setAdapter(new js(i1cVar, b));
                i1cVar.i(new ks(i1cVar, b));
                i1cVar.setOnItemClickListener(new is((Object) i1cVar, themeActivity, context, b));
                i1cVar.G1();
                view = i1cVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new ac8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                nd7 nd7Var = new nd7(context);
                nd7Var.setDelegate(new x0a(this, nd7Var, (byte) 13));
                view = nd7Var;
                break;
            case 23:
                tyb tybVar = new tyb(context);
                tybVar.E = -1;
                tybVar.F = 1.0f;
                view = tybVar;
                break;
        }
        return new nf9(view);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        if (eh9Var.f == 4) {
            ((i1c) eh9Var.a).setTypeChecked(eh9Var.b() == cyb.o);
        }
    }
}
