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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                if (xtb.o == 0 || xtb.J == null) {
                    osbVar.c(pf6.M0(2131753769, null), pf6.M0(2131753768, null), false, false);
                    return;
                } else {
                    osbVar.c(pf6.M0(2131753769, null), xtb.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = xtb.r;
                int i16 = i15 / 60;
                osbVar.c(pf6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = xtb.s;
                int i18 = i17 / 60;
                osbVar.c(pf6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                osbVar.c(pf6.M0(2131753766, "AutoNightUpdateLocation"), xtb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = zg7.e1().getInt("sortContactsBy", 0);
                osbVar.c(pf6.M0(2131745006, "SortBy"), i19 == 0 ? pf6.M0(2131751557, "Default") : i19 == 1 ? pf6.M0(2131745002, "FirstName") : pf6.M0(2131745001, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                osbVar.b(pf6.M0(2131749010, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = mka.n1;
                osbVar.c(pf6.M0(2131751324, "DistanceUnits"), i20 == 0 ? pf6.M0(2131751323, "DistanceUnitsAutomatic") : i20 == 1 ? pf6.M0(2131751322, "DistanceUnitsKilometers") : pf6.M0(2131751321, "DistanceUnitsMiles"), themeActivity.Q0, themeActivity.F0 >= 0);
                themeActivity.Q0 = false;
                return;
            } else if (i == themeActivity.M) {
                osbVar.c(pf6.M0(2131745514, null), m1a.a().a, themeActivity.R0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    osbVar.c(pf6.M0(2131748182, null), pf6.M0(mka.q0 ? 2131748180 : 2131748181, null), themeActivity.P0, false);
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
                grbVar.setText(pf6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (xtb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                grbVar.setText(ThemeActivity.x0());
                return;
            }
            if (i == themeActivity.w0) {
                grbVar.setText(pf6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                grbVar.setText(pf6.M0(2131748608, "LiteModeInfo"));
                return;
            } else {
                grbVar.setFixedSize(12);
                grbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            ywb ywbVar = (ywb) view;
            if (i == themeActivity.S) {
                ywbVar.a(pf6.M0(2131753778, "AutoNightDisabled"), xtb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                ywbVar.a(pf6.M0(2131753772, "AutoNightScheduled"), xtb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                ywbVar.a(pf6.M0(2131753781, "AutoNightAdaptive"), xtb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    ywbVar.a(pf6.M0(2131753771, "AutoNightSystemDefault"), xtb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            gj5 gj5Var = (gj5) view;
            if (i == themeActivity.X) {
                gj5Var.setText(pf6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                gj5Var.setText(pf6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                gj5Var.setText(pf6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                gj5Var.setText(pf6.M0(2131745698, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    gj5Var.setText(pf6.M0(2131752812, "BuildMyOwnTheme"));
                    return;
                } else {
                    gj5Var.setText(pf6.M0(2131751968, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                gj5Var.setText(pf6.M0(2131743830, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                gj5Var.setText(pf6.M0(2131752182, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                gj5Var.setText(pf6.M0(2131752813, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.u0) {
                gj5Var.setText(pf6.M0(2131752179, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.x0) {
                gj5Var.setText(pf6.M0(2131745366, "SelectTheme"));
                return;
            }
            if (i == themeActivity.J0) {
                gj5Var.setText(pf6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.H0) {
                gj5Var.setText(pf6.M0(2131747479, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.G0) {
                    gj5Var.setText(pf6.M0(2131748403, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((a01) view).setProgress(xtb.q);
            return;
        }
        if (i14 == 7) {
            uqb uqbVar = (uqb) view;
            if (i == themeActivity.Y) {
                uqbVar.f(pf6.M0(2131753776, "AutoNightLocation"), xtb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                uqbVar.f(pf6.M0(2131751114, "EnableAnimations"), zg7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                uqbVar.f(pf6.M0(2131745347, "SendByEnter"), zg7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                uqbVar.g(pf6.M0(2131746139, "RaiseToSpeak"), pf6.M0(2131746138, "RaiseToSpeakInfo"), mka.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                uqbVar.g(pf6.M0(2131746141, "RaiseToListen"), pf6.M0(2131746140, "RaiseToListenInfo"), mka.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                uqbVar.g(pf6.M0(2131747967, "NextMediaTap"), pf6.M0(2131747966, "NextMediaTapInfo"), mka.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                uqbVar.g(pf6.M0(2131747145, null), pf6.M0(2131747144, "PauseMusicOnRecordInfo"), mka.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                uqbVar.f(pf6.M0(2131747146, null), mka.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                uqbVar.g(pf6.M0(2131751395, "DirectShare"), pf6.M0(2131751394, "DirectShareInfo"), mka.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                uqbVar.g(pf6.M0(2131745045, null), pf6.M0(2131745044, null), themeActivity.getMessagesController().f5(), true, true);
                return;
            } else {
                if (i == themeActivity.t0) {
                    uqbVar.f(pf6.M0(2131753660, "BlurInChat"), mka.f(), true);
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
                            qt7Var.b(pf6.M0(2131748955, null), pf6.M0(2131748954, null), R.drawable.msg2_language, themeActivity.getMessagesController().R2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = xtb.o != 0;
                        String A0 = z ? xtb.A0() : pf6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = xtb.o;
                            A0 = jg4.y(i21 == 1 ? pf6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? pf6.M0(2131753771, "AutoNightSystemDefault") : pf6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                        }
                        qt7Var.b(pf6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                        ((v86) mc9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - ol.M(42.0f));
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
            int i22 = xtb.q6;
            qqbVar.g(i22, i22);
            String M0 = pf6.M0(2131752523, null);
            i11 = themeActivity.changeUserColor;
            qqbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.z0) {
            qqbVar.setSubtitle(null);
            int i23 = xtb.q6;
            qqbVar.g(i23, i23);
            qqbVar.o(R.drawable.msg_theme, pf6.M0(2131751238, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            qqbVar.setSubtitle(null);
            int i24 = xtb.q6;
            qqbVar.g(i24, i24);
            qqbVar.o(R.drawable.msg_colors, pf6.M0(2131751669, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            qqbVar.g(xtb.J5, xtb.G6);
            qqbVar.o(R.drawable.msg2_animations, pf6.M0(2131748609, null), true);
            qqbVar.setSubtitle(pf6.M0(2131748608, null));
            qqbVar.w = (byte) 60;
            qqbVar.s = 64;
            qqbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            qqbVar.g(xtb.J5, xtb.G6);
            qqbVar.o(R.drawable.msg2_sticker, pf6.M0(2131744500, null), true);
            qqbVar.setSubtitle(pf6.M0(2131744499, null));
            qqbVar.s = 64;
            qqbVar.w = (byte) 60;
            qqbVar.x = 20;
            return;
        }
        if (i == themeActivity.B0) {
            qqbVar.g(xtb.J5, xtb.G6);
            qqbVar.o(R.drawable.msg2_speech, pf6.M0(2131744945, null), false);
            qqbVar.setSubtitle(pf6.M0(2131744971, null));
            qqbVar.s = 64;
            qqbVar.w = (byte) 60;
            qqbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, ywb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, lub] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ?? ywbVar;
        View view;
        int i2;
        ro5 ro5Var;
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
                view = new fia(context, (dn9) null);
                break;
            case 4:
                ywbVar = new ywb(context);
                ywbVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                ywbVar.a = textView;
                vub.X(textView, xtb.G6, null);
                op8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((pf6.a0 ? 5 : 3) | 16);
                boolean z = pf6.a0;
                ywbVar.addView(textView, tye.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                ywbVar.b = imageView;
                vub.s(imageView, xtb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                ywbVar.addView(imageView, tye.d(19, 14.0f, (pf6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = ywbVar;
                break;
            case 5:
                view = new gj5(context);
                break;
            case 6:
                view = new kub(this, context);
                break;
            case 7:
                view = new uqb(context);
                break;
            case 8:
                view = new oub(themeActivity, context);
                break;
            case 9:
                ywbVar = new lub(context, (byte) 0);
                ywbVar.b = new ec2[2];
                ywbVar.setOrientation(0);
                ywbVar.setPadding(ol.M(21.0f), ol.M(10.0f), ol.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    ec2[] ec2VarArr = (ec2[]) ywbVar.b;
                    if (i5 >= ec2VarArr.length) {
                        view = ywbVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        ec2 ec2Var = new ec2(context, (byte) 0);
                        ec2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ec2Var.e = textPaint;
                        ec2Var.setWillNotDraw(false);
                        ec2Var.c = z2;
                        ec2Var.setContentDescription(pf6.M0(z2 ? 2131752180 : 2131752181, null));
                        textPaint.setTextSize(ol.M(13.0f));
                        dc2 dc2Var = new dc2(ec2Var, context);
                        ec2Var.d = dc2Var;
                        dc2Var.setSize(ol.M(20.0f));
                        ec2Var.addView(dc2Var, tye.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = mka.k1;
                        dc2Var.a(!z2 ? z3 : !z3, false);
                        ec2VarArr[i5] = ec2Var;
                        ywbVar.addView(((ec2[]) ywbVar.b)[i5], tye.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((ec2[]) ywbVar.b)[i5].setOnClickListener(new v6(r0, ywbVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new qt7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                mub mubVar = new mub(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = mubVar;
                mubVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new bd9(-1, ol.M(148.0f)));
                view = view2;
                break;
            case 12:
                final nub nubVar = new nub(context, stbVar, b);
                nubVar.setFocusable(false);
                nubVar.setItemAnimator(null);
                nubVar.setLayoutAnimation(null);
                nubVar.setPadding(ol.M(11.0f), 0, ol.M(11.0f), 0);
                nubVar.setClipToPadding(false);
                v86 v86Var = new v86();
                v86Var.i1(0);
                nubVar.setLayoutManager(v86Var);
                final g0 g0Var = new g0(themeActivity, context);
                nubVar.setAdapter(g0Var);
                nubVar.setOnItemClickListener(new ac9() { // from class: org.telegram.ui.e0
                    @Override // ac9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        wtb B0 = b2 == 1 ? xtb.J : xtb.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new nwb(B0, false, 1, false, b2 == 1));
                        } else {
                            vtb vtbVar = (vtb) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = vtbVar.a;
                            if (i7 != i8) {
                                xtb.I1(B0, b2 == 1, i8, view3);
                                h14.q(B0, vtbVar.a);
                                xtb.K1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new nwb(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = ol.M(52.0f);
                        int i9 = left - M;
                        nub nubVar2 = nubVar;
                        if (i9 < 0) {
                            nubVar2.A0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > nubVar2.getMeasuredWidth()) {
                                nubVar2.A0(i10 - nubVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = nubVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = nubVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                nubVar.setOnItemLongClickListener((cc9) new k2a(this, g0Var, (byte) 11));
                nubVar.setLayoutParams(new bd9(-1, ol.M(62.0f)));
                view = nubVar;
                break;
            case 13:
                view = new iub(themeActivity, context);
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
                ro5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View v88Var = new v88(context, ro5Var, 0);
                v88Var.setImportantForAccessibility(4);
                view = v88Var;
                break;
            case 17:
                View ze3Var = new ze3(context, themeActivity, themeActivity.f);
                ze3Var.setFocusable(false);
                ze3Var.setLayoutParams(new bd9(-1, -2));
                view = ze3Var;
                break;
            case 19:
                view = new r79(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                as asVar = new as(context, null);
                asVar.f3 = new ArrayList();
                asVar.h3 = i3;
                asVar.setPadding(0, ol.M(12.0f), 0, ol.M(12.0f));
                asVar.setFocusable(false);
                asVar.setItemAnimator(null);
                asVar.setLayoutAnimation(null);
                v86 v86Var2 = new v86(0, false);
                asVar.g3 = v86Var2;
                asVar.setLayoutManager(v86Var2);
                asVar.setAdapter(new vr(asVar, b));
                asVar.i(new wr(asVar, b));
                asVar.setOnItemClickListener(new ur(asVar, themeActivity, context, b));
                asVar.G1();
                view = asVar;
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
            ((ywb) pd9Var.a).setTypeChecked(pd9Var.b() == xtb.o);
        }
    }
}
