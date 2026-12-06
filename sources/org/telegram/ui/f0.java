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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f0 extends be9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // ie9
    public final int b() {
        return this.e.K0;
    }

    @Override // ie9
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
        if (i == themeActivity.g0 || i == themeActivity.a0 || i == themeActivity.v0 || i == themeActivity.B0 || i == themeActivity.H0) {
            return 2;
        }
        if (i == themeActivity.s0 || i == themeActivity.W || i == themeActivity.d0 || i == themeActivity.P || i == themeActivity.i0 || i == themeActivity.o0 || i == themeActivity.l0 || i == themeActivity.K || i == themeActivity.J0 || i == themeActivity.z0 || i == themeActivity.C0 || i == themeActivity.D0 || i == themeActivity.E0) {
            return 3;
        }
        if (i == themeActivity.S || i == themeActivity.T || i == themeActivity.U || i == themeActivity.V) {
            return 4;
        }
        if (i == themeActivity.X || i == themeActivity.e0 || i == themeActivity.h0 || i == themeActivity.y || i == themeActivity.j0 || i == themeActivity.x || i == themeActivity.m0 || i == themeActivity.k0 || i == themeActivity.t0 || i == themeActivity.w0 || i == themeActivity.I0 || i == themeActivity.F0 || i == themeActivity.G0) {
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
        if (i == i10 || i == themeActivity.y0) {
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
        if (i == i13 || i == themeActivity.A0) {
            return 14;
        }
        if (i == themeActivity.u0) {
            return 15;
        }
        if (i == themeActivity.x0) {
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

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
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
        int i14 = ef9Var.f;
        View view = ef9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            iub iubVar = (iub) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (svb.o == 0 || svb.J == null) {
                    iubVar.c(fg6.M0(2131753769, null), fg6.M0(2131753768, null), false, false);
                    return;
                } else {
                    iubVar.c(fg6.M0(2131753769, null), svb.B0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = svb.r;
                int i16 = i15 / 60;
                iubVar.c(fg6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = svb.s;
                int i18 = i17 / 60;
                iubVar.c(fg6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                iubVar.c(fg6.M0(2131753766, "AutoNightUpdateLocation"), svb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = qh7.e1().getInt("sortContactsBy", 0);
                iubVar.c(fg6.M0(2131744964, "SortBy"), i19 == 0 ? fg6.M0(2131751558, "Default") : i19 == 1 ? fg6.M0(2131744960, "FirstName") : fg6.M0(2131744959, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                iubVar.b(fg6.M0(2131749011, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = fma.n1;
                iubVar.c(fg6.M0(2131751325, "DistanceUnits"), i20 == 0 ? fg6.M0(2131751324, "DistanceUnitsAutomatic") : i20 == 1 ? fg6.M0(2131751323, "DistanceUnitsKilometers") : fg6.M0(2131751322, "DistanceUnitsMiles"), themeActivity.P0, themeActivity.E0 >= 0);
                themeActivity.P0 = false;
                return;
            } else if (i == themeActivity.M) {
                iubVar.c(fg6.M0(2131745472, null), d3a.a().a, themeActivity.Q0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    iubVar.c(fg6.M0(2131748183, null), fg6.M0(fma.q0 ? 2131748181 : 2131748182, null), themeActivity.O0, false);
                    themeActivity.O0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            atb atbVar = (atb) view;
            atbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                atbVar.setText(fg6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (svb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                atbVar.setText(ThemeActivity.x0());
                return;
            }
            if (i == themeActivity.v0) {
                atbVar.setText(fg6.M0(2131752179, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.H0) {
                atbVar.setText(fg6.M0(2131748609, "LiteModeInfo"));
                return;
            } else {
                atbVar.setFixedSize(12);
                atbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            vyb vybVar = (vyb) view;
            if (i == themeActivity.S) {
                vybVar.a(fg6.M0(2131753778, "AutoNightDisabled"), svb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                vybVar.a(fg6.M0(2131753772, "AutoNightScheduled"), svb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                vybVar.a(fg6.M0(2131753781, "AutoNightAdaptive"), svb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    vybVar.a(fg6.M0(2131753771, "AutoNightSystemDefault"), svb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            vj5 vj5Var = (vj5) view;
            if (i == themeActivity.X) {
                vj5Var.setText(fg6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                vj5Var.setText(fg6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                vj5Var.setText(fg6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                vj5Var.setText(fg6.M0(2131745656, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    vj5Var.setText(fg6.M0(2131752813, "BuildMyOwnTheme"));
                    return;
                } else {
                    vj5Var.setText(fg6.M0(2131751969, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                vj5Var.setText(fg6.M0(2131743786, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                vj5Var.setText(fg6.M0(2131752183, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                vj5Var.setText(fg6.M0(2131752814, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.t0) {
                vj5Var.setText(fg6.M0(2131752180, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.w0) {
                vj5Var.setText(fg6.M0(2131745324, "SelectTheme"));
                return;
            }
            if (i == themeActivity.I0) {
                vj5Var.setText(fg6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.G0) {
                vj5Var.setText(fg6.M0(2131747440, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.F0) {
                    vj5Var.setText(fg6.M0(2131748404, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((g01) view).setProgress(svb.q);
            return;
        }
        if (i14 == 7) {
            osb osbVar = (osb) view;
            if (i == themeActivity.Y) {
                osbVar.f(fg6.M0(2131753776, "AutoNightLocation"), svb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                osbVar.f(fg6.M0(2131751115, "EnableAnimations"), qh7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                osbVar.f(fg6.M0(2131745305, "SendByEnter"), qh7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                osbVar.g(fg6.M0(2131746100, "RaiseToSpeak"), fg6.M0(2131746099, "RaiseToSpeakInfo"), fma.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                osbVar.g(fg6.M0(2131746102, "RaiseToListen"), fg6.M0(2131746101, "RaiseToListenInfo"), fma.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                osbVar.g(fg6.M0(2131747928, "NextMediaTap"), fg6.M0(2131747927, "NextMediaTapInfo"), fma.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                osbVar.g(fg6.M0(2131747106, null), fg6.M0(2131747105, "PauseMusicOnRecordInfo"), fma.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                osbVar.f(fg6.M0(2131747107, null), fma.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                osbVar.g(fg6.M0(2131751396, "DirectShare"), fg6.M0(2131751395, "DirectShareInfo"), fma.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                osbVar.g(fg6.M0(2131745003, null), fg6.M0(2131745002, null), themeActivity.getMessagesController().h5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((ff3) view).a();
                return;
            }
            if (i14 == 19) {
                j99 j99Var = (j99) view;
                if (i == themeActivity.I) {
                    j99Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    j99Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((z98) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    jv7 jv7Var = (jv7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            jv7Var.b(fg6.M0(2131748956, null), fg6.M0(2131748955, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = svb.o != 0;
                        String B0 = z ? svb.B0() : fg6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = svb.o;
                            B0 = xg4.y(i21 == 1 ? fg6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? fg6.M0(2131753771, "AutoNightSystemDefault") : fg6.M0(2131753781, "AutoNightAdaptive"), " ", B0);
                        }
                        jv7Var.b(fg6.M0(2131753769, "AutoNightTheme"), B0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    ce9 ce9Var = (ce9) view;
                    g0 g0Var = (g0) ce9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((l96) ce9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - ul.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        ksb ksbVar = (ksb) view;
        ksbVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            ksbVar.setSubtitle(null);
            int i22 = svb.q6;
            ksbVar.g(i22, i22);
            String M0 = fg6.M0(2131752524, null);
            i11 = themeActivity.changeUserColor;
            ksbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.y0) {
            ksbVar.setSubtitle(null);
            int i23 = svb.q6;
            ksbVar.g(i23, i23);
            ksbVar.o(R.drawable.msg_theme, fg6.M0(2131751239, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            ksbVar.setSubtitle(null);
            int i24 = svb.q6;
            ksbVar.g(i24, i24);
            ksbVar.o(R.drawable.msg_colors, fg6.M0(2131751670, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            ksbVar.g(svb.J5, svb.G6);
            ksbVar.o(R.drawable.msg2_animations, fg6.M0(2131748610, null), true);
            ksbVar.setSubtitle(fg6.M0(2131748609, null));
            ksbVar.w = (byte) 60;
            ksbVar.s = 64;
            ksbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            ksbVar.g(svb.J5, svb.G6);
            ksbVar.o(R.drawable.msg2_sticker, fg6.M0(2131744456, null), true);
            ksbVar.setSubtitle(fg6.M0(2131744455, null));
            ksbVar.s = 64;
            ksbVar.w = (byte) 60;
            ksbVar.x = 20;
            return;
        }
        if (i == themeActivity.A0) {
            ksbVar.g(svb.J5, svb.G6);
            ksbVar.o(R.drawable.msg2_speech, fg6.M0(2131744903, null), false);
            ksbVar.setSubtitle(fg6.M0(2131744929, null));
            ksbVar.s = 64;
            ksbVar.w = (byte) 60;
            ksbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, vyb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, gwb, java.lang.Object] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ?? vybVar;
        View view;
        int i2;
        fp5 fp5Var;
        int i3;
        int i4;
        nvb nvbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new iub(context);
                break;
            case 2:
                view = new atb(context);
                break;
            case 3:
                view = new xja(context, (to9) null);
                break;
            case 4:
                vybVar = new vyb(context);
                vybVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                vybVar.a = textView;
                qwb.X(textView, svb.G6, null);
                er8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                boolean z = fg6.a0;
                vybVar.addView(textView, n0f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                vybVar.b = imageView;
                qwb.s(imageView, svb.Bi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                vybVar.addView(imageView, n0f.d(19, 14.0f, (fg6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = vybVar;
                break;
            case 5:
                view = new vj5(context);
                break;
            case 6:
                view = new fwb(this, context);
                break;
            case 7:
                view = new osb(context);
                break;
            case 8:
                view = new jwb(themeActivity, context);
                break;
            case 9:
                vybVar = new gwb(context, (byte) 0);
                vybVar.b = new jc2[2];
                vybVar.setOrientation(0);
                vybVar.setPadding(ul.M(21.0f), ul.M(10.0f), ul.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    jc2[] jc2VarArr = (jc2[]) vybVar.b;
                    if (i5 >= jc2VarArr.length) {
                        view = vybVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        jc2 jc2Var = new jc2(context, (byte) 0);
                        jc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        jc2Var.e = textPaint;
                        jc2Var.setWillNotDraw(false);
                        jc2Var.c = z2;
                        jc2Var.setContentDescription(fg6.M0(z2 ? 2131752181 : 2131752182, null));
                        textPaint.setTextSize(ul.M(13.0f));
                        ic2 ic2Var = new ic2(jc2Var, context);
                        jc2Var.d = ic2Var;
                        ic2Var.setSize(ul.M(20.0f));
                        jc2Var.addView(ic2Var, n0f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = fma.k1;
                        ic2Var.a(!z2 ? z3 : !z3, false);
                        jc2VarArr[i5] = jc2Var;
                        vybVar.addView(((jc2[]) vybVar.b)[i5], n0f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((jc2[]) vybVar.b)[i5].setOnClickListener(new x6(r0, vybVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new jv7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                hwb hwbVar = new hwb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = hwbVar;
                hwbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new qe9(-1, ul.M(148.0f)));
                view = view2;
                break;
            case 12:
                final iwb iwbVar = new iwb(context, nvbVar, b);
                iwbVar.setFocusable(false);
                iwbVar.setItemAnimator(null);
                iwbVar.setLayoutAnimation(null);
                iwbVar.setPadding(ul.M(11.0f), 0, ul.M(11.0f), 0);
                iwbVar.setClipToPadding(false);
                l96 l96Var = new l96();
                l96Var.i1(0);
                iwbVar.setLayoutManager(l96Var);
                final g0 g0Var = new g0(themeActivity, context);
                iwbVar.setAdapter(g0Var);
                iwbVar.setOnItemClickListener(new qd9() { // from class: org.telegram.ui.e0
                    @Override // qd9
                    public final void d(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        rvb C0 = b2 == 1 ? svb.J : svb.C0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new jyb(C0, false, 1, false, b2 == 1));
                        } else {
                            qvb qvbVar = (qvb) g0Var2.e.get(i6);
                            int i7 = C0.Z;
                            int i8 = qvbVar.a;
                            if (i7 != i8) {
                                svb.K1(C0, b2 == 1, i8, view3);
                                m14.q(C0, qvbVar.a);
                                svb.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new jyb(C0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = ul.M(52.0f);
                        int i9 = left - M;
                        iwb iwbVar2 = iwbVar;
                        if (i9 < 0) {
                            iwbVar2.A0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > iwbVar2.getMeasuredWidth()) {
                                iwbVar2.A0(i10 - iwbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = iwbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = iwbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                iwbVar.setOnItemLongClickListener((sd9) new b7a(this, g0Var, (byte) 11));
                iwbVar.setLayoutParams(new qe9(-1, ul.M(62.0f)));
                view = iwbVar;
                break;
            case 13:
                view = new dwb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new ksb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new cob(context, i2);
                break;
            case 16:
                fp5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View ka8Var = new ka8(context, fp5Var, 0);
                ka8Var.setImportantForAccessibility(4);
                view = ka8Var;
                break;
            case 17:
                View ff3Var = new ff3(context, themeActivity, themeActivity.f);
                ff3Var.setFocusable(false);
                ff3Var.setLayoutParams(new qe9(-1, -2));
                view = ff3Var;
                break;
            case 19:
                view = new j99(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                gs gsVar = new gs(context, null);
                gsVar.g3 = new ArrayList();
                gsVar.i3 = i3;
                gsVar.setPadding(0, ul.M(12.0f), 0, ul.M(12.0f));
                gsVar.setFocusable(false);
                gsVar.setItemAnimator(null);
                gsVar.setLayoutAnimation(null);
                l96 l96Var2 = new l96(0, false);
                gsVar.h3 = l96Var2;
                gsVar.setLayoutManager(l96Var2);
                gsVar.setAdapter(new bs(gsVar, b));
                gsVar.i(new cs(gsVar, b));
                gsVar.setOnItemClickListener(new as(gsVar, themeActivity, context, b));
                gsVar.G1();
                view = gsVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new z98(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new md9(view);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        if (ef9Var.f == 4) {
            ((vyb) ef9Var.a).setTypeChecked(ef9Var.b() == svb.o);
        }
    }
}
