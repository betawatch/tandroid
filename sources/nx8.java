// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nx8 extends t99 {
    public final Context c;
    public final /* synthetic */ px8 d;

    public nx8(px8 px8Var, Context context) {
        this.d = px8Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int b = xa9Var.b();
        px8 px8Var = this.d;
        if (b == px8Var.G) {
            return px8Var.r;
        }
        if (xa9Var.b() == px8Var.Y) {
            return true;
        }
        switch (xa9Var.f) {
        }
        return px8Var.r;
    }

    @Override // aa9
    public final int b() {
        return this.d.a0;
    }

    @Override // aa9
    public final int d(int i) {
        px8 px8Var = this.d;
        if (i == px8Var.x || i == px8Var.M || i == px8Var.V || i == px8Var.R) {
            return 0;
        }
        if (i == px8Var.H || i == px8Var.I || i == px8Var.K || i == px8Var.J || i == px8Var.S || i == px8Var.T || i == px8Var.Y) {
            return 1;
        }
        if (i == px8Var.P || i == px8Var.X || i == px8Var.L || i == px8Var.U) {
            return 2;
        }
        if (i == px8Var.W) {
            return 3;
        }
        if (i == px8Var.N || i == px8Var.O) {
            return 4;
        }
        if (i == px8Var.y) {
            return 5;
        }
        if (i == px8Var.E || i == px8Var.Z) {
            return 6;
        }
        return (i == px8Var.F || i == px8Var.G || i == px8Var.Q) ? 7 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject N0;
        int i6;
        int i7;
        px8 px8Var = this.d;
        wqb wqbVar = px8Var.e;
        long j = px8Var.h;
        long j2 = px8Var.f;
        int i8 = xa9Var.f;
        View view = xa9Var.a;
        switch (i8) {
            case 0:
                fh5 fh5Var = (fh5) view;
                if (i != px8Var.x) {
                    if (i != px8Var.M) {
                        if (i != px8Var.V) {
                            if (i == px8Var.R) {
                                fh5Var.setText(nd6.M0(2131742899, null));
                                break;
                            }
                        } else {
                            fh5Var.setText(nd6.M0(2131747599, null));
                            break;
                        }
                    } else {
                        fh5Var.setText(nd6.M0(2131746334, null));
                        break;
                    }
                } else {
                    fh5Var.setText(nd6.M0(2131750403, null));
                    break;
                }
                break;
            case 1:
                rpb rpbVar = (rpb) view;
                String p = nr7.p(j2, j, false);
                i2 = ((e) px8Var).currentAccount;
                SharedPreferences sharedPreferences = ye7.t1(i2).X3;
                if (i != px8Var.Y) {
                    asb.X(rpbVar.getTextView(), brb.G6, wqbVar);
                    if (i != px8Var.H) {
                        if (i != px8Var.S) {
                            if (i != px8Var.I) {
                                if (i != px8Var.K) {
                                    if (i != px8Var.J) {
                                        if (i == px8Var.T) {
                                            int g = ow6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            rpbVar.c(nd6.M0(2131743237, null), nd6.M0(2131748445, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        rpbVar.c(nd6.M0(2131743237, null), nd6.M0(2131743235, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    rpbVar.c(nd6.M0(2131743237, null), nd6.M0(2131745062, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                rpbVar.c(nd6.M0(2131743237, null), nd6.M0(2131743236, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = ow6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = ow6.g("smart_delay_", p, sharedPreferences, op7.J2);
                                        if (g2 != 0) {
                                            rpbVar.c(nd6.M0(2131744996, null), nd6.a0("SmartNotificationsInfo", null, 2131744994, Integer.valueOf(g2), nd6.G(g3 / 60, "Minutes", new Object[0])), false, px8Var.K != -1);
                                            break;
                                        } else {
                                            rpbVar.c(nd6.M0(2131744996, null), nd6.M0(2131744995, null), false, px8Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = ow6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747576, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747577, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747575, null), false, false);
                                                break;
                                            }
                                        } else {
                                            rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747574, null), false, false);
                                            break;
                                        }
                                    } else {
                                        rpbVar.c(nd6.M0(2131747601, null), nd6.M0(2131747578, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = ow6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M0 = nd6.M0(2131743237, null);
                                                String M02 = nd6.M0(2131748445, null);
                                                if (px8Var.J == -1 && px8Var.K == -1) {
                                                    r11 = false;
                                                }
                                                rpbVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = nd6.M0(2131743237, null);
                                            String M04 = nd6.M0(2131743235, null);
                                            if (px8Var.J == -1 && px8Var.K == -1) {
                                                r11 = false;
                                            }
                                            rpbVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = nd6.M0(2131743237, null);
                                        String M06 = nd6.M0(2131745062, null);
                                        if (px8Var.J == -1 && px8Var.K == -1) {
                                            r11 = false;
                                        }
                                        rpbVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = nd6.M0(2131743237, null);
                                    String M08 = nd6.M0(2131743236, null);
                                    if (px8Var.J == -1 && px8Var.K == -1) {
                                        r11 = false;
                                    }
                                    rpbVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(b10.i("ringtone_", p), nd6.M0(2131751532, null));
                            if (string.equals("NoSound")) {
                                string = nd6.M0(2131747850, null);
                            }
                            rpbVar.c(nd6.M0(2131742861, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(b10.i("sound_", p), nd6.M0(2131744976, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = px8Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? nd6.M0(2131751612, null) : gs7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = nd6.M0(2131747850, null);
                        } else if (string2.equals("Default")) {
                            string2 = nd6.M0(2131744976, null);
                        }
                        rpbVar.c(nd6.M0(2131744979, null), string2, false, true);
                        break;
                    }
                } else {
                    rpbVar.b(nd6.M0(2131745799, null), false);
                    asb.X(rpbVar.getTextView(), brb.q7, wqbVar);
                    break;
                }
                break;
            case 2:
                job jobVar = (job) view;
                jobVar.setFixedSize(0);
                if (i != px8Var.P) {
                    if (i != px8Var.X) {
                        if (i != px8Var.L) {
                            if (i == px8Var.U) {
                                jobVar.setText(nd6.M0(2131742864, null));
                                break;
                            }
                        } else if (px8Var.K != -1) {
                            jobVar.setText(nd6.M0(2131746566, null));
                            break;
                        } else {
                            jobVar.setText("");
                            break;
                        }
                    } else {
                        jobVar.setText(nd6.M0(2131747597, null));
                        break;
                    }
                } else {
                    jobVar.setText(nd6.M0(2131746333, null));
                    break;
                }
                break;
            case 3:
                znb znbVar = (znb) view;
                String p2 = nr7.p(j2, j, false);
                i3 = ((e) px8Var).currentAccount;
                SharedPreferences sharedPreferences2 = ye7.t1(i3).X3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? ow6.g("color_", p2, sharedPreferences2, -16776961) : fh3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (znb.f[i9] == g6) {
                            g6 = znb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                znbVar.b(g6, nd6.M0(2131747598, null), false);
                break;
            case 4:
                x49 x49Var = (x49) view;
                i4 = ((e) px8Var).currentAccount;
                SharedPreferences sharedPreferences3 = ye7.t1(i4).X3;
                int g7 = ow6.g("popup_", nr7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(fh3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != px8Var.N) {
                    if (i == px8Var.O) {
                        x49Var.c(nd6.M0(2131746795, null), g7 == 2, false);
                        x49Var.setTag(2);
                        break;
                    }
                } else {
                    x49Var.c(nd6.M0(2131746794, null), g7 == 1, true);
                    x49Var.setTag(1);
                    break;
                }
                break;
            case 5:
                wdc wdcVar = (wdc) view;
                if (fh3.D(j2)) {
                    i6 = ((e) px8Var).currentAccount;
                    N0 = ye7.t1(i6).Y1(Long.valueOf(j2));
                } else {
                    i5 = ((e) px8Var).currentAccount;
                    N0 = ye7.t1(i5).N0(Long.valueOf(-j2));
                }
                wdcVar.a(null, N0);
                break;
            case 6:
                kfa kfaVar = (kfa) view;
                boolean z = i > 0;
                r11 = i < px8Var.a0 - 1;
                if (kfaVar.c != z || kfaVar.d != r11) {
                    kfaVar.c = z;
                    kfaVar.d = r11;
                    int i10 = kfaVar.b;
                    if (i10 != 0) {
                        kfaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        kfaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                xnb xnbVar = (xnb) view;
                i7 = ((e) px8Var).currentAccount;
                SharedPreferences sharedPreferences4 = ye7.t1(i7).X3;
                if (i != px8Var.F) {
                    if (i != px8Var.G) {
                        if (i == px8Var.Q) {
                            String i11 = b10.i("stories_", nr7.p(j2, j, false));
                            if (px8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            xnbVar.f(nd6.M0(2131744369, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = nr7.p(j2, j, false);
                        xnbVar.f(nd6.M0(2131748259, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    xnbVar.f(nd6.M0(2131747619, null), px8Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View fh5Var;
        wqb wqbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                fh5Var = new fh5(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 1:
                fh5Var = new rpb(0, wqbVar, context);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 2:
                fh5Var = new job(context, wqbVar);
                break;
            case 3:
                fh5Var = new znb(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 4:
                fh5Var = new x49(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 5:
                fh5Var = new wdc(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
            case 6:
                fh5Var = new kfa(context, (mk9) null);
                break;
            default:
                fh5Var = new xnb(context, wqbVar);
                asb.h(brb.d6, wqbVar, fh5Var);
                break;
        }
        return ow6.h(fh5Var, fh5Var, -1, -2);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        int i = xa9Var.f;
        View view = xa9Var.a;
        px8 px8Var = this.d;
        if (i == 0) {
            ((fh5) view).a(null, px8Var.r);
            return;
        }
        if (i == 1) {
            rpb rpbVar = (rpb) view;
            if (xa9Var.b() == px8Var.Y) {
                rpbVar.a(null, true);
                return;
            } else {
                rpbVar.a(null, px8Var.r);
                return;
            }
        }
        if (i == 2) {
            ((job) view).c(null, px8Var.r);
            return;
        }
        if (i == 3) {
            ((znb) view).a(null, px8Var.r);
            return;
        }
        if (i == 4) {
            ((x49) view).b(null, px8Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        xnb xnbVar = (xnb) view;
        if (xa9Var.b() == px8Var.G) {
            xnbVar.e(null, px8Var.r);
        } else if (xa9Var.b() == px8Var.Q) {
            xnbVar.e(null, px8Var.r);
        } else {
            xnbVar.e(null, true);
        }
    }
}
