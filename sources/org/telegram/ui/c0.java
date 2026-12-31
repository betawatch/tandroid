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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c0 extends qb9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public c0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // vb9
    public final int b() {
        return this.e.R0;
    }

    @Override // vb9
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

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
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
        int i14 = rc9Var.f;
        View view = rc9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            pte pteVar = (pte) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (ave.o == 0 || ave.J == null) {
                    pteVar.c(rf6.M0(2131753738, null), rf6.M0(2131753737, null), false, false);
                    return;
                } else {
                    pteVar.c(rf6.M0(2131753738, null), ave.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = ave.r;
                int i16 = i15 / 60;
                pteVar.c(rf6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = ave.s;
                int i18 = i17 / 60;
                pteVar.c(rf6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                pteVar.c(rf6.M0(2131753735, "AutoNightUpdateLocation"), ave.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = gg7.g1().getInt("sortContactsBy", 0);
                pteVar.c(rf6.M0(2131744783, "SortBy"), i19 == 0 ? rf6.M0(2131751523, "Default") : i19 == 1 ? rf6.M0(2131744779, "FirstName") : rf6.M0(2131744778, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                pteVar.b(rf6.M0(2131748906, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = oia.o1;
                pteVar.c(rf6.M0(2131751290, "DistanceUnits"), i20 == 0 ? rf6.M0(2131751289, "DistanceUnitsAutomatic") : i20 == 1 ? rf6.M0(2131751288, "DistanceUnitsKilometers") : rf6.M0(2131751287, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                pteVar.c(rf6.M0(2131745328, null), c0a.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    pteVar.c(rf6.M0(2131748040, null), rf6.M0(oia.p0 ? 2131748038 : 2131748039, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            hse hseVar = (hse) view;
            hseVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                hseVar.setText(rf6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (ave.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                hseVar.setText(ThemeActivity.E0());
                return;
            }
            if (i == themeActivity.C0) {
                hseVar.setText(rf6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                hseVar.setText(rf6.M0(2131748501, "LiteModeInfo"));
                return;
            } else {
                hseVar.setFixedSize(12);
                hseVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            wxe wxeVar = (wxe) view;
            if (i == themeActivity.V) {
                wxeVar.a(rf6.M0(2131753747, "AutoNightDisabled"), ave.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                wxeVar.a(rf6.M0(2131753741, "AutoNightScheduled"), ave.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                wxeVar.a(rf6.M0(2131753750, "AutoNightAdaptive"), ave.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    wxeVar.a(rf6.M0(2131753740, "AutoNightSystemDefault"), ave.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            xi5 xi5Var = (xi5) view;
            if (i == themeActivity.a0) {
                xi5Var.setText(rf6.M0(2131753742, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                xi5Var.setText(rf6.M0(2131753749, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                xi5Var.setText(rf6.M0(2131753743, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                xi5Var.setText(rf6.M0(2131745512, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    xi5Var.setText(rf6.M0(2131752782, "BuildMyOwnTheme"));
                    return;
                } else {
                    xi5Var.setText(rf6.M0(2131751934, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                xi5Var.setText(rf6.M0(2131743604, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                xi5Var.setText(rf6.M0(2131752149, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                xi5Var.setText(rf6.M0(2131752783, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                xi5Var.setText(rf6.M0(2131752146, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                xi5Var.setText(rf6.M0(2131745174, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                xi5Var.setText(rf6.M0(2131754193, null));
                return;
            }
            if (i == themeActivity.N0) {
                xi5Var.setText(rf6.M0(2131747297, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                xi5Var.setText(rf6.M0(2131748266, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    xi5Var.setText(rf6.M0(2131748077, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((j01) view).setProgress(ave.q);
            return;
        }
        if (i14 == 7) {
            vre vreVar = (vre) view;
            if (i == themeActivity.b0) {
                vreVar.f(rf6.M0(2131753745, "AutoNightLocation"), ave.p, true);
                return;
            }
            if (i == themeActivity.R) {
                vreVar.f(rf6.M0(2131751080, "EnableAnimations"), gg7.g1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                vreVar.f(rf6.M0(2131745155, "SendByEnter"), gg7.g1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                vreVar.g(rf6.M0(2131745956, "RaiseToSpeak"), rf6.M0(2131745955, "RaiseToSpeakInfo"), oia.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                vreVar.g(rf6.M0(2131745958, "RaiseToListen"), rf6.M0(2131745957, "RaiseToListenInfo"), oia.n0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                vreVar.g(rf6.M0(2131747785, "NextMediaTap"), rf6.M0(2131747784, "NextMediaTapInfo"), oia.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                vreVar.g(rf6.M0(2131746963, null), rf6.M0(2131746962, "PauseMusicOnRecordInfo"), oia.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                vreVar.f(rf6.M0(2131746964, null), oia.A0, true);
                return;
            }
            if (i == themeActivity.H) {
                vreVar.g(rf6.M0(2131751361, "DirectShare"), rf6.M0(2131751360, "DirectShareInfo"), oia.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                vreVar.g(rf6.M0(2131744853, null), rf6.M0(2131744852, null), themeActivity.getMessagesController().l5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((ee3) view).a();
                return;
            }
            if (i14 == 19) {
                g79 g79Var = (g79) view;
                if (i == themeActivity.L) {
                    g79Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    g79Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((b98) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                ((qve) view).d(rf6.M0(themeActivity.p0 == 1 ? 2131748073 : 2131748075, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    iu7 iu7Var = (iu7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            iu7Var.b(rf6.M0(2131748851, null), rf6.M0(2131748850, null), R.drawable.msg2_language, themeActivity.getMessagesController().U2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = ave.o != 0;
                        String A0 = z ? ave.A0() : rf6.M0(2131753737, "AutoNightThemeOff");
                        if (z) {
                            int i21 = ave.o;
                            A0 = zo6.o(i21 == 1 ? rf6.M0(2131753741, "AutoNightScheduled") : i21 == 3 ? rf6.M0(2131753740, "AutoNightSystemDefault") : rf6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                        }
                        iu7Var.b(rf6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.J1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    rb9 rb9Var = (rb9) view;
                    d0 d0Var = (d0) rb9Var.getAdapter();
                    d0Var.f();
                    int indexOf = d0Var.e.indexOf(d0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = d0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((l86) rb9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - pm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        rre rreVar = (rre) view;
        rreVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            rreVar.setSubtitle(null);
            int i22 = ave.k6;
            rreVar.g(i22, i22);
            String M0 = rf6.M0(2131752493, null);
            i11 = themeActivity.changeUserColor;
            rreVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            rreVar.setSubtitle(null);
            int i23 = ave.k6;
            rreVar.g(i23, i23);
            rreVar.o(R.drawable.msg_theme, rf6.M0(2131751204, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            rreVar.setSubtitle(null);
            int i24 = ave.k6;
            rreVar.g(i24, i24);
            rreVar.o(R.drawable.msg_colors, rf6.M0(2131751635, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            rreVar.g(ave.D5, ave.A6);
            rreVar.o(R.drawable.msg2_animations, rf6.M0(2131748502, null), true);
            rreVar.setSubtitle(rf6.M0(2131748501, null));
            rreVar.x = (byte) 60;
            rreVar.s = 64;
            rreVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            rreVar.g(ave.D5, ave.A6);
            rreVar.o(R.drawable.msg2_sticker, rf6.M0(2131744275, null), true);
            rreVar.setSubtitle(rf6.M0(2131744274, null));
            rreVar.s = 64;
            rreVar.x = (byte) 60;
            rreVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            rreVar.g(ave.D5, ave.A6);
            rreVar.o(R.drawable.msg2_speech, rf6.M0(2131744722, null), false);
            rreVar.setSubtitle(rf6.M0(2131744748, null));
            rreVar.s = 64;
            rreVar.x = (byte) 60;
            rreVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, wxe] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, nve] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        ?? wxeVar;
        View view;
        int i2;
        fo5 fo5Var;
        int i3;
        int i4;
        byte b = 16;
        wue wueVar = null;
        byte b2 = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new pte(context);
                break;
            case 2:
                view = new hse(context);
                break;
            case 3:
                view = new iga(context, (dd8) null);
                break;
            case 4:
                wxeVar = new wxe(context);
                wxeVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                wxeVar.a = textView;
                bwe.X(textView, ave.A6, null);
                qp8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                boolean z = rf6.a0;
                wxeVar.addView(textView, g2i.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                wxeVar.b = imageView;
                bwe.s(imageView, ave.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                wxeVar.addView(imageView, g2i.d(19, 14.0f, (rf6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = wxeVar;
                break;
            case 5:
                view = new xi5(context);
                break;
            case 6:
                view = new mve(this, context);
                break;
            case 7:
                view = new vre(context);
                break;
            case 8:
                view = new uve(themeActivity, context);
                break;
            case 9:
                wxeVar = new nve(context, (byte) 0);
                wxeVar.b = new ya2[2];
                wxeVar.setOrientation(0);
                wxeVar.setPadding(pm.M(21.0f), pm.M(10.0f), pm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    ya2[] ya2VarArr = (ya2[]) wxeVar.b;
                    if (i5 >= ya2VarArr.length) {
                        view = wxeVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        ya2 ya2Var = new ya2(context, (byte) 0);
                        ya2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ya2Var.e = textPaint;
                        ya2Var.setWillNotDraw(false);
                        ya2Var.c = z2;
                        ya2Var.setContentDescription(rf6.M0(z2 ? 2131752147 : 2131752148, null));
                        textPaint.setTextSize(pm.M(13.0f));
                        xa2 xa2Var = new xa2(ya2Var, context);
                        ya2Var.d = xa2Var;
                        xa2Var.setSize(pm.M(20.0f));
                        ya2Var.addView(xa2Var, g2i.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = oia.l1;
                        xa2Var.a(!z2 ? z3 : !z3, false);
                        ya2VarArr[i5] = ya2Var;
                        wxeVar.addView(((ya2[]) wxeVar.b)[i5], g2i.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((ya2[]) wxeVar.b)[i5].setOnClickListener(new y6(wxeVar, z2, r0));
                        i5++;
                    }
                }
            case 10:
                view = new iu7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                ove oveVar = new ove(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = oveVar;
                oveVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new dc9(-1, pm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final pve pveVar = new pve(context, wueVar, b2);
                pveVar.setFocusable(false);
                pveVar.setItemAnimator(null);
                pveVar.setLayoutAnimation(null);
                pveVar.setPadding(pm.M(11.0f), 0, pm.M(11.0f), 0);
                pveVar.setClipToPadding(false);
                l86 l86Var = new l86();
                l86Var.i1(0);
                pveVar.setLayoutManager(l86Var);
                final d0 d0Var = new d0(themeActivity, context);
                pveVar.setAdapter(d0Var);
                pveVar.setOnItemClickListener(new fb9() { // from class: org.telegram.ui.b0
                    @Override // fb9
                    public final void f(int i6, View view3) {
                        ThemeActivity themeActivity2 = c0.this.e;
                        byte b3 = themeActivity2.f;
                        zue B0 = b3 == 1 ? ave.J : ave.B0();
                        d0 d0Var2 = d0Var;
                        if (i6 == d0Var2.b() - 1) {
                            themeActivity2.presentFragment(new kxe(B0, false, 1, false, b3 == 1));
                        } else {
                            yue yueVar = (yue) d0Var2.e.get(i6);
                            int i7 = B0.c0;
                            int i8 = yueVar.a;
                            if (i7 != i8) {
                                ave.K1(B0, b3 == 1, i8, view3);
                                e14.r(B0, yueVar.a);
                                ave.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new kxe(B0, false, 1, i8 >= 100, b3 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = pm.M(52.0f);
                        int i9 = left - M;
                        pve pveVar2 = pveVar;
                        if (i9 < 0) {
                            pveVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > pveVar2.getMeasuredWidth()) {
                                pveVar2.C0(i10 - pveVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = pveVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = pveVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                pveVar.setOnItemLongClickListener((hb9) new zs9(this, d0Var, b));
                pveVar.setLayoutParams(new dc9(-1, pm.M(62.0f)));
                view = pveVar;
                break;
            case 13:
                view = new kve(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new rre(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new njb(context, i2);
                break;
            case 16:
                fo5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View j98Var = new j98(context, fo5Var, 0);
                j98Var.setImportantForAccessibility(4);
                view = j98Var;
                break;
            case 17:
                View ee3Var = new ee3(context, themeActivity, themeActivity.f);
                ee3Var.setFocusable(false);
                ee3Var.setLayoutParams(new dc9(-1, -2));
                view = ee3Var;
                break;
            case 19:
                view = new g79(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ct ctVar = new ct(context, null);
                ctVar.i3 = new ArrayList();
                ctVar.k3 = i3;
                ctVar.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
                ctVar.setFocusable(false);
                ctVar.setItemAnimator(null);
                ctVar.setLayoutAnimation(null);
                l86 l86Var2 = new l86(0, false);
                ctVar.j3 = l86Var2;
                ctVar.setLayoutManager(l86Var2);
                ctVar.setAdapter(new xs(ctVar, b2));
                ctVar.i(new ys(ctVar, b2));
                ctVar.setOnItemClickListener(new ws(ctVar, themeActivity, context, b2));
                ctVar.I1();
                view = ctVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new b98(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                fa7 fa7Var = new fa7(context);
                fa7Var.setDelegate(new zs9((Object) this, (Object) fa7Var, (byte) 15));
                view = fa7Var;
                break;
            case 23:
                qve qveVar = new qve(context);
                qveVar.H = -1;
                qveVar.I = 1.0f;
                view = qveVar;
                break;
        }
        return new bb9(view);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        if (rc9Var.f == 4) {
            ((wxe) rc9Var.a).setTypeChecked(rc9Var.b() == ave.o);
        }
    }
}
