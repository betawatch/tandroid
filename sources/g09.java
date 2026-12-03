// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g09 extends kc9 {
    public final Context c;
    public final /* synthetic */ i09 d;

    public g09(i09 i09Var, Context context) {
        this.d = i09Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int b = od9Var.b();
        i09 i09Var = this.d;
        if (b == i09Var.G) {
            return i09Var.r;
        }
        if (od9Var.b() == i09Var.Y) {
            return true;
        }
        switch (od9Var.f) {
        }
        return i09Var.r;
    }

    @Override // rc9
    public final int b() {
        return this.d.a0;
    }

    @Override // rc9
    public final int d(int i) {
        i09 i09Var = this.d;
        if (i == i09Var.x || i == i09Var.M || i == i09Var.V || i == i09Var.R) {
            return 0;
        }
        if (i == i09Var.H || i == i09Var.I || i == i09Var.K || i == i09Var.J || i == i09Var.S || i == i09Var.T || i == i09Var.Y) {
            return 1;
        }
        if (i == i09Var.P || i == i09Var.X || i == i09Var.L || i == i09Var.U) {
            return 2;
        }
        if (i == i09Var.W) {
            return 3;
        }
        if (i == i09Var.N || i == i09Var.O) {
            return 4;
        }
        if (i == i09Var.y) {
            return 5;
        }
        if (i == i09Var.E || i == i09Var.Z) {
            return 6;
        }
        return (i == i09Var.F || i == i09Var.G || i == i09Var.Q) ? 7 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        i09 i09Var = this.d;
        rtb rtbVar = i09Var.e;
        long j = i09Var.h;
        long j2 = i09Var.f;
        int i8 = od9Var.f;
        View view = od9Var.a;
        switch (i8) {
            case 0:
                fj5 fj5Var = (fj5) view;
                if (i != i09Var.x) {
                    if (i != i09Var.M) {
                        if (i != i09Var.V) {
                            if (i == i09Var.R) {
                                fj5Var.setText(of6.M0(2131742917, null));
                                break;
                            }
                        } else {
                            fj5Var.setText(of6.M0(2131747618, null));
                            break;
                        }
                    } else {
                        fj5Var.setText(of6.M0(2131746353, null));
                        break;
                    }
                } else {
                    fj5Var.setText(of6.M0(2131750427, null));
                    break;
                }
                break;
            case 1:
                nsb nsbVar = (nsb) view;
                String p = eu7.p(j2, j, false);
                i2 = ((e) i09Var).currentAccount;
                SharedPreferences sharedPreferences = yg7.s1(i2).X3;
                if (i != i09Var.Y) {
                    uub.X(nsbVar.getTextView(), wtb.G6, rtbVar);
                    if (i != i09Var.H) {
                        if (i != i09Var.S) {
                            if (i != i09Var.I) {
                                if (i != i09Var.K) {
                                    if (i != i09Var.J) {
                                        if (i == i09Var.T) {
                                            int g = my6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            nsbVar.c(of6.M0(2131743255, null), of6.M0(2131748466, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        nsbVar.c(of6.M0(2131743255, null), of6.M0(2131743253, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    nsbVar.c(of6.M0(2131743255, null), of6.M0(2131745081, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                nsbVar.c(of6.M0(2131743255, null), of6.M0(2131743254, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = my6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = my6.g("smart_delay_", p, sharedPreferences, ds7.J2);
                                        if (g2 != 0) {
                                            nsbVar.c(of6.M0(2131745015, null), of6.a0("SmartNotificationsInfo", null, 2131745013, Integer.valueOf(g2), of6.G(g3 / 60, "Minutes", new Object[0])), false, i09Var.K != -1);
                                            break;
                                        } else {
                                            nsbVar.c(of6.M0(2131745015, null), of6.M0(2131745014, null), false, i09Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = my6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747595, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747596, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747594, null), false, false);
                                                break;
                                            }
                                        } else {
                                            nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747593, null), false, false);
                                            break;
                                        }
                                    } else {
                                        nsbVar.c(of6.M0(2131747620, null), of6.M0(2131747597, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = my6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = of6.M0(2131743255, null);
                                                String M03 = of6.M0(2131748466, null);
                                                if (i09Var.J == -1 && i09Var.K == -1) {
                                                    r11 = false;
                                                }
                                                nsbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = of6.M0(2131743255, null);
                                            String M05 = of6.M0(2131743253, null);
                                            if (i09Var.J == -1 && i09Var.K == -1) {
                                                r11 = false;
                                            }
                                            nsbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = of6.M0(2131743255, null);
                                        String M07 = of6.M0(2131745081, null);
                                        if (i09Var.J == -1 && i09Var.K == -1) {
                                            r11 = false;
                                        }
                                        nsbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = of6.M0(2131743255, null);
                                    String M09 = of6.M0(2131743254, null);
                                    if (i09Var.J == -1 && i09Var.K == -1) {
                                        r11 = false;
                                    }
                                    nsbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(z00.i("ringtone_", p), of6.M0(2131751556, null));
                            if (string.equals("NoSound")) {
                                string = of6.M0(2131747869, null);
                            }
                            nsbVar.c(of6.M0(2131742879, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(z00.i("sound_", p), of6.M0(2131744995, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = i09Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? of6.M0(2131751636, null) : xu7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = of6.M0(2131747869, null);
                        } else if (string2.equals("Default")) {
                            string2 = of6.M0(2131744995, null);
                        }
                        nsbVar.c(of6.M0(2131744998, null), string2, false, true);
                        break;
                    }
                } else {
                    nsbVar.b(of6.M0(2131745818, null), false);
                    uub.X(nsbVar.getTextView(), wtb.q7, rtbVar);
                    break;
                }
                break;
            case 2:
                frb frbVar = (frb) view;
                frbVar.setFixedSize(0);
                if (i != i09Var.P) {
                    if (i != i09Var.X) {
                        if (i != i09Var.L) {
                            if (i == i09Var.U) {
                                frbVar.setText(of6.M0(2131742882, null));
                                break;
                            }
                        } else if (i09Var.K != -1) {
                            frbVar.setText(of6.M0(2131746585, null));
                            break;
                        } else {
                            frbVar.setText("");
                            break;
                        }
                    } else {
                        frbVar.setText(of6.M0(2131747616, null));
                        break;
                    }
                } else {
                    frbVar.setText(of6.M0(2131746352, null));
                    break;
                }
                break;
            case 3:
                vqb vqbVar = (vqb) view;
                String p2 = eu7.p(j2, j, false);
                i3 = ((e) i09Var).currentAccount;
                SharedPreferences sharedPreferences2 = yg7.s1(i3).X3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? my6.g("color_", p2, sharedPreferences2, -16776961) : uh3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (vqb.f[i9] == g6) {
                            g6 = vqb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                vqbVar.b(g6, of6.M0(2131747617, null), false);
                break;
            case 4:
                r79 r79Var = (r79) view;
                i4 = ((e) i09Var).currentAccount;
                SharedPreferences sharedPreferences3 = yg7.s1(i4).X3;
                int g7 = my6.g("popup_", eu7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(uh3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != i09Var.N) {
                    if (i == i09Var.O) {
                        r79Var.c(of6.M0(2131746814, null), g7 == 2, false);
                        r79Var.setTag(2);
                        break;
                    }
                } else {
                    r79Var.c(of6.M0(2131746813, null), g7 == 1, true);
                    r79Var.setTag(1);
                    break;
                }
                break;
            case 5:
                tgc tgcVar = (tgc) view;
                if (uh3.D(j2)) {
                    i6 = ((e) i09Var).currentAccount;
                    M0 = yg7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) i09Var).currentAccount;
                    M0 = yg7.s1(i5).M0(Long.valueOf(-j2));
                }
                tgcVar.a(null, M0);
                break;
            case 6:
                eia eiaVar = (eia) view;
                boolean z = i > 0;
                r11 = i < i09Var.a0 - 1;
                if (eiaVar.c != z || eiaVar.d != r11) {
                    eiaVar.c = z;
                    eiaVar.d = r11;
                    int i10 = eiaVar.b;
                    if (i10 != 0) {
                        eiaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        eiaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                tqb tqbVar = (tqb) view;
                i7 = ((e) i09Var).currentAccount;
                SharedPreferences sharedPreferences4 = yg7.s1(i7).X3;
                if (i != i09Var.F) {
                    if (i != i09Var.G) {
                        if (i == i09Var.Q) {
                            String i11 = z00.i("stories_", eu7.p(j2, j, false));
                            if (i09Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            tqbVar.f(of6.M0(2131744387, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = eu7.p(j2, j, false);
                        tqbVar.f(of6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    tqbVar.f(of6.M0(2131747638, null), i09Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View fj5Var;
        rtb rtbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                fj5Var = new fj5(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 1:
                fj5Var = new nsb(0, rtbVar, context);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 2:
                fj5Var = new frb(context, rtbVar);
                break;
            case 3:
                fj5Var = new vqb(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 4:
                fj5Var = new r79(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 5:
                fj5Var = new tgc(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
            case 6:
                fj5Var = new eia(context, (cn9) null);
                break;
            default:
                fj5Var = new tqb(context, rtbVar);
                uub.h(wtb.d6, rtbVar, fj5Var);
                break;
        }
        return my6.h(fj5Var, fj5Var, -1, -2);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        int i = od9Var.f;
        View view = od9Var.a;
        i09 i09Var = this.d;
        if (i == 0) {
            ((fj5) view).a(null, i09Var.r);
            return;
        }
        if (i == 1) {
            nsb nsbVar = (nsb) view;
            if (od9Var.b() == i09Var.Y) {
                nsbVar.a(null, true);
                return;
            } else {
                nsbVar.a(null, i09Var.r);
                return;
            }
        }
        if (i == 2) {
            ((frb) view).c(null, i09Var.r);
            return;
        }
        if (i == 3) {
            ((vqb) view).a(null, i09Var.r);
            return;
        }
        if (i == 4) {
            ((r79) view).b(null, i09Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        tqb tqbVar = (tqb) view;
        if (od9Var.b() == i09Var.G) {
            tqbVar.e(null, i09Var.r);
        } else if (od9Var.b() == i09Var.Q) {
            tqbVar.e(null, i09Var.r);
        } else {
            tqbVar.e(null, true);
        }
    }
}
