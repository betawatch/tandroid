// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p19 extends sd9 {
    public final Context c;
    public final /* synthetic */ r19 d;

    public p19(r19 r19Var, Context context) {
        this.d = r19Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int b = ue9Var.b();
        r19 r19Var = this.d;
        if (b == r19Var.G) {
            return r19Var.r;
        }
        if (ue9Var.b() == r19Var.Y) {
            return true;
        }
        switch (ue9Var.f) {
        }
        return r19Var.r;
    }

    @Override // yd9
    public final int b() {
        return this.d.a0;
    }

    @Override // yd9
    public final int d(int i) {
        r19 r19Var = this.d;
        if (i == r19Var.x || i == r19Var.M || i == r19Var.V || i == r19Var.R) {
            return 0;
        }
        if (i == r19Var.H || i == r19Var.I || i == r19Var.K || i == r19Var.J || i == r19Var.S || i == r19Var.T || i == r19Var.Y) {
            return 1;
        }
        if (i == r19Var.P || i == r19Var.X || i == r19Var.L || i == r19Var.U) {
            return 2;
        }
        if (i == r19Var.W) {
            return 3;
        }
        if (i == r19Var.N || i == r19Var.O) {
            return 4;
        }
        if (i == r19Var.y) {
            return 5;
        }
        if (i == r19Var.E || i == r19Var.Z) {
            return 6;
        }
        return (i == r19Var.F || i == r19Var.G || i == r19Var.Q) ? 7 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        r19 r19Var = this.d;
        hvb hvbVar = r19Var.e;
        long j = r19Var.h;
        long j2 = r19Var.f;
        int i8 = ue9Var.f;
        View view = ue9Var.a;
        switch (i8) {
            case 0:
                pj5 pj5Var = (pj5) view;
                if (i != r19Var.x) {
                    if (i != r19Var.M) {
                        if (i != r19Var.V) {
                            if (i == r19Var.R) {
                                pj5Var.setText(ag6.M0(2131742872, null));
                                break;
                            }
                        } else {
                            pj5Var.setText(ag6.M0(2131747578, null));
                            break;
                        }
                    } else {
                        pj5Var.setText(ag6.M0(2131746313, null));
                        break;
                    }
                } else {
                    pj5Var.setText(ag6.M0(2131750427, null));
                    break;
                }
                break;
            case 1:
                bub bubVar = (bub) view;
                String p = qv7.p(j2, j, false);
                i2 = ((e) r19Var).currentAccount;
                SharedPreferences sharedPreferences = kh7.s1(i2).Z3;
                if (i != r19Var.Y) {
                    jwb.X(bubVar.getTextView(), lvb.G6, hvbVar);
                    if (i != r19Var.H) {
                        if (i != r19Var.S) {
                            if (i != r19Var.I) {
                                if (i != r19Var.K) {
                                    if (i != r19Var.J) {
                                        if (i == r19Var.T) {
                                            int g = wx6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            bubVar.c(ag6.M0(2131743210, null), ag6.M0(2131748466, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        bubVar.c(ag6.M0(2131743210, null), ag6.M0(2131743208, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    bubVar.c(ag6.M0(2131743210, null), ag6.M0(2131745038, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                bubVar.c(ag6.M0(2131743210, null), ag6.M0(2131743209, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = wx6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = wx6.g("smart_delay_", p, sharedPreferences, rt7.J2);
                                        if (g2 != 0) {
                                            bubVar.c(ag6.M0(2131744972, null), ag6.a0("SmartNotificationsInfo", null, 2131744970, Integer.valueOf(g2), ag6.G(g3 / 60, "Minutes", new Object[0])), false, r19Var.K != -1);
                                            break;
                                        } else {
                                            bubVar.c(ag6.M0(2131744972, null), ag6.M0(2131744971, null), false, r19Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = wx6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747555, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747556, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747554, null), false, false);
                                                break;
                                            }
                                        } else {
                                            bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747553, null), false, false);
                                            break;
                                        }
                                    } else {
                                        bubVar.c(ag6.M0(2131747580, null), ag6.M0(2131747557, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = wx6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = ag6.M0(2131743210, null);
                                                String M03 = ag6.M0(2131748466, null);
                                                if (r19Var.J == -1 && r19Var.K == -1) {
                                                    r11 = false;
                                                }
                                                bubVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = ag6.M0(2131743210, null);
                                            String M05 = ag6.M0(2131743208, null);
                                            if (r19Var.J == -1 && r19Var.K == -1) {
                                                r11 = false;
                                            }
                                            bubVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = ag6.M0(2131743210, null);
                                        String M07 = ag6.M0(2131745038, null);
                                        if (r19Var.J == -1 && r19Var.K == -1) {
                                            r11 = false;
                                        }
                                        bubVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = ag6.M0(2131743210, null);
                                    String M09 = ag6.M0(2131743209, null);
                                    if (r19Var.J == -1 && r19Var.K == -1) {
                                        r11 = false;
                                    }
                                    bubVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(a10.i("ringtone_", p), ag6.M0(2131751556, null));
                            if (string.equals("NoSound")) {
                                string = ag6.M0(2131747829, null);
                            }
                            bubVar.c(ag6.M0(2131742834, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(a10.i("sound_", p), ag6.M0(2131744952, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = r19Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? ag6.M0(2131751636, null) : iw7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = ag6.M0(2131747829, null);
                        } else if (string2.equals("Default")) {
                            string2 = ag6.M0(2131744952, null);
                        }
                        bubVar.c(ag6.M0(2131744955, null), string2, false, true);
                        break;
                    }
                } else {
                    bubVar.b(ag6.M0(2131745775, null), false);
                    jwb.X(bubVar.getTextView(), lvb.q7, hvbVar);
                    break;
                }
                break;
            case 2:
                tsb tsbVar = (tsb) view;
                tsbVar.setFixedSize(0);
                if (i != r19Var.P) {
                    if (i != r19Var.X) {
                        if (i != r19Var.L) {
                            if (i == r19Var.U) {
                                tsbVar.setText(ag6.M0(2131742837, null));
                                break;
                            }
                        } else if (r19Var.K != -1) {
                            tsbVar.setText(ag6.M0(2131746545, null));
                            break;
                        } else {
                            tsbVar.setText("");
                            break;
                        }
                    } else {
                        tsbVar.setText(ag6.M0(2131747576, null));
                        break;
                    }
                } else {
                    tsbVar.setText(ag6.M0(2131746312, null));
                    break;
                }
                break;
            case 3:
                jsb jsbVar = (jsb) view;
                String p2 = qv7.p(j2, j, false);
                i3 = ((e) r19Var).currentAccount;
                SharedPreferences sharedPreferences2 = kh7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? wx6.g("color_", p2, sharedPreferences2, -16776961) : uh3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (jsb.f[i9] == g6) {
                            g6 = jsb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                jsbVar.b(g6, ag6.M0(2131747577, null), false);
                break;
            case 4:
                b99 b99Var = (b99) view;
                i4 = ((e) r19Var).currentAccount;
                SharedPreferences sharedPreferences3 = kh7.s1(i4).Z3;
                int g7 = wx6.g("popup_", qv7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(uh3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != r19Var.N) {
                    if (i == r19Var.O) {
                        b99Var.c(ag6.M0(2131746774, null), g7 == 2, false);
                        b99Var.setTag(2);
                        break;
                    }
                } else {
                    b99Var.c(ag6.M0(2131746773, null), g7 == 1, true);
                    b99Var.setTag(1);
                    break;
                }
                break;
            case 5:
                jic jicVar = (jic) view;
                if (uh3.D(j2)) {
                    i6 = ((e) r19Var).currentAccount;
                    M0 = kh7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) r19Var).currentAccount;
                    M0 = kh7.s1(i5).M0(Long.valueOf(-j2));
                }
                jicVar.a(null, M0);
                break;
            case 6:
                mja mjaVar = (mja) view;
                boolean z = i > 0;
                r11 = i < r19Var.a0 - 1;
                if (mjaVar.c != z || mjaVar.d != r11) {
                    mjaVar.c = z;
                    mjaVar.d = r11;
                    int i10 = mjaVar.b;
                    if (i10 != 0) {
                        mjaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        mjaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                hsb hsbVar = (hsb) view;
                i7 = ((e) r19Var).currentAccount;
                SharedPreferences sharedPreferences4 = kh7.s1(i7).Z3;
                if (i != r19Var.F) {
                    if (i != r19Var.G) {
                        if (i == r19Var.Q) {
                            String i11 = a10.i("stories_", qv7.p(j2, j, false));
                            if (r19Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            hsbVar.f(ag6.M0(2131744342, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = qv7.p(j2, j, false);
                        hsbVar.f(ag6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    hsbVar.f(ag6.M0(2131747598, null), r19Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View pj5Var;
        hvb hvbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                pj5Var = new pj5(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 1:
                pj5Var = new bub(0, hvbVar, context);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 2:
                pj5Var = new tsb(context, hvbVar);
                break;
            case 3:
                pj5Var = new jsb(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 4:
                pj5Var = new b99(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 5:
                pj5Var = new jic(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
            case 6:
                pj5Var = new mja(context, (io9) null);
                break;
            default:
                pj5Var = new hsb(context, hvbVar);
                jwb.h(lvb.d6, hvbVar, pj5Var);
                break;
        }
        return wx6.h(pj5Var, pj5Var, -1, -2);
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        int i = ue9Var.f;
        View view = ue9Var.a;
        r19 r19Var = this.d;
        if (i == 0) {
            ((pj5) view).a(null, r19Var.r);
            return;
        }
        if (i == 1) {
            bub bubVar = (bub) view;
            if (ue9Var.b() == r19Var.Y) {
                bubVar.a(null, true);
                return;
            } else {
                bubVar.a(null, r19Var.r);
                return;
            }
        }
        if (i == 2) {
            ((tsb) view).c(null, r19Var.r);
            return;
        }
        if (i == 3) {
            ((jsb) view).a(null, r19Var.r);
            return;
        }
        if (i == 4) {
            ((b99) view).b(null, r19Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        hsb hsbVar = (hsb) view;
        if (ue9Var.b() == r19Var.G) {
            hsbVar.e(null, r19Var.r);
        } else if (ue9Var.b() == r19Var.Q) {
            hsbVar.e(null, r19Var.r);
        } else {
            hsbVar.e(null, true);
        }
    }
}
