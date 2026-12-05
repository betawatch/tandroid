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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f0 extends sd9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // yd9
    public final int b() {
        return this.e.L0;
    }

    @Override // yd9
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
        if (i == themeActivity.g0 || i == themeActivity.a0 || i == themeActivity.w0 || i == themeActivity.C0 || i == themeActivity.I0) {
            return 2;
        }
        if (i == themeActivity.s0 || i == themeActivity.W || i == themeActivity.d0 || i == themeActivity.P || i == themeActivity.i0 || i == themeActivity.o0 || i == themeActivity.l0 || i == themeActivity.K || i == themeActivity.K0 || i == themeActivity.A0 || i == themeActivity.D0 || i == themeActivity.E0 || i == themeActivity.F0) {
            return 3;
        }
        if (i == themeActivity.S || i == themeActivity.T || i == themeActivity.U || i == themeActivity.V) {
            return 4;
        }
        if (i == themeActivity.X || i == themeActivity.e0 || i == themeActivity.h0 || i == themeActivity.y || i == themeActivity.j0 || i == themeActivity.x || i == themeActivity.m0 || i == themeActivity.k0 || i == themeActivity.u0 || i == themeActivity.x0 || i == themeActivity.J0 || i == themeActivity.G0 || i == themeActivity.H0) {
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
        if (i == i3 || i == themeActivity.E || i == themeActivity.t0) {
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
        if (i == themeActivity.n0) {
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
        if (i == themeActivity.p0) {
            return 11;
        }
        if (i == themeActivity.r0) {
            return 12;
        }
        i9 = themeActivity.bubbleRadiusRow;
        if (i == i9) {
            return 13;
        }
        i10 = themeActivity.backgroundRow;
        if (i == i10 || i == themeActivity.z0) {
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
        if (i == i13 || i == themeActivity.B0) {
            return 14;
        }
        if (i == themeActivity.v0) {
            return 15;
        }
        if (i == themeActivity.y0) {
            return 16;
        }
        if (i == themeActivity.q0) {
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
        return i == i15 ? 21 : 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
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
        int i14 = ue9Var.f;
        View view = ue9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            bub bubVar = (bub) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (lvb.o == 0 || lvb.J == null) {
                    bubVar.c(ag6.M0(2131753769, null), ag6.M0(2131753768, null), false, false);
                    return;
                } else {
                    bubVar.c(ag6.M0(2131753769, null), lvb.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = lvb.r;
                int i16 = i15 / 60;
                bubVar.c(ag6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = lvb.s;
                int i18 = i17 / 60;
                bubVar.c(ag6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                bubVar.c(ag6.M0(2131753766, "AutoNightUpdateLocation"), lvb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = kh7.e1().getInt("sortContactsBy", 0);
                bubVar.c(ag6.M0(2131744963, "SortBy"), i19 == 0 ? ag6.M0(2131751557, "Default") : i19 == 1 ? ag6.M0(2131744959, "FirstName") : ag6.M0(2131744958, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                bubVar.b(ag6.M0(2131749010, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = tla.n1;
                bubVar.c(ag6.M0(2131751324, "DistanceUnits"), i20 == 0 ? ag6.M0(2131751323, "DistanceUnitsAutomatic") : i20 == 1 ? ag6.M0(2131751322, "DistanceUnitsKilometers") : ag6.M0(2131751321, "DistanceUnitsMiles"), themeActivity.Q0, themeActivity.F0 >= 0);
                themeActivity.Q0 = false;
                return;
            } else if (i == themeActivity.M) {
                bubVar.c(ag6.M0(2131745471, null), s2a.a().a, themeActivity.R0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    bubVar.c(ag6.M0(2131748182, null), ag6.M0(tla.q0 ? 2131748180 : 2131748181, null), themeActivity.P0, false);
                    themeActivity.P0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            tsb tsbVar = (tsb) view;
            tsbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                tsbVar.setText(ag6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (lvb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                tsbVar.setText(ThemeActivity.x0());
                return;
            }
            if (i == themeActivity.w0) {
                tsbVar.setText(ag6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                tsbVar.setText(ag6.M0(2131748608, "LiteModeInfo"));
                return;
            } else {
                tsbVar.setFixedSize(12);
                tsbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            oyb oybVar = (oyb) view;
            if (i == themeActivity.S) {
                oybVar.a(ag6.M0(2131753778, "AutoNightDisabled"), lvb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                oybVar.a(ag6.M0(2131753772, "AutoNightScheduled"), lvb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                oybVar.a(ag6.M0(2131753781, "AutoNightAdaptive"), lvb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    oybVar.a(ag6.M0(2131753771, "AutoNightSystemDefault"), lvb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            pj5 pj5Var = (pj5) view;
            if (i == themeActivity.X) {
                pj5Var.setText(ag6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                pj5Var.setText(ag6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                pj5Var.setText(ag6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                pj5Var.setText(ag6.M0(2131745655, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    pj5Var.setText(ag6.M0(2131752812, "BuildMyOwnTheme"));
                    return;
                } else {
                    pj5Var.setText(ag6.M0(2131751968, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                pj5Var.setText(ag6.M0(2131743785, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                pj5Var.setText(ag6.M0(2131752182, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                pj5Var.setText(ag6.M0(2131752813, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.u0) {
                pj5Var.setText(ag6.M0(2131752179, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.x0) {
                pj5Var.setText(ag6.M0(2131745323, "SelectTheme"));
                return;
            }
            if (i == themeActivity.J0) {
                pj5Var.setText(ag6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.H0) {
                pj5Var.setText(ag6.M0(2131747439, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.G0) {
                    pj5Var.setText(ag6.M0(2131748403, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((b01) view).setProgress(lvb.q);
            return;
        }
        if (i14 == 7) {
            hsb hsbVar = (hsb) view;
            if (i == themeActivity.Y) {
                hsbVar.f(ag6.M0(2131753776, "AutoNightLocation"), lvb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                hsbVar.f(ag6.M0(2131751114, "EnableAnimations"), kh7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                hsbVar.f(ag6.M0(2131745304, "SendByEnter"), kh7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                hsbVar.g(ag6.M0(2131746099, "RaiseToSpeak"), ag6.M0(2131746098, "RaiseToSpeakInfo"), tla.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                hsbVar.g(ag6.M0(2131746101, "RaiseToListen"), ag6.M0(2131746100, "RaiseToListenInfo"), tla.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                hsbVar.g(ag6.M0(2131747927, "NextMediaTap"), ag6.M0(2131747926, "NextMediaTapInfo"), tla.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                hsbVar.g(ag6.M0(2131747105, null), ag6.M0(2131747104, "PauseMusicOnRecordInfo"), tla.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                hsbVar.f(ag6.M0(2131747106, null), tla.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                hsbVar.g(ag6.M0(2131751395, "DirectShare"), ag6.M0(2131751394, "DirectShareInfo"), tla.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                hsbVar.g(ag6.M0(2131745002, null), ag6.M0(2131745001, null), themeActivity.getMessagesController().h5(), true, true);
                return;
            } else {
                if (i == themeActivity.t0) {
                    hsbVar.f(ag6.M0(2131753660, "BlurInChat"), tla.f(), true);
                    return;
                }
                return;
            }
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((ze3) view).a();
                return;
            }
            if (i14 == 19) {
                a99 a99Var = (a99) view;
                if (i == themeActivity.I) {
                    a99Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    a99Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((s98) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    cv7 cv7Var = (cv7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            cv7Var.b(ag6.M0(2131748955, null), ag6.M0(2131748954, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = lvb.o != 0;
                        String A0 = z ? lvb.A0() : ag6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = lvb.o;
                            A0 = wx6.o(i21 == 1 ? ag6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? ag6.M0(2131753771, "AutoNightSystemDefault") : ag6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                        }
                        cv7Var.b(ag6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.G1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    td9 td9Var = (td9) view;
                    g0 g0Var = (g0) td9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((g96) td9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - pl.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        dsb dsbVar = (dsb) view;
        dsbVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            dsbVar.setSubtitle(null);
            int i22 = lvb.q6;
            dsbVar.g(i22, i22);
            String M0 = ag6.M0(2131752523, null);
            i11 = themeActivity.changeUserColor;
            dsbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.z0) {
            dsbVar.setSubtitle(null);
            int i23 = lvb.q6;
            dsbVar.g(i23, i23);
            dsbVar.o(R.drawable.msg_theme, ag6.M0(2131751238, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            dsbVar.setSubtitle(null);
            int i24 = lvb.q6;
            dsbVar.g(i24, i24);
            dsbVar.o(R.drawable.msg_colors, ag6.M0(2131751669, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            dsbVar.g(lvb.J5, lvb.G6);
            dsbVar.o(R.drawable.msg2_animations, ag6.M0(2131748609, null), true);
            dsbVar.setSubtitle(ag6.M0(2131748608, null));
            dsbVar.w = (byte) 60;
            dsbVar.s = 64;
            dsbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            dsbVar.g(lvb.J5, lvb.G6);
            dsbVar.o(R.drawable.msg2_sticker, ag6.M0(2131744455, null), true);
            dsbVar.setSubtitle(ag6.M0(2131744454, null));
            dsbVar.s = 64;
            dsbVar.w = (byte) 60;
            dsbVar.x = 20;
            return;
        }
        if (i == themeActivity.B0) {
            dsbVar.g(lvb.J5, lvb.G6);
            dsbVar.o(R.drawable.msg2_speech, ag6.M0(2131744902, null), false);
            dsbVar.setSubtitle(ag6.M0(2131744928, null));
            dsbVar.s = 64;
            dsbVar.w = (byte) 60;
            dsbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, oyb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, zvb] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        ?? oybVar;
        View view;
        int i2;
        zo5 zo5Var;
        int i3;
        int i4;
        hvb hvbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new bub(context);
                break;
            case 2:
                view = new tsb(context);
                break;
            case 3:
                view = new mja(context, (io9) null);
                break;
            case 4:
                oybVar = new oyb(context);
                oybVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                oybVar.a = textView;
                jwb.X(textView, lvb.G6, null);
                xq8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((ag6.a0 ? 5 : 3) | 16);
                boolean z = ag6.a0;
                oybVar.addView(textView, j0f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                oybVar.b = imageView;
                jwb.s(imageView, lvb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                oybVar.addView(imageView, j0f.d(19, 14.0f, (ag6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = oybVar;
                break;
            case 5:
                view = new pj5(context);
                break;
            case 6:
                view = new yvb(this, context);
                break;
            case 7:
                view = new hsb(context);
                break;
            case 8:
                view = new cwb(themeActivity, context);
                break;
            case 9:
                oybVar = new zvb(context, (byte) 0);
                oybVar.b = new ec2[2];
                oybVar.setOrientation(0);
                oybVar.setPadding(pl.M(21.0f), pl.M(10.0f), pl.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    ec2[] ec2VarArr = (ec2[]) oybVar.b;
                    if (i5 >= ec2VarArr.length) {
                        view = oybVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        ec2 ec2Var = new ec2(context, (byte) 0);
                        ec2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ec2Var.e = textPaint;
                        ec2Var.setWillNotDraw(false);
                        ec2Var.c = z2;
                        ec2Var.setContentDescription(ag6.M0(z2 ? 2131752180 : 2131752181, null));
                        textPaint.setTextSize(pl.M(13.0f));
                        dc2 dc2Var = new dc2(ec2Var, context);
                        ec2Var.d = dc2Var;
                        dc2Var.setSize(pl.M(20.0f));
                        ec2Var.addView(dc2Var, j0f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = tla.k1;
                        dc2Var.a(!z2 ? z3 : !z3, false);
                        ec2VarArr[i5] = ec2Var;
                        oybVar.addView(((ec2[]) oybVar.b)[i5], j0f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((ec2[]) oybVar.b)[i5].setOnClickListener(new w6(r0, oybVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new cv7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                awb awbVar = new awb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = awbVar;
                awbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new ge9(-1, pl.M(148.0f)));
                view = view2;
                break;
            case 12:
                final bwb bwbVar = new bwb(context, hvbVar, b);
                bwbVar.setFocusable(false);
                bwbVar.setItemAnimator(null);
                bwbVar.setLayoutAnimation(null);
                bwbVar.setPadding(pl.M(11.0f), 0, pl.M(11.0f), 0);
                bwbVar.setClipToPadding(false);
                g96 g96Var = new g96();
                g96Var.i1(0);
                bwbVar.setLayoutManager(g96Var);
                final g0 g0Var = new g0(themeActivity, context);
                bwbVar.setAdapter(g0Var);
                bwbVar.setOnItemClickListener(new hd9() { // from class: org.telegram.ui.e0
                    @Override // hd9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        kvb B0 = b2 == 1 ? lvb.J : lvb.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new cyb(B0, false, 1, false, b2 == 1));
                        } else {
                            jvb jvbVar = (jvb) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = jvbVar.a;
                            if (i7 != i8) {
                                lvb.I1(B0, b2 == 1, i8, view3);
                                i14.q(B0, jvbVar.a);
                                lvb.K1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new cyb(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = pl.M(52.0f);
                        int i9 = left - M;
                        bwb bwbVar2 = bwbVar;
                        if (i9 < 0) {
                            bwbVar2.A0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > bwbVar2.getMeasuredWidth()) {
                                bwbVar2.A0(i10 - bwbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = bwbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = bwbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                bwbVar.setOnItemLongClickListener((jd9) new q3a(this, g0Var, (byte) 11));
                bwbVar.setLayoutParams(new ge9(-1, pl.M(62.0f)));
                view = bwbVar;
                break;
            case 13:
                view = new wvb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new dsb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new unb(context, i2);
                break;
            case 16:
                zo5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View da8Var = new da8(context, zo5Var, 0);
                da8Var.setImportantForAccessibility(4);
                view = da8Var;
                break;
            case 17:
                View ze3Var = new ze3(context, themeActivity, themeActivity.f);
                ze3Var.setFocusable(false);
                ze3Var.setLayoutParams(new ge9(-1, -2));
                view = ze3Var;
                break;
            case 19:
                view = new a99(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                bs bsVar = new bs(context, null);
                bsVar.f3 = new ArrayList();
                bsVar.h3 = i3;
                bsVar.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
                bsVar.setFocusable(false);
                bsVar.setItemAnimator(null);
                bsVar.setLayoutAnimation(null);
                g96 g96Var2 = new g96(0, false);
                bsVar.g3 = g96Var2;
                bsVar.setLayoutManager(g96Var2);
                bsVar.setAdapter(new wr(bsVar, b));
                bsVar.i(new xr(bsVar, b));
                bsVar.setOnItemClickListener(new vr(bsVar, themeActivity, context, b));
                bsVar.F1();
                view = bsVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new s98(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new dd9(view);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        if (ue9Var.f == 4) {
            ((oyb) ue9Var.a).setTypeChecked(ue9Var.b() == lvb.o);
        }
    }
}
