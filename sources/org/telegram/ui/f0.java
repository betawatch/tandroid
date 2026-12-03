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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class f0 extends lc9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // sc9
    public final int b() {
        return this.e.L0;
    }

    @Override // sc9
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

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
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
        int i14 = pd9Var.f;
        View view = pd9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            osb osbVar = (osb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (wtb.o == 0 || wtb.J == null) {
                    osbVar.c(qf6.M0(2131753769, null), qf6.M0(2131753768, null), false, false);
                    return;
                } else {
                    osbVar.c(qf6.M0(2131753769, null), wtb.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = wtb.r;
                int i16 = i15 / 60;
                osbVar.c(qf6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = wtb.s;
                int i18 = i17 / 60;
                osbVar.c(qf6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                osbVar.c(qf6.M0(2131753766, "AutoNightUpdateLocation"), wtb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = ah7.e1().getInt("sortContactsBy", 0);
                osbVar.c(qf6.M0(2131745004, "SortBy"), i19 == 0 ? qf6.M0(2131751557, "Default") : i19 == 1 ? qf6.M0(2131745000, "FirstName") : qf6.M0(2131744999, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                osbVar.b(qf6.M0(2131749010, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = mka.n1;
                osbVar.c(qf6.M0(2131751324, "DistanceUnits"), i20 == 0 ? qf6.M0(2131751323, "DistanceUnitsAutomatic") : i20 == 1 ? qf6.M0(2131751322, "DistanceUnitsKilometers") : qf6.M0(2131751321, "DistanceUnitsMiles"), themeActivity.Q0, themeActivity.F0 >= 0);
                themeActivity.Q0 = false;
                return;
            } else if (i == themeActivity.M) {
                osbVar.c(qf6.M0(2131745512, null), m1a.a().a, themeActivity.R0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    osbVar.c(qf6.M0(2131748182, null), qf6.M0(mka.q0 ? 2131748180 : 2131748181, null), themeActivity.P0, false);
                    themeActivity.P0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            grb grbVar = (grb) view;
            grbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                grbVar.setText(qf6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (wtb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                grbVar.setText(ThemeActivity.x0());
                return;
            }
            if (i == themeActivity.w0) {
                grbVar.setText(qf6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                grbVar.setText(qf6.M0(2131748608, "LiteModeInfo"));
                return;
            } else {
                grbVar.setFixedSize(12);
                grbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            xwb xwbVar = (xwb) view;
            if (i == themeActivity.S) {
                xwbVar.a(qf6.M0(2131753778, "AutoNightDisabled"), wtb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                xwbVar.a(qf6.M0(2131753772, "AutoNightScheduled"), wtb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                xwbVar.a(qf6.M0(2131753781, "AutoNightAdaptive"), wtb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    xwbVar.a(qf6.M0(2131753771, "AutoNightSystemDefault"), wtb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            hj5 hj5Var = (hj5) view;
            if (i == themeActivity.X) {
                hj5Var.setText(qf6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                hj5Var.setText(qf6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                hj5Var.setText(qf6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                hj5Var.setText(qf6.M0(2131745696, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    hj5Var.setText(qf6.M0(2131752812, "BuildMyOwnTheme"));
                    return;
                } else {
                    hj5Var.setText(qf6.M0(2131751968, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                hj5Var.setText(qf6.M0(2131743828, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                hj5Var.setText(qf6.M0(2131752182, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                hj5Var.setText(qf6.M0(2131752813, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.u0) {
                hj5Var.setText(qf6.M0(2131752179, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.x0) {
                hj5Var.setText(qf6.M0(2131745364, "SelectTheme"));
                return;
            }
            if (i == themeActivity.J0) {
                hj5Var.setText(qf6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.H0) {
                hj5Var.setText(qf6.M0(2131747479, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.G0) {
                    hj5Var.setText(qf6.M0(2131748403, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((b01) view).setProgress(wtb.q);
            return;
        }
        if (i14 == 7) {
            uqb uqbVar = (uqb) view;
            if (i == themeActivity.Y) {
                uqbVar.f(qf6.M0(2131753776, "AutoNightLocation"), wtb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                uqbVar.f(qf6.M0(2131751114, "EnableAnimations"), ah7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                uqbVar.f(qf6.M0(2131745345, "SendByEnter"), ah7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                uqbVar.g(qf6.M0(2131746139, "RaiseToSpeak"), qf6.M0(2131746138, "RaiseToSpeakInfo"), mka.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                uqbVar.g(qf6.M0(2131746141, "RaiseToListen"), qf6.M0(2131746140, "RaiseToListenInfo"), mka.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                uqbVar.g(qf6.M0(2131747967, "NextMediaTap"), qf6.M0(2131747966, "NextMediaTapInfo"), mka.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                uqbVar.g(qf6.M0(2131747145, null), qf6.M0(2131747144, "PauseMusicOnRecordInfo"), mka.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                uqbVar.f(qf6.M0(2131747146, null), mka.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                uqbVar.g(qf6.M0(2131751395, "DirectShare"), qf6.M0(2131751394, "DirectShareInfo"), mka.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                uqbVar.g(qf6.M0(2131745043, null), qf6.M0(2131745042, null), themeActivity.getMessagesController().h5(), true, true);
                return;
            } else {
                if (i == themeActivity.t0) {
                    uqbVar.f(qf6.M0(2131753660, "BlurInChat"), mka.f(), true);
                    return;
                }
                return;
            }
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((af3) view).a();
                return;
            }
            if (i14 == 19) {
                r79 r79Var = (r79) view;
                if (i == themeActivity.I) {
                    r79Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    r79Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((k88) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    qt7 qt7Var = (qt7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            qt7Var.b(qf6.M0(2131748955, null), qf6.M0(2131748954, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = wtb.o != 0;
                        String A0 = z ? wtb.A0() : qf6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = wtb.o;
                            A0 = en4.x(i21 == 1 ? qf6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? qf6.M0(2131753771, "AutoNightSystemDefault") : qf6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                        }
                        qt7Var.b(qf6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    mc9 mc9Var = (mc9) view;
                    g0 g0Var = (g0) mc9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((w86) mc9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - pl.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        qqb qqbVar = (qqb) view;
        qqbVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            qqbVar.setSubtitle(null);
            int i22 = wtb.q6;
            qqbVar.g(i22, i22);
            String M0 = qf6.M0(2131752523, null);
            i11 = themeActivity.changeUserColor;
            qqbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.z0) {
            qqbVar.setSubtitle(null);
            int i23 = wtb.q6;
            qqbVar.g(i23, i23);
            qqbVar.o(R.drawable.msg_theme, qf6.M0(2131751238, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            qqbVar.setSubtitle(null);
            int i24 = wtb.q6;
            qqbVar.g(i24, i24);
            qqbVar.o(R.drawable.msg_colors, qf6.M0(2131751669, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            qqbVar.g(wtb.J5, wtb.G6);
            qqbVar.o(R.drawable.msg2_animations, qf6.M0(2131748609, null), true);
            qqbVar.setSubtitle(qf6.M0(2131748608, null));
            qqbVar.w = (byte) 60;
            qqbVar.s = 64;
            qqbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            qqbVar.g(wtb.J5, wtb.G6);
            qqbVar.o(R.drawable.msg2_sticker, qf6.M0(2131744498, null), true);
            qqbVar.setSubtitle(qf6.M0(2131744497, null));
            qqbVar.s = 64;
            qqbVar.w = (byte) 60;
            qqbVar.x = 20;
            return;
        }
        if (i == themeActivity.B0) {
            qqbVar.g(wtb.J5, wtb.G6);
            qqbVar.o(R.drawable.msg2_speech, qf6.M0(2131744943, null), false);
            qqbVar.setSubtitle(qf6.M0(2131744969, null));
            qqbVar.s = 64;
            qqbVar.w = (byte) 60;
            qqbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, xwb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, kub] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ?? xwbVar;
        View view;
        int i2;
        so5 so5Var;
        int i3;
        int i4;
        stb stbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new osb(context);
                break;
            case 2:
                view = new grb(context);
                break;
            case 3:
                view = new fia(context, (ep9) null);
                break;
            case 4:
                xwbVar = new xwb(context);
                xwbVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                xwbVar.a = textView;
                uub.X(textView, wtb.G6, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((qf6.a0 ? 5 : 3) | 16);
                boolean z = qf6.a0;
                xwbVar.addView(textView, sye.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                xwbVar.b = imageView;
                uub.s(imageView, wtb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                xwbVar.addView(imageView, sye.d(19, 14.0f, (qf6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = xwbVar;
                break;
            case 5:
                view = new hj5(context);
                break;
            case 6:
                view = new jub(this, context);
                break;
            case 7:
                view = new uqb(context);
                break;
            case 8:
                view = new nub(themeActivity, context);
                break;
            case 9:
                xwbVar = new kub(context, (byte) 0);
                xwbVar.b = new fc2[2];
                xwbVar.setOrientation(0);
                xwbVar.setPadding(pl.M(21.0f), pl.M(10.0f), pl.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    fc2[] fc2VarArr = (fc2[]) xwbVar.b;
                    if (i5 >= fc2VarArr.length) {
                        view = xwbVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        fc2 fc2Var = new fc2(context, (byte) 0);
                        fc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        fc2Var.e = textPaint;
                        fc2Var.setWillNotDraw(false);
                        fc2Var.c = z2;
                        fc2Var.setContentDescription(qf6.M0(z2 ? 2131752180 : 2131752181, null));
                        textPaint.setTextSize(pl.M(13.0f));
                        ec2 ec2Var = new ec2(fc2Var, context);
                        fc2Var.d = ec2Var;
                        ec2Var.setSize(pl.M(20.0f));
                        fc2Var.addView(ec2Var, sye.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = mka.k1;
                        ec2Var.a(!z2 ? z3 : !z3, false);
                        fc2VarArr[i5] = fc2Var;
                        xwbVar.addView(((fc2[]) xwbVar.b)[i5], sye.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((fc2[]) xwbVar.b)[i5].setOnClickListener(new v6(r0, xwbVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new qt7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                lub lubVar = new lub(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = lubVar;
                lubVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new bd9(-1, pl.M(148.0f)));
                view = view2;
                break;
            case 12:
                final mub mubVar = new mub(context, stbVar, b);
                mubVar.setFocusable(false);
                mubVar.setItemAnimator(null);
                mubVar.setLayoutAnimation(null);
                mubVar.setPadding(pl.M(11.0f), 0, pl.M(11.0f), 0);
                mubVar.setClipToPadding(false);
                w86 w86Var = new w86();
                w86Var.i1(0);
                mubVar.setLayoutManager(w86Var);
                final g0 g0Var = new g0(themeActivity, context);
                mubVar.setAdapter(g0Var);
                mubVar.setOnItemClickListener(new ac9() { // from class: org.telegram.ui.e0
                    @Override // ac9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        vtb B0 = b2 == 1 ? wtb.J : wtb.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new mwb(B0, false, 1, false, b2 == 1));
                        } else {
                            utb utbVar = (utb) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = utbVar.a;
                            if (i7 != i8) {
                                wtb.I1(B0, b2 == 1, i8, view3);
                                i14.q(B0, utbVar.a);
                                wtb.K1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new mwb(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = pl.M(52.0f);
                        int i9 = left - M;
                        mub mubVar2 = mubVar;
                        if (i9 < 0) {
                            mubVar2.A0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > mubVar2.getMeasuredWidth()) {
                                mubVar2.A0(i10 - mubVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = mubVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = mubVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                mubVar.setOnItemLongClickListener((cc9) new k2a(this, g0Var, (byte) 11));
                mubVar.setLayoutParams(new bd9(-1, pl.M(62.0f)));
                view = mubVar;
                break;
            case 13:
                view = new hub(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new qqb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new hmb(context, i2);
                break;
            case 16:
                so5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View v88Var = new v88(context, so5Var, 0);
                v88Var.setImportantForAccessibility(4);
                view = v88Var;
                break;
            case 17:
                View af3Var = new af3(context, themeActivity, themeActivity.f);
                af3Var.setFocusable(false);
                af3Var.setLayoutParams(new bd9(-1, -2));
                view = af3Var;
                break;
            case 19:
                view = new r79(context, false);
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
                w86 w86Var2 = new w86(0, false);
                bsVar.g3 = w86Var2;
                bsVar.setLayoutManager(w86Var2);
                bsVar.setAdapter(new wr(bsVar, b));
                bsVar.i(new xr(bsVar, b));
                bsVar.setOnItemClickListener(new vr(bsVar, themeActivity, context, b));
                bsVar.G1();
                view = bsVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new k88(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new wb9(view);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        if (pd9Var.f == 4) {
            ((xwb) pd9Var.a).setTypeChecked(pd9Var.b() == wtb.o);
        }
    }
}
