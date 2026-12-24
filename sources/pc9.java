// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pc9 extends to9 {
    public final Context c;
    public final /* synthetic */ rc9 d;

    public pc9(rc9 rc9Var, Context context) {
        this.d = rc9Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int b = vp9Var.b();
        rc9 rc9Var = this.d;
        if (b == rc9Var.J) {
            return rc9Var.r;
        }
        if (vp9Var.b() == rc9Var.b0) {
            return true;
        }
        switch (vp9Var.f) {
        }
        return rc9Var.r;
    }

    @Override // zo9
    public final int b() {
        return this.d.d0;
    }

    @Override // zo9
    public final int d(int i) {
        rc9 rc9Var = this.d;
        if (i == rc9Var.x || i == rc9Var.P || i == rc9Var.Y || i == rc9Var.U) {
            return 0;
        }
        if (i == rc9Var.K || i == rc9Var.L || i == rc9Var.N || i == rc9Var.M || i == rc9Var.V || i == rc9Var.W || i == rc9Var.b0) {
            return 1;
        }
        if (i == rc9Var.S || i == rc9Var.a0 || i == rc9Var.O || i == rc9Var.X) {
            return 2;
        }
        if (i == rc9Var.Z) {
            return 3;
        }
        if (i == rc9Var.Q || i == rc9Var.R) {
            return 4;
        }
        if (i == rc9Var.y) {
            return 5;
        }
        if (i == rc9Var.H || i == rc9Var.c0) {
            return 6;
        }
        return (i == rc9Var.I || i == rc9Var.J || i == rc9Var.T) ? 7 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject N0;
        int i6;
        int i7;
        rc9 rc9Var = this.d;
        h8c h8cVar = rc9Var.e;
        long j = rc9Var.h;
        long j2 = rc9Var.f;
        int i8 = vp9Var.f;
        View view = vp9Var.a;
        switch (i8) {
            case 0:
                xr5 xr5Var = (xr5) view;
                if (i != rc9Var.x) {
                    if (i != rc9Var.P) {
                        if (i != rc9Var.Y) {
                            if (i == rc9Var.U) {
                                xr5Var.setText(xo6.M0(2131742721, null));
                                break;
                            }
                        } else {
                            xr5Var.setText(xo6.M0(2131747466, null));
                            break;
                        }
                    } else {
                        xr5Var.setText(xo6.M0(2131746200, null));
                        break;
                    }
                } else {
                    xr5Var.setText(xo6.M0(2131750355, null));
                    break;
                }
                break;
            case 1:
                b7c b7cVar = (b7c) view;
                String p = h58.p(j2, j, false);
                i2 = ((e) rc9Var).currentAccount;
                SharedPreferences sharedPreferences = pq7.v1(i2).c4;
                if (i != rc9Var.b0) {
                    n9c.X(b7cVar.getTextView(), l8c.A6, h8cVar);
                    if (i != rc9Var.K) {
                        if (i != rc9Var.V) {
                            if (i != rc9Var.L) {
                                if (i != rc9Var.N) {
                                    if (i != rc9Var.M) {
                                        if (i == rc9Var.W) {
                                            int f = yz6.f("calls_vibrate_", p, sharedPreferences, 0);
                                            if (f != 0 && f != 4) {
                                                if (f != 1) {
                                                    if (f != 2) {
                                                        if (f == 3) {
                                                            b7cVar.c(xo6.M0(2131743060, null), xo6.M0(2131748359, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        b7cVar.c(xo6.M0(2131743060, null), xo6.M0(2131743058, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    b7cVar.c(xo6.M0(2131743060, null), xo6.M0(2131744919, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                b7cVar.c(xo6.M0(2131743060, null), xo6.M0(2131743059, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int f2 = yz6.f("smart_max_count_", p, sharedPreferences, 2);
                                        int f3 = yz6.f("smart_delay_", p, sharedPreferences, j38.J2);
                                        if (f2 != 0) {
                                            b7cVar.c(xo6.M0(2131744824, null), xo6.a0("SmartNotificationsInfo", null, 2131744822, Integer.valueOf(f2), xo6.G(f3 / 60, "Minutes", new Object[0])), false, rc9Var.N != -1);
                                            break;
                                        } else {
                                            b7cVar.c(xo6.M0(2131744824, null), xo6.M0(2131744823, null), false, rc9Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int f4 = yz6.f("priority_", p, sharedPreferences, 3);
                                    if (f4 != 0) {
                                        if (f4 != 1 && f4 != 2) {
                                            if (f4 != 3) {
                                                if (f4 != 4) {
                                                    if (f4 == 5) {
                                                        b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747443, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747444, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747442, null), false, false);
                                                break;
                                            }
                                        } else {
                                            b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747441, null), false, false);
                                            break;
                                        }
                                    } else {
                                        b7cVar.c(xo6.M0(2131747468, null), xo6.M0(2131747445, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int f5 = yz6.f("vibrate_", p, sharedPreferences, 0);
                                if (f5 != 0 && f5 != 4) {
                                    if (f5 != 1) {
                                        if (f5 != 2) {
                                            if (f5 == 3) {
                                                String M0 = xo6.M0(2131743060, null);
                                                String M02 = xo6.M0(2131748359, null);
                                                if (rc9Var.M == -1 && rc9Var.N == -1) {
                                                    r11 = false;
                                                }
                                                b7cVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = xo6.M0(2131743060, null);
                                            String M04 = xo6.M0(2131743058, null);
                                            if (rc9Var.M == -1 && rc9Var.N == -1) {
                                                r11 = false;
                                            }
                                            b7cVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = xo6.M0(2131743060, null);
                                        String M06 = xo6.M0(2131744919, null);
                                        if (rc9Var.M == -1 && rc9Var.N == -1) {
                                            r11 = false;
                                        }
                                        b7cVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = xo6.M0(2131743060, null);
                                    String M08 = xo6.M0(2131743059, null);
                                    if (rc9Var.M == -1 && rc9Var.N == -1) {
                                        r11 = false;
                                    }
                                    b7cVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(y50.i("ringtone_", p), xo6.M0(2131751522, null));
                            if (string.equals("NoSound")) {
                                string = xo6.M0(2131747717, null);
                            }
                            b7cVar.c(xo6.M0(2131742683, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(y50.i("sound_", p), xo6.M0(2131744804, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = rc9Var.getMediaDataController().D0.c(j3);
                            string2 = c == null ? xo6.M0(2131751602, null) : a68.n0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = xo6.M0(2131747717, null);
                        } else if (string2.equals("Default")) {
                            string2 = xo6.M0(2131744804, null);
                        }
                        b7cVar.c(xo6.M0(2131744807, null), string2, false, true);
                        break;
                    }
                } else {
                    b7cVar.b(xo6.M0(2131745662, null), false);
                    n9c.X(b7cVar.getTextView(), l8c.k7, h8cVar);
                    break;
                }
                break;
            case 2:
                s5c s5cVar = (s5c) view;
                s5cVar.setFixedSize(0);
                if (i != rc9Var.S) {
                    if (i != rc9Var.a0) {
                        if (i != rc9Var.O) {
                            if (i == rc9Var.X) {
                                s5cVar.setText(xo6.M0(2131742686, null));
                                break;
                            }
                        } else if (rc9Var.N != -1) {
                            s5cVar.setText(xo6.M0(2131746432, null));
                            break;
                        } else {
                            s5cVar.setText("");
                            break;
                        }
                    } else {
                        s5cVar.setText(xo6.M0(2131747464, null));
                        break;
                    }
                } else {
                    s5cVar.setText(xo6.M0(2131746199, null));
                    break;
                }
                break;
            case 3:
                i5c i5cVar = (i5c) view;
                String p2 = h58.p(j2, j, false);
                i3 = ((e) rc9Var).currentAccount;
                SharedPreferences sharedPreferences2 = pq7.v1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int f6 = sharedPreferences2.contains(sb.toString()) ? yz6.f("color_", p2, sharedPreferences2, -16776961) : km3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (i5c.f[i9] == f6) {
                            f6 = i5c.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                i5cVar.b(f6, xo6.M0(2131747465, null), false);
                break;
            case 4:
                ck9 ck9Var = (ck9) view;
                i4 = ((e) rc9Var).currentAccount;
                SharedPreferences sharedPreferences3 = pq7.v1(i4).c4;
                int f7 = yz6.f("popup_", h58.p(j2, j, false), sharedPreferences3, 0);
                if (f7 == 0) {
                    f7 = sharedPreferences3.getInt(km3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != rc9Var.Q) {
                    if (i == rc9Var.R) {
                        ck9Var.c(xo6.M0(2131746661, null), f7 == 2, false);
                        ck9Var.setTag(2);
                        break;
                    }
                } else {
                    ck9Var.c(xo6.M0(2131746660, null), f7 == 1, true);
                    ck9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                dwc dwcVar = (dwc) view;
                if (km3.D(j2)) {
                    i6 = ((e) rc9Var).currentAccount;
                    N0 = pq7.v1(i6).a2(Long.valueOf(j2));
                } else {
                    i5 = ((e) rc9Var).currentAccount;
                    N0 = pq7.v1(i5).N0(Long.valueOf(-j2));
                }
                dwcVar.a(null, N0);
                break;
            case 6:
                qva qvaVar = (qva) view;
                boolean z = i > 0;
                r11 = i < rc9Var.d0 - 1;
                if (qvaVar.c != z || qvaVar.d != r11) {
                    qvaVar.c = z;
                    qvaVar.d = r11;
                    int i10 = qvaVar.b;
                    if (i10 != 0) {
                        qvaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        qvaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                g5c g5cVar = (g5c) view;
                i7 = ((e) rc9Var).currentAccount;
                SharedPreferences sharedPreferences4 = pq7.v1(i7).c4;
                if (i != rc9Var.I) {
                    if (i != rc9Var.J) {
                        if (i == rc9Var.T) {
                            String i11 = y50.i("stories_", h58.p(j2, j, false));
                            if (rc9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            g5cVar.f(xo6.M0(2131744194, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = h58.p(j2, j, false);
                        g5cVar.f(xo6.M0(2131748173, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    g5cVar.f(xo6.M0(2131747486, null), rc9Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View xr5Var;
        h8c h8cVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                xr5Var = new xr5(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 1:
                xr5Var = new b7c(0, h8cVar, context);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 2:
                xr5Var = new s5c(context, h8cVar);
                break;
            case 3:
                xr5Var = new i5c(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 4:
                xr5Var = new ck9(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 5:
                xr5Var = new dwc(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
            case 6:
                xr5Var = new qva(context, (dg9) null);
                break;
            default:
                xr5Var = new g5c(context, h8cVar);
                n9c.h(l8c.X5, h8cVar, xr5Var);
                break;
        }
        return yz6.g(xr5Var, xr5Var, -1, -2);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        int i = vp9Var.f;
        View view = vp9Var.a;
        rc9 rc9Var = this.d;
        if (i == 0) {
            ((xr5) view).a(null, rc9Var.r);
            return;
        }
        if (i == 1) {
            b7c b7cVar = (b7c) view;
            if (vp9Var.b() == rc9Var.b0) {
                b7cVar.a(null, true);
                return;
            } else {
                b7cVar.a(null, rc9Var.r);
                return;
            }
        }
        if (i == 2) {
            ((s5c) view).c(null, rc9Var.r);
            return;
        }
        if (i == 3) {
            ((i5c) view).a(null, rc9Var.r);
            return;
        }
        if (i == 4) {
            ((ck9) view).b(null, rc9Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        g5c g5cVar = (g5c) view;
        if (vp9Var.b() == rc9Var.J) {
            g5cVar.e(null, rc9Var.r);
        } else if (vp9Var.b() == rc9Var.T) {
            g5cVar.e(null, rc9Var.r);
        } else {
            g5cVar.e(null, true);
        }
    }
}
