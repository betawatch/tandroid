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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f0 extends zf9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // fg9
    public final int b() {
        return this.e.O0;
    }

    @Override // fg9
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

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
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
        int i14 = bh9Var.f;
        View view = bh9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            nwb nwbVar = (nwb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (vxb.o == 0 || vxb.J == null) {
                    nwbVar.c(fi6.M0(2131753770, null), fi6.M0(2131753769, null), false, false);
                    return;
                } else {
                    nwbVar.c(fi6.M0(2131753770, null), vxb.z0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = vxb.r;
                int i16 = i15 / 60;
                nwbVar.c(fi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = vxb.s;
                int i18 = i17 / 60;
                nwbVar.c(fi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                nwbVar.c(fi6.M0(2131753767, "AutoNightUpdateLocation"), vxb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = ij7.e1().getInt("sortContactsBy", 0);
                nwbVar.c(fi6.M0(2131744925, "SortBy"), i19 == 0 ? fi6.M0(2131751559, "Default") : i19 == 1 ? fi6.M0(2131744921, "FirstName") : fi6.M0(2131744920, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                nwbVar.b(fi6.M0(2131748985, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = doa.o1;
                nwbVar.c(fi6.M0(2131751326, "DistanceUnits"), i20 == 0 ? fi6.M0(2131751325, "DistanceUnitsAutomatic") : i20 == 1 ? fi6.M0(2131751324, "DistanceUnitsKilometers") : fi6.M0(2131751323, "DistanceUnitsMiles"), themeActivity.T0, themeActivity.I0 >= 0);
                themeActivity.T0 = false;
                return;
            } else if (i == themeActivity.M) {
                nwbVar.c(fi6.M0(2131745439, null), v4a.a().a, themeActivity.U0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    nwbVar.c(fi6.M0(2131748150, null), fi6.M0(doa.q0 ? 2131748148 : 2131748149, null), themeActivity.S0, false);
                    themeActivity.S0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            fvb fvbVar = (fvb) view;
            fvbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                fvbVar.setText(fi6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (vxb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                fvbVar.setText(ThemeActivity.y0());
                return;
            }
            if (i == themeActivity.z0) {
                fvbVar.setText(fi6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                fvbVar.setText(fi6.M0(2131748583, "LiteModeInfo"));
                return;
            } else {
                fvbVar.setFixedSize(12);
                fvbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            b1c b1cVar = (b1c) view;
            if (i == themeActivity.S) {
                b1cVar.a(fi6.M0(2131753779, "AutoNightDisabled"), vxb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                b1cVar.a(fi6.M0(2131753773, "AutoNightScheduled"), vxb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                b1cVar.a(fi6.M0(2131753782, "AutoNightAdaptive"), vxb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    b1cVar.a(fi6.M0(2131753772, "AutoNightSystemDefault"), vxb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            tl5 tl5Var = (tl5) view;
            if (i == themeActivity.X) {
                tl5Var.setText(fi6.M0(2131753774, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                tl5Var.setText(fi6.M0(2131753781, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                tl5Var.setText(fi6.M0(2131753775, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                tl5Var.setText(fi6.M0(2131745623, "SETTINGS"));
                return;
            }
            if (i == themeActivity.n0) {
                if (themeActivity.f == 3) {
                    tl5Var.setText(fi6.M0(2131752814, "BuildMyOwnTheme"));
                    return;
                } else {
                    tl5Var.setText(fi6.M0(2131751970, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                tl5Var.setText(fi6.M0(2131743747, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.q0) {
                tl5Var.setText(fi6.M0(2131752184, "ChatList"));
                return;
            }
            if (i == themeActivity.o0) {
                tl5Var.setText(fi6.M0(2131752815, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.x0) {
                tl5Var.setText(fi6.M0(2131752181, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.A0) {
                tl5Var.setText(fi6.M0(2131745285, "SelectTheme"));
                return;
            }
            if (i == themeActivity.M0) {
                tl5Var.setText(fi6.M0(2131754225, null));
                return;
            }
            if (i == themeActivity.K0) {
                tl5Var.setText(fi6.M0(2131747407, "OtherSettings"));
                return;
            } else if (i == themeActivity.J0) {
                tl5Var.setText(fi6.M0(2131748378, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.j0) {
                    tl5Var.setText(fi6.M0(2131748189, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((l01) view).setProgress(vxb.q);
            return;
        }
        if (i14 == 7) {
            tub tubVar = (tub) view;
            if (i == themeActivity.Y) {
                tubVar.f(fi6.M0(2131753777, "AutoNightLocation"), vxb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                tubVar.f(fi6.M0(2131751116, "EnableAnimations"), ij7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                tubVar.f(fi6.M0(2131745266, "SendByEnter"), ij7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                tubVar.g(fi6.M0(2131746067, "RaiseToSpeak"), fi6.M0(2131746066, "RaiseToSpeakInfo"), doa.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                tubVar.g(fi6.M0(2131746069, "RaiseToListen"), fi6.M0(2131746068, "RaiseToListenInfo"), doa.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                tubVar.g(fi6.M0(2131747895, "NextMediaTap"), fi6.M0(2131747894, "NextMediaTapInfo"), doa.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                tubVar.g(fi6.M0(2131747073, null), fi6.M0(2131747072, "PauseMusicOnRecordInfo"), doa.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                tubVar.f(fi6.M0(2131747074, null), doa.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                tubVar.g(fi6.M0(2131751397, "DirectShare"), fi6.M0(2131751396, "DirectShareInfo"), doa.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                tubVar.g(fi6.M0(2131744964, null), fi6.M0(2131744963, null), themeActivity.getMessagesController().h5(), true, true);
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
                gb9 gb9Var = (gb9) view;
                if (i == themeActivity.I) {
                    gb9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    gb9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((xb8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                myb mybVar = (myb) view;
                int i21 = themeActivity.m0;
                mybVar.d(fi6.M0(i21 == 1 ? 2131748183 : i21 == 2 ? 2131748185 : 2131748187, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    zw7 zw7Var = (zw7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            zw7Var.b(fi6.M0(2131748930, null), fi6.M0(2131748929, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = vxb.o != 0;
                        String z0 = z ? vxb.z0() : fi6.M0(2131753769, "AutoNightThemeOff");
                        if (z) {
                            int i22 = vxb.o;
                            z0 = go4.x(i22 == 1 ? fi6.M0(2131753773, "AutoNightScheduled") : i22 == 3 ? fi6.M0(2131753772, "AutoNightSystemDefault") : fi6.M0(2131753782, "AutoNightAdaptive"), " ", z0);
                        }
                        zw7Var.b(fi6.M0(2131753770, "AutoNightTheme"), z0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    ag9 ag9Var = (ag9) view;
                    g0 g0Var = (g0) ag9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((lb6) ag9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        pub pubVar = (pub) view;
        pubVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            pubVar.setSubtitle(null);
            int i23 = vxb.k6;
            pubVar.g(i23, i23);
            String M0 = fi6.M0(2131752525, null);
            i11 = themeActivity.changeUserColor;
            pubVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.C0) {
            pubVar.setSubtitle(null);
            int i24 = vxb.k6;
            pubVar.g(i24, i24);
            pubVar.o(R.drawable.msg_theme, fi6.M0(2131751240, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            pubVar.setSubtitle(null);
            int i25 = vxb.k6;
            pubVar.g(i25, i25);
            pubVar.o(R.drawable.msg_colors, fi6.M0(2131751671, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            pubVar.g(vxb.D5, vxb.A6);
            pubVar.o(R.drawable.msg2_animations, fi6.M0(2131748584, null), true);
            pubVar.setSubtitle(fi6.M0(2131748583, null));
            pubVar.x = (byte) 60;
            pubVar.s = 64;
            pubVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            pubVar.g(vxb.D5, vxb.A6);
            pubVar.o(R.drawable.msg2_sticker, fi6.M0(2131744417, null), true);
            pubVar.setSubtitle(fi6.M0(2131744416, null));
            pubVar.s = 64;
            pubVar.x = (byte) 60;
            pubVar.y = 20;
            return;
        }
        if (i == themeActivity.E0) {
            pubVar.g(vxb.D5, vxb.A6);
            pubVar.o(R.drawable.msg2_speech, fi6.M0(2131744864, null), false);
            pubVar.setSubtitle(fi6.M0(2131744890, null));
            pubVar.s = 64;
            pubVar.x = (byte) 60;
            pubVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, b1c] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, ic8] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, vf3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [ag9, android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, java.lang.Object, os] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, jyb] */
    /* JADX WARN: Type inference failed for: r1v8, types: [gyb] */
    /* JADX WARN: Type inference failed for: r1v9, types: [fqb] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        ?? b1cVar;
        View view;
        int i2;
        dr5 dr5Var;
        int i3;
        int i4;
        rxb rxbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new nwb(context);
                break;
            case 2:
                view = new fvb(context);
                break;
            case 3:
                view = new wla(context, (ms9) null);
                break;
            case 4:
                b1cVar = new b1c(context);
                b1cVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                b1cVar.a = textView;
                xyb.X(textView, vxb.A6, null);
                zs8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((fi6.a0 ? 5 : 3) | 16);
                boolean z = fi6.a0;
                b1cVar.addView(textView, x2f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                b1cVar.b = imageView;
                xyb.s(imageView, vxb.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                b1cVar.addView(imageView, x2f.d(19, 14.0f, (fi6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = b1cVar;
                break;
            case 5:
                view = new tl5(context);
                break;
            case 6:
                view = new iyb(this, context);
                break;
            case 7:
                view = new tub(context);
                break;
            case 8:
                view = new qyb(themeActivity, context);
                break;
            case 9:
                b1cVar = new jyb(context, (byte) 0);
                b1cVar.b = new rc2[2];
                b1cVar.setOrientation(0);
                b1cVar.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    rc2[] rc2VarArr = (rc2[]) b1cVar.b;
                    if (i5 >= rc2VarArr.length) {
                        view = b1cVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        rc2 rc2Var = new rc2(context, (byte) 0);
                        rc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rc2Var.e = textPaint;
                        rc2Var.setWillNotDraw(false);
                        rc2Var.c = z2;
                        rc2Var.setContentDescription(fi6.M0(z2 ? 2131752182 : 2131752183, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        qc2 qc2Var = new qc2(rc2Var, context);
                        rc2Var.d = qc2Var;
                        qc2Var.setSize(bm.M(20.0f));
                        rc2Var.addView(qc2Var, x2f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = doa.l1;
                        qc2Var.a(!z2 ? z3 : !z3, false);
                        rc2VarArr[i5] = rc2Var;
                        b1cVar.addView(((rc2[]) b1cVar.b)[i5], x2f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((rc2[]) b1cVar.b)[i5].setOnClickListener(new x6(r0, b1cVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new zw7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                kyb kybVar = new kyb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = kybVar;
                kybVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new ng9(-1, bm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final lyb lybVar = new lyb(context, rxbVar, b);
                lybVar.setFocusable(false);
                lybVar.setItemAnimator(null);
                lybVar.setLayoutAnimation(null);
                lybVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                lybVar.setClipToPadding(false);
                lb6 lb6Var = new lb6();
                lb6Var.i1(0);
                lybVar.setLayoutManager(lb6Var);
                final g0 g0Var = new g0(themeActivity, context);
                lybVar.setAdapter(g0Var);
                lybVar.setOnItemClickListener(new of9() { // from class: org.telegram.ui.e0
                    @Override // of9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        uxb A0 = b2 == 1 ? vxb.J : vxb.A0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new p0c(A0, false, 1, false, b2 == 1));
                        } else {
                            txb txbVar = (txb) g0Var2.e.get(i6);
                            int i7 = A0.Z;
                            int i8 = txbVar.a;
                            if (i7 != i8) {
                                vxb.J1(A0, b2 == 1, i8, view3);
                                c24.q(A0, txbVar.a);
                                vxb.L1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new p0c(A0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = bm.M(52.0f);
                        int i9 = left - M;
                        lyb lybVar2 = lybVar;
                        if (i9 < 0) {
                            lybVar2.B0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > lybVar2.getMeasuredWidth()) {
                                lybVar2.B0(i10 - lybVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = lybVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = lybVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                lybVar.setOnItemLongClickListener((qf9) new u0a(this, g0Var, (byte) 14));
                lybVar.setLayoutParams(new ng9(-1, bm.M(62.0f)));
                view = lybVar;
                break;
            case 13:
                b1cVar = new gyb(themeActivity, context);
                view = b1cVar;
                break;
            case 14:
            case 18:
            default:
                view = new pub(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                b1cVar = new fqb(context, i2);
                view = b1cVar;
                break;
            case 16:
                dr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                b1cVar = new ic8(context, dr5Var, 0);
                b1cVar.setImportantForAccessibility(4);
                view = b1cVar;
                break;
            case 17:
                b1cVar = new vf3(context, themeActivity, themeActivity.f);
                b1cVar.setFocusable(false);
                b1cVar.setLayoutParams(new ng9(-1, -2));
                view = b1cVar;
                break;
            case 19:
                view = new gb9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                b1cVar = new os(context, null);
                b1cVar.g3 = new ArrayList();
                b1cVar.i3 = i3;
                b1cVar.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                b1cVar.setFocusable(false);
                b1cVar.setItemAnimator(null);
                b1cVar.setLayoutAnimation(null);
                lb6 lb6Var2 = new lb6(0, false);
                b1cVar.h3 = lb6Var2;
                b1cVar.setLayoutManager(lb6Var2);
                b1cVar.setAdapter(new js(b1cVar, b));
                b1cVar.i(new ks(b1cVar, b));
                b1cVar.setOnItemClickListener(new is((Object) b1cVar, themeActivity, context, b));
                b1cVar.G1();
                view = b1cVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new xb8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                kd7 kd7Var = new kd7(context);
                kd7Var.setDelegate(new u0a(this, kd7Var, (byte) 13));
                view = kd7Var;
                break;
            case 23:
                myb mybVar = new myb(context);
                mybVar.E = -1;
                mybVar.F = 1.0f;
                view = mybVar;
                break;
        }
        return new kf9(view);
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        if (bh9Var.f == 4) {
            ((b1c) bh9Var.a).setTypeChecked(bh9Var.b() == vxb.o);
        }
    }
}
