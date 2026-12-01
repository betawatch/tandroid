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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f0 extends sb9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // bc9
    public final int b() {
        return this.e.L0;
    }

    @Override // bc9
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

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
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
        int i14 = yc9Var.f;
        View view = yc9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            trb trbVar = (trb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (ctb.o == 0 || ctb.J == null) {
                    trbVar.c(ve6.M0(2131753769, null), ve6.M0(2131753768, null), false, false);
                    return;
                } else {
                    trbVar.c(ve6.M0(2131753769, null), ctb.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = ctb.r;
                int i16 = i15 / 60;
                trbVar.c(ve6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = ctb.s;
                int i18 = i17 / 60;
                trbVar.c(ve6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                trbVar.c(ve6.M0(2131753766, "AutoNightUpdateLocation"), ctb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = fg7.e1().getInt("sortContactsBy", 0);
                trbVar.c(ve6.M0(2131745011, "SortBy"), i19 == 0 ? ve6.M0(2131751557, "Default") : i19 == 1 ? ve6.M0(2131745007, "FirstName") : ve6.M0(2131745006, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                trbVar.b(ve6.M0(2131749010, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = vja.o1;
                trbVar.c(ve6.M0(2131751324, "DistanceUnits"), i20 == 0 ? ve6.M0(2131751323, "DistanceUnitsAutomatic") : i20 == 1 ? ve6.M0(2131751322, "DistanceUnitsKilometers") : ve6.M0(2131751321, "DistanceUnitsMiles"), themeActivity.Q0, themeActivity.F0 >= 0);
                themeActivity.Q0 = false;
                return;
            } else if (i == themeActivity.M) {
                trbVar.c(ve6.M0(2131745519, null), u0a.a().a, themeActivity.R0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    trbVar.c(ve6.M0(2131748185, null), ve6.M0(vja.r0 ? 2131748183 : 2131748184, null), themeActivity.P0, false);
                    themeActivity.P0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            lqb lqbVar = (lqb) view;
            lqbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                lqbVar.setText(ve6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (ctb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                lqbVar.setText(ThemeActivity.w0());
                return;
            }
            if (i == themeActivity.w0) {
                lqbVar.setText(ve6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                lqbVar.setText(ve6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                lqbVar.setFixedSize(12);
                lqbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            dwb dwbVar = (dwb) view;
            if (i == themeActivity.S) {
                dwbVar.a(ve6.M0(2131753778, "AutoNightDisabled"), ctb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                dwbVar.a(ve6.M0(2131753772, "AutoNightScheduled"), ctb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                dwbVar.a(ve6.M0(2131753781, "AutoNightAdaptive"), ctb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    dwbVar.a(ve6.M0(2131753771, "AutoNightSystemDefault"), ctb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            mi5 mi5Var = (mi5) view;
            if (i == themeActivity.X) {
                mi5Var.setText(ve6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                mi5Var.setText(ve6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                mi5Var.setText(ve6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                mi5Var.setText(ve6.M0(2131745703, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    mi5Var.setText(ve6.M0(2131752812, "BuildMyOwnTheme"));
                    return;
                } else {
                    mi5Var.setText(ve6.M0(2131751968, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                mi5Var.setText(ve6.M0(2131743836, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                mi5Var.setText(ve6.M0(2131752182, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                mi5Var.setText(ve6.M0(2131752813, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.u0) {
                mi5Var.setText(ve6.M0(2131752179, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.x0) {
                mi5Var.setText(ve6.M0(2131745371, "SelectTheme"));
                return;
            }
            if (i == themeActivity.J0) {
                mi5Var.setText(ve6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.H0) {
                mi5Var.setText(ve6.M0(2131747484, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.G0) {
                    mi5Var.setText(ve6.M0(2131748406, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((oz0) view).setProgress(ctb.q);
            return;
        }
        if (i14 == 7) {
            zpb zpbVar = (zpb) view;
            if (i == themeActivity.Y) {
                zpbVar.f(ve6.M0(2131753776, "AutoNightLocation"), ctb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                zpbVar.f(ve6.M0(2131751114, "EnableAnimations"), fg7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                zpbVar.f(ve6.M0(2131745352, "SendByEnter"), fg7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                zpbVar.g(ve6.M0(2131746144, "RaiseToSpeak"), ve6.M0(2131746143, "RaiseToSpeakInfo"), vja.o0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                zpbVar.g(ve6.M0(2131746146, "RaiseToListen"), ve6.M0(2131746145, "RaiseToListenInfo"), vja.p0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                zpbVar.g(ve6.M0(2131747972, "NextMediaTap"), ve6.M0(2131747971, "NextMediaTapInfo"), vja.q0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                zpbVar.g(ve6.M0(2131747150, null), ve6.M0(2131747149, "PauseMusicOnRecordInfo"), vja.B0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                zpbVar.f(ve6.M0(2131747151, null), vja.C0, true);
                return;
            }
            if (i == themeActivity.E) {
                zpbVar.g(ve6.M0(2131751395, "DirectShare"), ve6.M0(2131751394, "DirectShareInfo"), vja.u0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                zpbVar.g(ve6.M0(2131745050, null), ve6.M0(2131745049, null), themeActivity.getMessagesController().g5(), true, true);
                return;
            } else {
                if (i == themeActivity.t0) {
                    zpbVar.f(ve6.M0(2131753660, "BlurInChat"), vja.f(), true);
                    return;
                }
                return;
            }
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((ge3) view).a();
                return;
            }
            if (i14 == 19) {
                x69 x69Var = (x69) view;
                if (i == themeActivity.I) {
                    x69Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    x69Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((t78) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    zs7 zs7Var = (zs7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            zs7Var.b(ve6.M0(2131748955, null), ve6.M0(2131748954, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = ctb.o != 0;
                        String A0 = z ? ctb.A0() : ve6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = ctb.o;
                            A0 = sw6.o(i21 == 1 ? ve6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? ve6.M0(2131753771, "AutoNightSystemDefault") : ve6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                        }
                        zs7Var.b(ve6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    tb9 tb9Var = (tb9) view;
                    g0 g0Var = (g0) tb9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((b86) tb9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - gl.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        vpb vpbVar = (vpb) view;
        vpbVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            vpbVar.setSubtitle(null);
            int i22 = ctb.q6;
            vpbVar.g(i22, i22);
            String M0 = ve6.M0(2131752523, null);
            i11 = themeActivity.changeUserColor;
            vpbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.z0) {
            vpbVar.setSubtitle(null);
            int i23 = ctb.q6;
            vpbVar.g(i23, i23);
            vpbVar.o(R.drawable.msg_theme, ve6.M0(2131751238, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            vpbVar.setSubtitle(null);
            int i24 = ctb.q6;
            vpbVar.g(i24, i24);
            vpbVar.o(R.drawable.msg_colors, ve6.M0(2131751669, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            vpbVar.g(ctb.J5, ctb.G6);
            vpbVar.o(R.drawable.msg2_animations, ve6.M0(2131748612, null), true);
            vpbVar.setSubtitle(ve6.M0(2131748611, null));
            vpbVar.w = (byte) 60;
            vpbVar.s = 64;
            vpbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            vpbVar.g(ctb.J5, ctb.G6);
            vpbVar.o(R.drawable.msg2_sticker, ve6.M0(2131744506, null), true);
            vpbVar.setSubtitle(ve6.M0(2131744505, null));
            vpbVar.s = 64;
            vpbVar.w = (byte) 60;
            vpbVar.x = 20;
            return;
        }
        if (i == themeActivity.B0) {
            vpbVar.g(ctb.J5, ctb.G6);
            vpbVar.o(R.drawable.msg2_speech, ve6.M0(2131744950, null), false);
            vpbVar.setSubtitle(ve6.M0(2131744976, null));
            vpbVar.s = 64;
            vpbVar.w = (byte) 60;
            vpbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, dwb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, qtb] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ?? dwbVar;
        View view;
        int i2;
        xn5 xn5Var;
        int i3;
        int i4;
        ysb ysbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new trb(context);
                break;
            case 2:
                view = new lqb(context);
                break;
            case 3:
                view = new oha(context, (mm9) null);
                break;
            case 4:
                dwbVar = new dwb(context);
                dwbVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                dwbVar.a = textView;
                aub.X(textView, ctb.G6, null);
                yo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((ve6.a0 ? 5 : 3) | 16);
                boolean z = ve6.a0;
                dwbVar.addView(textView, uxe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                dwbVar.b = imageView;
                aub.s(imageView, ctb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                dwbVar.addView(imageView, uxe.d(19, 14.0f, (ve6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = dwbVar;
                break;
            case 5:
                view = new mi5(context);
                break;
            case 6:
                view = new ptb(this, context);
                break;
            case 7:
                view = new zpb(context);
                break;
            case 8:
                view = new ttb(themeActivity, context);
                break;
            case 9:
                dwbVar = new qtb(context, (byte) 0);
                dwbVar.b = new rb2[2];
                dwbVar.setOrientation(0);
                dwbVar.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    rb2[] rb2VarArr = (rb2[]) dwbVar.b;
                    if (i5 >= rb2VarArr.length) {
                        view = dwbVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        rb2 rb2Var = new rb2(context, (byte) 0);
                        rb2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rb2Var.e = textPaint;
                        rb2Var.setWillNotDraw(false);
                        rb2Var.c = z2;
                        rb2Var.setContentDescription(ve6.M0(z2 ? 2131752180 : 2131752181, null));
                        textPaint.setTextSize(gl.M(13.0f));
                        qb2 qb2Var = new qb2(rb2Var, context);
                        rb2Var.d = qb2Var;
                        qb2Var.setSize(gl.M(20.0f));
                        rb2Var.addView(qb2Var, uxe.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = vja.l1;
                        qb2Var.a(!z2 ? z3 : !z3, false);
                        rb2VarArr[i5] = rb2Var;
                        dwbVar.addView(((rb2[]) dwbVar.b)[i5], uxe.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((rb2[]) dwbVar.b)[i5].setOnClickListener(new v6(r0, dwbVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new zs7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                rtb rtbVar = new rtb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = rtbVar;
                rtbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new kc9(-1, gl.M(148.0f)));
                view = view2;
                break;
            case 12:
                final stb stbVar = new stb(context, ysbVar, b);
                stbVar.setFocusable(false);
                stbVar.setItemAnimator(null);
                stbVar.setLayoutAnimation(null);
                stbVar.setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
                stbVar.setClipToPadding(false);
                b86 b86Var = new b86();
                b86Var.i1(0);
                stbVar.setLayoutManager(b86Var);
                final g0 g0Var = new g0(themeActivity, context);
                stbVar.setAdapter(g0Var);
                stbVar.setOnItemClickListener(new hb9() { // from class: org.telegram.ui.e0
                    @Override // hb9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        btb B0 = b2 == 1 ? ctb.J : ctb.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new svb(B0, false, 1, false, b2 == 1));
                        } else {
                            atb atbVar = (atb) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = atbVar.a;
                            if (i7 != i8) {
                                ctb.I1(B0, b2 == 1, i8, view3);
                                n04.q(B0, atbVar.a);
                                ctb.K1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new svb(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = gl.M(52.0f);
                        int i9 = left - M;
                        stb stbVar2 = stbVar;
                        if (i9 < 0) {
                            stbVar2.A0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > stbVar2.getMeasuredWidth()) {
                                stbVar2.A0(i10 - stbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = stbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = stbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                stbVar.setOnItemLongClickListener((jb9) new t1a(this, g0Var, (byte) 11));
                stbVar.setLayoutParams(new kc9(-1, gl.M(62.0f)));
                view = stbVar;
                break;
            case 13:
                view = new ntb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new vpb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new nlb(context, i2);
                break;
            case 16:
                xn5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View e88Var = new e88(context, xn5Var, 0);
                e88Var.setImportantForAccessibility(4);
                view = e88Var;
                break;
            case 17:
                View ge3Var = new ge3(context, themeActivity, themeActivity.f);
                ge3Var.setFocusable(false);
                ge3Var.setLayoutParams(new kc9(-1, -2));
                view = ge3Var;
                break;
            case 19:
                view = new x69(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                nr nrVar = new nr(context, null);
                nrVar.f3 = new ArrayList();
                nrVar.h3 = i3;
                nrVar.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                nrVar.setFocusable(false);
                nrVar.setItemAnimator(null);
                nrVar.setLayoutAnimation(null);
                b86 b86Var2 = new b86(0, false);
                nrVar.g3 = b86Var2;
                nrVar.setLayoutManager(b86Var2);
                nrVar.setAdapter(new ir(nrVar, b));
                nrVar.i(new jr(nrVar, b));
                nrVar.setOnItemClickListener(new hr(nrVar, themeActivity, context, b));
                nrVar.F1();
                view = nrVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new t78(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new db9(view);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        if (yc9Var.f == 4) {
            ((dwb) yc9Var.a).setTypeChecked(yc9Var.b() == ctb.o);
        }
    }
}
