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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f0 extends an9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // gn9
    public final int b() {
        return this.e.R0;
    }

    @Override // gn9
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
        if (i == themeActivity.e0 || i == themeActivity.O || i == themeActivity.f0 || i == themeActivity.c0 || i == themeActivity.T || i == themeActivity.U || i == themeActivity.Q || i == themeActivity.P) {
            return 1;
        }
        if (i == themeActivity.j0 || i == themeActivity.d0 || i == themeActivity.C0 || i == themeActivity.I0 || i == themeActivity.O0) {
            return 2;
        }
        if (i == themeActivity.z0 || i == themeActivity.Z || i == themeActivity.g0 || i == themeActivity.S || i == themeActivity.l0 || i == themeActivity.v0 || i == themeActivity.s0 || i == themeActivity.N || i == themeActivity.Q0 || i == themeActivity.G0 || i == themeActivity.J0 || i == themeActivity.K0 || i == themeActivity.L0) {
            return 3;
        }
        if (i == themeActivity.V || i == themeActivity.W || i == themeActivity.X || i == themeActivity.Y) {
            return 4;
        }
        if (i == themeActivity.a0 || i == themeActivity.h0 || i == themeActivity.k0 || i == themeActivity.y || i == themeActivity.q0 || i == themeActivity.x || i == themeActivity.t0 || i == themeActivity.r0 || i == themeActivity.A0 || i == themeActivity.D0 || i == themeActivity.P0 || i == themeActivity.M0 || i == themeActivity.N0 || i == themeActivity.m0) {
            return 5;
        }
        if (i == themeActivity.i0) {
            return 6;
        }
        if (i == themeActivity.b0 || i == themeActivity.K || i == themeActivity.I) {
            return 7;
        }
        i2 = themeActivity.raiseToListenRow;
        if (i == i2) {
            return 7;
        }
        i3 = themeActivity.pauseOnRecordRow;
        if (i == i3 || i == themeActivity.H) {
            return 7;
        }
        i4 = themeActivity.pauseOnMediaRow;
        if (i == i4 || i == themeActivity.J) {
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
        if (i == themeActivity.u0) {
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
        if (i == themeActivity.w0) {
            return 11;
        }
        if (i == themeActivity.y0) {
            return 12;
        }
        i9 = themeActivity.bubbleRadiusRow;
        if (i == i9) {
            return 13;
        }
        i10 = themeActivity.backgroundRow;
        if (i == i10 || i == themeActivity.F0) {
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
        if (i == i13 || i == themeActivity.H0) {
            return 14;
        }
        if (i == themeActivity.B0) {
            return 15;
        }
        if (i == themeActivity.E0) {
            return 16;
        }
        if (i == themeActivity.x0) {
            return 17;
        }
        if (i == themeActivity.L || i == themeActivity.M) {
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
        if (i == themeActivity.n0) {
            return 22;
        }
        return i == themeActivity.o0 ? 23 : 1;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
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
        int i14 = co9Var.f;
        View view = co9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            z4c z4cVar = (z4c) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (j6c.o == 0 || j6c.J == null) {
                    z4cVar.c(on6.M0(2131753770, null), on6.M0(2131753769, null), false, false);
                    return;
                } else {
                    z4cVar.c(on6.M0(2131753770, null), j6c.z0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = j6c.r;
                int i16 = i15 / 60;
                z4cVar.c(on6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = j6c.s;
                int i18 = i17 / 60;
                z4cVar.c(on6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                z4cVar.c(on6.M0(2131753767, "AutoNightUpdateLocation"), j6c.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = ep7.e1().getInt("sortContactsBy", 0);
                z4cVar.c(on6.M0(2131744889, "SortBy"), i19 == 0 ? on6.M0(2131751559, "Default") : i19 == 1 ? on6.M0(2131744885, "FirstName") : on6.M0(2131744884, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                z4cVar.b(on6.M0(2131748949, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = hwa.o1;
                z4cVar.c(on6.M0(2131751326, "DistanceUnits"), i20 == 0 ? on6.M0(2131751325, "DistanceUnitsAutomatic") : i20 == 1 ? on6.M0(2131751324, "DistanceUnitsKilometers") : on6.M0(2131751323, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                z4cVar.c(on6.M0(2131745403, null), sca.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    z4cVar.c(on6.M0(2131748114, null), on6.M0(hwa.q0 ? 2131748112 : 2131748113, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            r3c r3cVar = (r3c) view;
            r3cVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                r3cVar.setText(on6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (j6c.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                r3cVar.setText(ThemeActivity.F0());
                return;
            }
            if (i == themeActivity.C0) {
                r3cVar.setText(on6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                r3cVar.setText(on6.M0(2131748547, "LiteModeInfo"));
                return;
            } else {
                r3cVar.setFixedSize(12);
                r3cVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            r9c r9cVar = (r9c) view;
            if (i == themeActivity.V) {
                r9cVar.a(on6.M0(2131753779, "AutoNightDisabled"), j6c.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                r9cVar.a(on6.M0(2131753773, "AutoNightScheduled"), j6c.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                r9cVar.a(on6.M0(2131753782, "AutoNightAdaptive"), j6c.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    r9cVar.a(on6.M0(2131753772, "AutoNightSystemDefault"), j6c.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            qq5 qq5Var = (qq5) view;
            if (i == themeActivity.a0) {
                qq5Var.setText(on6.M0(2131753774, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                qq5Var.setText(on6.M0(2131753781, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                qq5Var.setText(on6.M0(2131753775, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                qq5Var.setText(on6.M0(2131745587, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    qq5Var.setText(on6.M0(2131752814, "BuildMyOwnTheme"));
                    return;
                } else {
                    qq5Var.setText(on6.M0(2131751970, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                qq5Var.setText(on6.M0(2131743711, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                qq5Var.setText(on6.M0(2131752184, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                qq5Var.setText(on6.M0(2131752815, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                qq5Var.setText(on6.M0(2131752181, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                qq5Var.setText(on6.M0(2131745249, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                qq5Var.setText(on6.M0(2131754225, null));
                return;
            }
            if (i == themeActivity.N0) {
                qq5Var.setText(on6.M0(2131747371, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                qq5Var.setText(on6.M0(2131748342, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    qq5Var.setText(on6.M0(2131748153, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((b11) view).setProgress(j6c.q);
            return;
        }
        if (i14 == 7) {
            f3c f3cVar = (f3c) view;
            if (i == themeActivity.b0) {
                f3cVar.f(on6.M0(2131753777, "AutoNightLocation"), j6c.p, true);
                return;
            }
            if (i == themeActivity.R) {
                f3cVar.f(on6.M0(2131751116, "EnableAnimations"), ep7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                f3cVar.f(on6.M0(2131745230, "SendByEnter"), ep7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                f3cVar.g(on6.M0(2131746031, "RaiseToSpeak"), on6.M0(2131746030, "RaiseToSpeakInfo"), hwa.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                f3cVar.g(on6.M0(2131746033, "RaiseToListen"), on6.M0(2131746032, "RaiseToListenInfo"), hwa.o0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                f3cVar.g(on6.M0(2131747859, "NextMediaTap"), on6.M0(2131747858, "NextMediaTapInfo"), hwa.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                f3cVar.g(on6.M0(2131747037, null), on6.M0(2131747036, "PauseMusicOnRecordInfo"), hwa.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                f3cVar.f(on6.M0(2131747038, null), hwa.B0, true);
                return;
            }
            if (i == themeActivity.H) {
                f3cVar.g(on6.M0(2131751397, "DirectShare"), on6.M0(2131751396, "DirectShareInfo"), hwa.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                f3cVar.g(on6.M0(2131744928, null), on6.M0(2131744927, null), themeActivity.getMessagesController().h5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((th3) view).a();
                return;
            }
            if (i14 == 19) {
                hi9 hi9Var = (hi9) view;
                if (i == themeActivity.L) {
                    hi9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    hi9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((ui8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                b7c b7cVar = (b7c) view;
                int i21 = themeActivity.p0;
                b7cVar.d(on6.M0(i21 == 1 ? 2131748147 : i21 == 2 ? 2131748149 : 2131748151, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    g38 g38Var = (g38) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            g38Var.b(on6.M0(2131748894, null), on6.M0(2131748893, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = j6c.o != 0;
                        String z0 = z ? j6c.z0() : on6.M0(2131753769, "AutoNightThemeOff");
                        if (z) {
                            int i22 = j6c.o;
                            z0 = ny6.m(i22 == 1 ? on6.M0(2131753773, "AutoNightScheduled") : i22 == 3 ? on6.M0(2131753772, "AutoNightSystemDefault") : on6.M0(2131753782, "AutoNightAdaptive"), " ", z0);
                        }
                        g38Var.b(on6.M0(2131753770, "AutoNightTheme"), z0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    bn9 bn9Var = (bn9) view;
                    g0 g0Var = (g0) bn9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((ug6) bn9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - cm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        b3c b3cVar = (b3c) view;
        b3cVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            b3cVar.setSubtitle(null);
            int i23 = j6c.k6;
            b3cVar.g(i23, i23);
            String M0 = on6.M0(2131752525, null);
            i11 = themeActivity.changeUserColor;
            b3cVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            b3cVar.setSubtitle(null);
            int i24 = j6c.k6;
            b3cVar.g(i24, i24);
            b3cVar.o(R.drawable.msg_theme, on6.M0(2131751240, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            b3cVar.setSubtitle(null);
            int i25 = j6c.k6;
            b3cVar.g(i25, i25);
            b3cVar.o(R.drawable.msg_colors, on6.M0(2131751671, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            b3cVar.g(j6c.D5, j6c.A6);
            b3cVar.o(R.drawable.msg2_animations, on6.M0(2131748548, null), true);
            b3cVar.setSubtitle(on6.M0(2131748547, null));
            b3cVar.x = (byte) 60;
            b3cVar.s = 64;
            b3cVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            b3cVar.g(j6c.D5, j6c.A6);
            b3cVar.o(R.drawable.msg2_sticker, on6.M0(2131744381, null), true);
            b3cVar.setSubtitle(on6.M0(2131744380, null));
            b3cVar.s = 64;
            b3cVar.x = (byte) 60;
            b3cVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            b3cVar.g(j6c.D5, j6c.A6);
            b3cVar.o(R.drawable.msg2_speech, on6.M0(2131744828, null), false);
            b3cVar.setSubtitle(on6.M0(2131744854, null));
            b3cVar.s = 64;
            b3cVar.x = (byte) 60;
            b3cVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, r9c] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, ej8] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, th3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, bn9, java.lang.Object, ps] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, y6c] */
    /* JADX WARN: Type inference failed for: r1v8, types: [v6c] */
    /* JADX WARN: Type inference failed for: r1v9, types: [tyb] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ?? r9cVar;
        View view;
        int i2;
        aw5 aw5Var;
        int i3;
        int i4;
        f6c f6cVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new z4c(context);
                break;
            case 2:
                view = new r3c(context);
                break;
            case 3:
                view = new aua(context, (le9) null);
                break;
            case 4:
                r9cVar = new r9c(context);
                r9cVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                r9cVar.a = textView;
                m7c.X(textView, j6c.A6, null);
                wz8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((on6.a0 ? 5 : 3) | 16);
                boolean z = on6.a0;
                r9cVar.addView(textView, zdf.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                r9cVar.b = imageView;
                m7c.s(imageView, j6c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                r9cVar.addView(imageView, zdf.d(19, 14.0f, (on6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = r9cVar;
                break;
            case 5:
                view = new qq5(context);
                break;
            case 6:
                view = new x6c(this, context);
                break;
            case 7:
                view = new f3c(context);
                break;
            case 8:
                view = new f7c(themeActivity, context);
                break;
            case 9:
                r9cVar = new y6c(context, (byte) 0);
                r9cVar.b = new ud2[2];
                r9cVar.setOrientation(0);
                r9cVar.setPadding(cm.M(21.0f), cm.M(10.0f), cm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    ud2[] ud2VarArr = (ud2[]) r9cVar.b;
                    if (i5 >= ud2VarArr.length) {
                        view = r9cVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        ud2 ud2Var = new ud2(context, (byte) 0);
                        ud2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ud2Var.e = textPaint;
                        ud2Var.setWillNotDraw(false);
                        ud2Var.c = z2;
                        ud2Var.setContentDescription(on6.M0(z2 ? 2131752182 : 2131752183, null));
                        textPaint.setTextSize(cm.M(13.0f));
                        td2 td2Var = new td2(ud2Var, context);
                        ud2Var.d = td2Var;
                        td2Var.setSize(cm.M(20.0f));
                        ud2Var.addView(td2Var, zdf.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = hwa.l1;
                        td2Var.a(!z2 ? z3 : !z3, false);
                        ud2VarArr[i5] = ud2Var;
                        r9cVar.addView(((ud2[]) r9cVar.b)[i5], zdf.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((ud2[]) r9cVar.b)[i5].setOnClickListener(new x6(r0, r9cVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new g38(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                z6c z6cVar = new z6c(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = z6cVar;
                z6cVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new on9(-1, cm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final a7c a7cVar = new a7c(context, f6cVar, b);
                a7cVar.setFocusable(false);
                a7cVar.setItemAnimator(null);
                a7cVar.setLayoutAnimation(null);
                a7cVar.setPadding(cm.M(11.0f), 0, cm.M(11.0f), 0);
                a7cVar.setClipToPadding(false);
                ug6 ug6Var = new ug6();
                ug6Var.i1(0);
                a7cVar.setLayoutManager(ug6Var);
                final g0 g0Var = new g0(themeActivity, context);
                a7cVar.setAdapter(g0Var);
                a7cVar.setOnItemClickListener(new pm9() { // from class: org.telegram.ui.e0
                    @Override // pm9
                    public final void d(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        i6c A0 = b2 == 1 ? j6c.J : j6c.A0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new f9c(A0, false, 1, false, b2 == 1));
                        } else {
                            h6c h6cVar = (h6c) g0Var2.e.get(i6);
                            int i7 = A0.c0;
                            int i8 = h6cVar.a;
                            if (i7 != i8) {
                                j6c.J1(A0, b2 == 1, i8, view3);
                                a54.q(A0, h6cVar.a);
                                j6c.L1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new f9c(A0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = cm.M(52.0f);
                        int i9 = left - M;
                        a7c a7cVar2 = a7cVar;
                        if (i9 < 0) {
                            a7cVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > a7cVar2.getMeasuredWidth()) {
                                a7cVar2.C0(i10 - a7cVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = a7cVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = a7cVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                a7cVar.setOnItemLongClickListener((rm9) new g8a((Object) this, (Object) g0Var, (byte) 15));
                a7cVar.setLayoutParams(new on9(-1, cm.M(62.0f)));
                view = a7cVar;
                break;
            case 13:
                r9cVar = new v6c(themeActivity, context);
                view = r9cVar;
                break;
            case 14:
            case 18:
            default:
                view = new b3c(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                r9cVar = new tyb(context, i2);
                view = r9cVar;
                break;
            case 16:
                aw5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                r9cVar = new ej8(context, aw5Var, 0);
                r9cVar.setImportantForAccessibility(4);
                view = r9cVar;
                break;
            case 17:
                r9cVar = new th3(context, themeActivity, themeActivity.f);
                r9cVar.setFocusable(false);
                r9cVar.setLayoutParams(new on9(-1, -2));
                view = r9cVar;
                break;
            case 19:
                view = new hi9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                r9cVar = new ps(context, null);
                r9cVar.j3 = new ArrayList();
                r9cVar.l3 = i3;
                r9cVar.setPadding(0, cm.M(12.0f), 0, cm.M(12.0f));
                r9cVar.setFocusable(false);
                r9cVar.setItemAnimator(null);
                r9cVar.setLayoutAnimation(null);
                ug6 ug6Var2 = new ug6(0, false);
                r9cVar.k3 = ug6Var2;
                r9cVar.setLayoutManager(ug6Var2);
                r9cVar.setAdapter(new ks(r9cVar, b));
                r9cVar.i(new ls(r9cVar, b));
                r9cVar.setOnItemClickListener(new js((Object) r9cVar, themeActivity, context, b));
                r9cVar.G1();
                view = r9cVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new ui8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                gj7 gj7Var = new gj7(context);
                gj7Var.setDelegate(new g8a((Object) this, (Object) gj7Var, (byte) 14));
                view = gj7Var;
                break;
            case 23:
                b7c b7cVar = new b7c(context);
                b7cVar.H = -1;
                b7cVar.I = 1.0f;
                view = b7cVar;
                break;
        }
        return new lm9(view);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        if (co9Var.f == 4) {
            ((r9c) co9Var.a).setTypeChecked(co9Var.b() == j6c.o);
        }
    }
}
