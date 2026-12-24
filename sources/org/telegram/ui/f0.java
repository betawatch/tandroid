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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class f0 extends ai9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // gi9
    public final int b() {
        return this.e.O0;
    }

    @Override // gi9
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

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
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
        int i14 = cj9Var.f;
        View view = cj9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            fzb fzbVar = (fzb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (p0c.o == 0 || p0c.J == null) {
                    fzbVar.c(wi6.M0(2131753770, null), wi6.M0(2131753769, null), false, false);
                    return;
                } else {
                    fzbVar.c(wi6.M0(2131753770, null), p0c.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = p0c.r;
                int i16 = i15 / 60;
                fzbVar.c(wi6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = p0c.s;
                int i18 = i17 / 60;
                fzbVar.c(wi6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                fzbVar.c(wi6.M0(2131753767, "AutoNightUpdateLocation"), p0c.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = pk7.e1().getInt("sortContactsBy", 0);
                fzbVar.c(wi6.M0(2131744846, "SortBy"), i19 == 0 ? wi6.M0(2131751556, "Default") : i19 == 1 ? wi6.M0(2131744842, "FirstName") : wi6.M0(2131744841, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                fzbVar.b(wi6.M0(2131748936, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = hqa.p1;
                fzbVar.c(wi6.M0(2131751323, "DistanceUnits"), i20 == 0 ? wi6.M0(2131751322, "DistanceUnitsAutomatic") : i20 == 1 ? wi6.M0(2131751321, "DistanceUnitsKilometers") : wi6.M0(2131751320, "DistanceUnitsMiles"), themeActivity.T0, themeActivity.I0 >= 0);
                themeActivity.T0 = false;
                return;
            } else if (i == themeActivity.M) {
                fzbVar.c(wi6.M0(2131745389, null), x6a.a().a, themeActivity.U0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    fzbVar.c(wi6.M0(2131748101, null), wi6.M0(hqa.p0 ? 2131748099 : 2131748100, null), themeActivity.S0, false);
                    themeActivity.S0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            wxb wxbVar = (wxb) view;
            wxbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                wxbVar.setText(wi6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (p0c.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                wxbVar.setText(ThemeActivity.y0());
                return;
            }
            if (i == themeActivity.z0) {
                wxbVar.setText(wi6.M0(2131752177, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.L0) {
                wxbVar.setText(wi6.M0(2131748534, "LiteModeInfo"));
                return;
            } else {
                wxbVar.setFixedSize(12);
                wxbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            w3c w3cVar = (w3c) view;
            if (i == themeActivity.S) {
                w3cVar.a(wi6.M0(2131753779, "AutoNightDisabled"), p0c.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                w3cVar.a(wi6.M0(2131753773, "AutoNightScheduled"), p0c.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                w3cVar.a(wi6.M0(2131753782, "AutoNightAdaptive"), p0c.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    w3cVar.a(wi6.M0(2131753772, "AutoNightSystemDefault"), p0c.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            jm5 jm5Var = (jm5) view;
            if (i == themeActivity.X) {
                jm5Var.setText(wi6.M0(2131753774, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                jm5Var.setText(wi6.M0(2131753781, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                jm5Var.setText(wi6.M0(2131753775, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                jm5Var.setText(wi6.M0(2131745573, "SETTINGS"));
                return;
            }
            if (i == themeActivity.n0) {
                if (themeActivity.f == 3) {
                    jm5Var.setText(wi6.M0(2131752814, "BuildMyOwnTheme"));
                    return;
                } else {
                    jm5Var.setText(wi6.M0(2131751967, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                jm5Var.setText(wi6.M0(2131743668, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.q0) {
                jm5Var.setText(wi6.M0(2131752181, "ChatList"));
                return;
            }
            if (i == themeActivity.o0) {
                jm5Var.setText(wi6.M0(2131752815, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.x0) {
                jm5Var.setText(wi6.M0(2131752178, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.A0) {
                jm5Var.setText(wi6.M0(2131745235, "SelectTheme"));
                return;
            }
            if (i == themeActivity.M0) {
                jm5Var.setText(wi6.M0(2131754225, null));
                return;
            }
            if (i == themeActivity.K0) {
                jm5Var.setText(wi6.M0(2131747358, "OtherSettings"));
                return;
            } else if (i == themeActivity.J0) {
                jm5Var.setText(wi6.M0(2131748329, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.j0) {
                    jm5Var.setText(wi6.M0(2131748140, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((i01) view).setProgress(p0c.q);
            return;
        }
        if (i14 == 7) {
            kxb kxbVar = (kxb) view;
            if (i == themeActivity.Y) {
                kxbVar.f(wi6.M0(2131753777, "AutoNightLocation"), p0c.p, true);
                return;
            }
            if (i == themeActivity.O) {
                kxbVar.f(wi6.M0(2131751113, "EnableAnimations"), pk7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                kxbVar.f(wi6.M0(2131745216, "SendByEnter"), pk7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                kxbVar.g(wi6.M0(2131746017, "RaiseToSpeak"), wi6.M0(2131746016, "RaiseToSpeakInfo"), hqa.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                kxbVar.g(wi6.M0(2131746019, "RaiseToListen"), wi6.M0(2131746018, "RaiseToListenInfo"), hqa.n0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                kxbVar.g(wi6.M0(2131747846, "NextMediaTap"), wi6.M0(2131747845, "NextMediaTapInfo"), hqa.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                kxbVar.g(wi6.M0(2131747024, null), wi6.M0(2131747023, "PauseMusicOnRecordInfo"), hqa.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                kxbVar.f(wi6.M0(2131747025, null), hqa.A0, true);
                return;
            }
            if (i == themeActivity.E) {
                kxbVar.g(wi6.M0(2131751394, "DirectShare"), wi6.M0(2131751393, "DirectShareInfo"), hqa.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                kxbVar.g(wi6.M0(2131744914, null), wi6.M0(2131744913, null), themeActivity.getMessagesController().j5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((sf3) view).a();
                return;
            }
            if (i14 == 19) {
                id9 id9Var = (id9) view;
                if (i == themeActivity.I) {
                    id9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    id9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((sd8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                g1c g1cVar = (g1c) view;
                int i21 = themeActivity.m0;
                g1cVar.d(wi6.M0(i21 == 1 ? 2131748134 : i21 == 2 ? 2131748136 : 2131748138, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    iy7 iy7Var = (iy7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            iy7Var.b(wi6.M0(2131748881, null), wi6.M0(2131748880, null), R.drawable.msg2_language, themeActivity.getMessagesController().T2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = p0c.o != 0;
                        String A0 = z ? p0c.A0() : wi6.M0(2131753769, "AutoNightThemeOff");
                        if (z) {
                            int i22 = p0c.o;
                            A0 = ho4.x(i22 == 1 ? wi6.M0(2131753773, "AutoNightScheduled") : i22 == 3 ? wi6.M0(2131753772, "AutoNightSystemDefault") : wi6.M0(2131753782, "AutoNightAdaptive"), " ", A0);
                        }
                        iy7Var.b(wi6.M0(2131753770, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.I1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    bi9 bi9Var = (bi9) view;
                    g0 g0Var = (g0) bi9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((cc6) bi9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        gxb gxbVar = (gxb) view;
        gxbVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            gxbVar.setSubtitle(null);
            int i23 = p0c.k6;
            gxbVar.g(i23, i23);
            String M0 = wi6.M0(2131752525, null);
            i11 = themeActivity.changeUserColor;
            gxbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.C0) {
            gxbVar.setSubtitle(null);
            int i24 = p0c.k6;
            gxbVar.g(i24, i24);
            gxbVar.o(R.drawable.msg_theme, wi6.M0(2131751237, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            gxbVar.setSubtitle(null);
            int i25 = p0c.k6;
            gxbVar.g(i25, i25);
            gxbVar.o(R.drawable.msg_colors, wi6.M0(2131751668, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            gxbVar.g(p0c.D5, p0c.A6);
            gxbVar.o(R.drawable.msg2_animations, wi6.M0(2131748535, null), true);
            gxbVar.setSubtitle(wi6.M0(2131748534, null));
            gxbVar.x = (byte) 60;
            gxbVar.s = 64;
            gxbVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            gxbVar.g(p0c.D5, p0c.A6);
            gxbVar.o(R.drawable.msg2_sticker, wi6.M0(2131744338, null), true);
            gxbVar.setSubtitle(wi6.M0(2131744337, null));
            gxbVar.s = 64;
            gxbVar.x = (byte) 60;
            gxbVar.y = 20;
            return;
        }
        if (i == themeActivity.E0) {
            gxbVar.g(p0c.D5, p0c.A6);
            gxbVar.o(R.drawable.msg2_speech, wi6.M0(2131744785, null), false);
            gxbVar.setSubtitle(wi6.M0(2131744811, null));
            gxbVar.s = 64;
            gxbVar.x = (byte) 60;
            gxbVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, w3c] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, ce8] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, sf3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, bi9, java.lang.Object, os] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, d1c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [a1c] */
    /* JADX WARN: Type inference failed for: r1v9, types: [ysb] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        ?? w3cVar;
        View view;
        int i2;
        tr5 tr5Var;
        int i3;
        int i4;
        k0c k0cVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new fzb(context);
                break;
            case 2:
                view = new wxb(context);
                break;
            case 3:
                view = new aoa(context, (nu9) null);
                break;
            case 4:
                w3cVar = new w3c(context);
                w3cVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                w3cVar.a = textView;
                r1c.X(textView, p0c.A6, null);
                vu8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                boolean z = wi6.a0;
                w3cVar.addView(textView, n6f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                w3cVar.b = imageView;
                r1c.s(imageView, p0c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                w3cVar.addView(imageView, n6f.d(19, 14.0f, (wi6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = w3cVar;
                break;
            case 5:
                view = new jm5(context);
                break;
            case 6:
                view = new c1c(this, context);
                break;
            case 7:
                view = new kxb(context);
                break;
            case 8:
                view = new k1c(themeActivity, context);
                break;
            case 9:
                w3cVar = new d1c(context, (byte) 0);
                w3cVar.b = new qc2[2];
                w3cVar.setOrientation(0);
                w3cVar.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    qc2[] qc2VarArr = (qc2[]) w3cVar.b;
                    if (i5 >= qc2VarArr.length) {
                        view = w3cVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        qc2 qc2Var = new qc2(context, (byte) 0);
                        qc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        qc2Var.e = textPaint;
                        qc2Var.setWillNotDraw(false);
                        qc2Var.c = z2;
                        qc2Var.setContentDescription(wi6.M0(z2 ? 2131752179 : 2131752180, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        pc2 pc2Var = new pc2(qc2Var, context);
                        qc2Var.d = pc2Var;
                        pc2Var.setSize(bm.M(20.0f));
                        qc2Var.addView(pc2Var, n6f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = hqa.m1;
                        pc2Var.a(!z2 ? z3 : !z3, false);
                        qc2VarArr[i5] = qc2Var;
                        w3cVar.addView(((qc2[]) w3cVar.b)[i5], n6f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((qc2[]) w3cVar.b)[i5].setOnClickListener(new x6(r0, w3cVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new iy7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                e1c e1cVar = new e1c(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = e1cVar;
                e1cVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new oi9(-1, bm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final f1c f1cVar = new f1c(context, k0cVar, b);
                f1cVar.setFocusable(false);
                f1cVar.setItemAnimator(null);
                f1cVar.setLayoutAnimation(null);
                f1cVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                f1cVar.setClipToPadding(false);
                cc6 cc6Var = new cc6();
                cc6Var.i1(0);
                f1cVar.setLayoutManager(cc6Var);
                final g0 g0Var = new g0(themeActivity, context);
                f1cVar.setAdapter(g0Var);
                f1cVar.setOnItemClickListener(new ph9() { // from class: org.telegram.ui.e0
                    @Override // ph9
                    public final void e(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        o0c B0 = b2 == 1 ? p0c.J : p0c.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new k3c(B0, false, 1, false, b2 == 1));
                        } else {
                            n0c n0cVar = (n0c) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = n0cVar.a;
                            if (i7 != i8) {
                                p0c.J1(B0, b2 == 1, i8, view3);
                                e24.q(B0, n0cVar.a);
                                p0c.L1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new k3c(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = bm.M(52.0f);
                        int i9 = left - M;
                        f1c f1cVar2 = f1cVar;
                        if (i9 < 0) {
                            f1cVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > f1cVar2.getMeasuredWidth()) {
                                f1cVar2.C0(i10 - f1cVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = f1cVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = f1cVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                f1cVar.setOnItemLongClickListener((rh9) new n2a(this, g0Var, (byte) 14));
                f1cVar.setLayoutParams(new oi9(-1, bm.M(62.0f)));
                view = f1cVar;
                break;
            case 13:
                w3cVar = new a1c(themeActivity, context);
                view = w3cVar;
                break;
            case 14:
            case 18:
            default:
                view = new gxb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                w3cVar = new ysb(context, i2);
                view = w3cVar;
                break;
            case 16:
                tr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                w3cVar = new ce8(context, tr5Var, 0);
                w3cVar.setImportantForAccessibility(4);
                view = w3cVar;
                break;
            case 17:
                w3cVar = new sf3(context, themeActivity, themeActivity.f);
                w3cVar.setFocusable(false);
                w3cVar.setLayoutParams(new oi9(-1, -2));
                view = w3cVar;
                break;
            case 19:
                view = new id9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                w3cVar = new os(context, null);
                w3cVar.f3 = new ArrayList();
                w3cVar.h3 = i3;
                w3cVar.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                w3cVar.setFocusable(false);
                w3cVar.setItemAnimator(null);
                w3cVar.setLayoutAnimation(null);
                cc6 cc6Var2 = new cc6(0, false);
                w3cVar.g3 = cc6Var2;
                w3cVar.setLayoutManager(cc6Var2);
                w3cVar.setAdapter(new js(w3cVar, b));
                w3cVar.i(new ks(w3cVar, b));
                w3cVar.setOnItemClickListener(new is((Object) w3cVar, themeActivity, context, b));
                w3cVar.H1();
                view = w3cVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new sd8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                re7 re7Var = new re7(context);
                re7Var.setDelegate(new n2a(this, re7Var, (byte) 13));
                view = re7Var;
                break;
            case 23:
                g1c g1cVar = new g1c(context);
                g1cVar.E = -1;
                g1cVar.F = 1.0f;
                view = g1cVar;
                break;
        }
        return new lh9(view);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        if (cj9Var.f == 4) {
            ((w3c) cj9Var.a).setTypeChecked(cj9Var.b() == p0c.o);
        }
    }
}
