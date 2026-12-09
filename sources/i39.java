// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i39 extends gf9 {
    public final Context c;
    public final /* synthetic */ k39 d;

    public i39(k39 k39Var, Context context) {
        this.d = k39Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int b = ig9Var.b();
        k39 k39Var = this.d;
        if (b == k39Var.G) {
            return k39Var.r;
        }
        if (ig9Var.b() == k39Var.Y) {
            return true;
        }
        switch (ig9Var.f) {
        }
        return k39Var.r;
    }

    @Override // mf9
    public final int b() {
        return this.d.a0;
    }

    @Override // mf9
    public final int d(int i) {
        k39 k39Var = this.d;
        if (i == k39Var.x || i == k39Var.M || i == k39Var.V || i == k39Var.R) {
            return 0;
        }
        if (i == k39Var.H || i == k39Var.I || i == k39Var.K || i == k39Var.J || i == k39Var.S || i == k39Var.T || i == k39Var.Y) {
            return 1;
        }
        if (i == k39Var.P || i == k39Var.X || i == k39Var.L || i == k39Var.U) {
            return 2;
        }
        if (i == k39Var.W) {
            return 3;
        }
        if (i == k39Var.N || i == k39Var.O) {
            return 4;
        }
        if (i == k39Var.y) {
            return 5;
        }
        if (i == k39Var.E || i == k39Var.Z) {
            return 6;
        }
        return (i == k39Var.F || i == k39Var.G || i == k39Var.Q) ? 7 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        k39 k39Var = this.d;
        iwb iwbVar = k39Var.e;
        long j = k39Var.h;
        long j2 = k39Var.f;
        int i8 = ig9Var.f;
        View view = ig9Var.a;
        switch (i8) {
            case 0:
                zk5 zk5Var = (zk5) view;
                if (i != k39Var.x) {
                    if (i != k39Var.M) {
                        if (i != k39Var.V) {
                            if (i == k39Var.R) {
                                zk5Var.setText(kh6.M0(2131742864, null));
                                break;
                            }
                        } else {
                            zk5Var.setText(kh6.M0(2131747570, null));
                            break;
                        }
                    } else {
                        zk5Var.setText(kh6.M0(2131746305, null));
                        break;
                    }
                } else {
                    zk5Var.setText(kh6.M0(2131750428, null));
                    break;
                }
                break;
            case 1:
                evb evbVar = (evb) view;
                String p = cx7.p(j2, j, false);
                i2 = ((e) k39Var).currentAccount;
                SharedPreferences sharedPreferences = xi7.s1(i2).Z3;
                if (i != k39Var.Y) {
                    lxb.X(evbVar.getTextView(), nwb.G6, iwbVar);
                    if (i != k39Var.H) {
                        if (i != k39Var.S) {
                            if (i != k39Var.I) {
                                if (i != k39Var.K) {
                                    if (i != k39Var.J) {
                                        if (i == k39Var.T) {
                                            int g = j07.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            evbVar.c(kh6.M0(2131743202, null), kh6.M0(2131748458, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        evbVar.c(kh6.M0(2131743202, null), kh6.M0(2131743200, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    evbVar.c(kh6.M0(2131743202, null), kh6.M0(2131745030, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                evbVar.c(kh6.M0(2131743202, null), kh6.M0(2131743201, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = j07.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = j07.g("smart_delay_", p, sharedPreferences, dv7.J2);
                                        if (g2 != 0) {
                                            evbVar.c(kh6.M0(2131744964, null), kh6.a0("SmartNotificationsInfo", null, 2131744962, Integer.valueOf(g2), kh6.G(g3 / 60, "Minutes", new Object[0])), false, k39Var.K != -1);
                                            break;
                                        } else {
                                            evbVar.c(kh6.M0(2131744964, null), kh6.M0(2131744963, null), false, k39Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = j07.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747547, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747548, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747546, null), false, false);
                                                break;
                                            }
                                        } else {
                                            evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747545, null), false, false);
                                            break;
                                        }
                                    } else {
                                        evbVar.c(kh6.M0(2131747572, null), kh6.M0(2131747549, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = j07.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = kh6.M0(2131743202, null);
                                                String M03 = kh6.M0(2131748458, null);
                                                if (k39Var.J == -1 && k39Var.K == -1) {
                                                    r11 = false;
                                                }
                                                evbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = kh6.M0(2131743202, null);
                                            String M05 = kh6.M0(2131743200, null);
                                            if (k39Var.J == -1 && k39Var.K == -1) {
                                                r11 = false;
                                            }
                                            evbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = kh6.M0(2131743202, null);
                                        String M07 = kh6.M0(2131745030, null);
                                        if (k39Var.J == -1 && k39Var.K == -1) {
                                            r11 = false;
                                        }
                                        evbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = kh6.M0(2131743202, null);
                                    String M09 = kh6.M0(2131743201, null);
                                    if (k39Var.J == -1 && k39Var.K == -1) {
                                        r11 = false;
                                    }
                                    evbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(k10.i("ringtone_", p), kh6.M0(2131751557, null));
                            if (string.equals("NoSound")) {
                                string = kh6.M0(2131747821, null);
                            }
                            evbVar.c(kh6.M0(2131742826, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(k10.i("sound_", p), kh6.M0(2131744944, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = k39Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? kh6.M0(2131751637, null) : ux7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = kh6.M0(2131747821, null);
                        } else if (string2.equals("Default")) {
                            string2 = kh6.M0(2131744944, null);
                        }
                        evbVar.c(kh6.M0(2131744947, null), string2, false, true);
                        break;
                    }
                } else {
                    evbVar.b(kh6.M0(2131745767, null), false);
                    lxb.X(evbVar.getTextView(), nwb.q7, iwbVar);
                    break;
                }
                break;
            case 2:
                wtb wtbVar = (wtb) view;
                wtbVar.setFixedSize(0);
                if (i != k39Var.P) {
                    if (i != k39Var.X) {
                        if (i != k39Var.L) {
                            if (i == k39Var.U) {
                                wtbVar.setText(kh6.M0(2131742829, null));
                                break;
                            }
                        } else if (k39Var.K != -1) {
                            wtbVar.setText(kh6.M0(2131746537, null));
                            break;
                        } else {
                            wtbVar.setText("");
                            break;
                        }
                    } else {
                        wtbVar.setText(kh6.M0(2131747568, null));
                        break;
                    }
                } else {
                    wtbVar.setText(kh6.M0(2131746304, null));
                    break;
                }
                break;
            case 3:
                mtb mtbVar = (mtb) view;
                String p2 = cx7.p(j2, j, false);
                i3 = ((e) k39Var).currentAccount;
                SharedPreferences sharedPreferences2 = xi7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? j07.g("color_", p2, sharedPreferences2, -16776961) : gi3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (mtb.f[i9] == g6) {
                            g6 = mtb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                mtbVar.b(g6, kh6.M0(2131747569, null), false);
                break;
            case 4:
                pa9 pa9Var = (pa9) view;
                i4 = ((e) k39Var).currentAccount;
                SharedPreferences sharedPreferences3 = xi7.s1(i4).Z3;
                int g7 = j07.g("popup_", cx7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(gi3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != k39Var.N) {
                    if (i == k39Var.O) {
                        pa9Var.c(kh6.M0(2131746766, null), g7 == 2, false);
                        pa9Var.setTag(2);
                        break;
                    }
                } else {
                    pa9Var.c(kh6.M0(2131746765, null), g7 == 1, true);
                    pa9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                jjc jjcVar = (jjc) view;
                if (gi3.D(j2)) {
                    i6 = ((e) k39Var).currentAccount;
                    M0 = xi7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) k39Var).currentAccount;
                    M0 = xi7.s1(i5).M0(Long.valueOf(-j2));
                }
                jjcVar.a(null, M0);
                break;
            case 6:
                ska skaVar = (ska) view;
                boolean z = i > 0;
                r11 = i < k39Var.a0 - 1;
                if (skaVar.c != z || skaVar.d != r11) {
                    skaVar.c = z;
                    skaVar.d = r11;
                    int i10 = skaVar.b;
                    if (i10 != 0) {
                        skaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        skaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                ktb ktbVar = (ktb) view;
                i7 = ((e) k39Var).currentAccount;
                SharedPreferences sharedPreferences4 = xi7.s1(i7).Z3;
                if (i != k39Var.F) {
                    if (i != k39Var.G) {
                        if (i == k39Var.Q) {
                            String i11 = k10.i("stories_", cx7.p(j2, j, false));
                            if (k39Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            ktbVar.f(kh6.M0(2131744334, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = cx7.p(j2, j, false);
                        ktbVar.f(kh6.M0(2131748272, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    ktbVar.f(kh6.M0(2131747590, null), k39Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View zk5Var;
        iwb iwbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                zk5Var = new zk5(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 1:
                zk5Var = new evb(0, iwbVar, context);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 2:
                zk5Var = new wtb(context, iwbVar);
                break;
            case 3:
                zk5Var = new mtb(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 4:
                zk5Var = new pa9(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 5:
                zk5Var = new jjc(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
            case 6:
                zk5Var = new ska(context, (op9) null);
                break;
            default:
                zk5Var = new ktb(context, iwbVar);
                lxb.h(nwb.d6, iwbVar, zk5Var);
                break;
        }
        return j07.h(zk5Var, zk5Var, -1, -2);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        int i = ig9Var.f;
        View view = ig9Var.a;
        k39 k39Var = this.d;
        if (i == 0) {
            ((zk5) view).a(null, k39Var.r);
            return;
        }
        if (i == 1) {
            evb evbVar = (evb) view;
            if (ig9Var.b() == k39Var.Y) {
                evbVar.a(null, true);
                return;
            } else {
                evbVar.a(null, k39Var.r);
                return;
            }
        }
        if (i == 2) {
            ((wtb) view).c(null, k39Var.r);
            return;
        }
        if (i == 3) {
            ((mtb) view).a(null, k39Var.r);
            return;
        }
        if (i == 4) {
            ((pa9) view).b(null, k39Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        ktb ktbVar = (ktb) view;
        if (ig9Var.b() == k39Var.G) {
            ktbVar.e(null, k39Var.r);
        } else if (ig9Var.b() == k39Var.Q) {
            ktbVar.e(null, k39Var.r);
        } else {
            ktbVar.e(null, true);
        }
    }
}
