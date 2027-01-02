// default package

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aaa extends z79 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public aaa(Context context) {
        this.c = (byte) 5;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ag3 ag3Var = new ag3();
        ag3Var.a = md6.M0(2131743522, null);
        ag3Var.b = md6.M0(2131743514, null);
        ag3Var.c = (byte) 0;
        ag3Var.d = (byte) 0;
        ag3Var.e = true;
        ag3Var.f = false;
        ag3Var.g = (byte) 0;
        ag3Var.h = currentTimeMillis;
        ag3Var.i = false;
        ag3Var.j = false;
        ag3Var.k = 2;
        arrayList.add(ag3Var);
        ag3 ag3Var2 = new ag3();
        ag3Var2.a = md6.M0(2131743521, null);
        ag3Var2.b = md6.M0(2131743513, null);
        ag3Var2.c = (byte) 1;
        ag3Var2.d = (byte) 2;
        ag3Var2.e = false;
        ag3Var2.f = false;
        ag3Var2.g = (byte) 0;
        ag3Var2.h = currentTimeMillis - 3600;
        ag3Var2.i = false;
        ag3Var2.j = false;
        ag3Var2.k = -1;
        arrayList.add(ag3Var2);
        ag3 ag3Var3 = new ag3();
        ag3Var3.a = md6.M0(2131743520, null);
        ag3Var3.b = md6.M0(2131743512, null);
        ag3Var3.c = (byte) 2;
        ag3Var3.d = (byte) 3;
        ag3Var3.e = false;
        ag3Var3.f = true;
        ag3Var3.g = (byte) 0;
        ag3Var3.h = currentTimeMillis - 7200;
        ag3Var3.i = false;
        ag3Var3.j = true;
        ag3Var3.k = -1;
        arrayList.add(ag3Var3);
        ag3 ag3Var4 = new ag3();
        ag3Var4.a = md6.M0(2131743519, null);
        ag3Var4.b = md6.M0(2131743511, null);
        ag3Var4.c = (byte) 3;
        ag3Var4.d = (byte) 0;
        ag3Var4.e = false;
        ag3Var4.f = false;
        ag3Var4.g = (byte) 2;
        ag3Var4.h = currentTimeMillis - 10800;
        ag3Var4.i = false;
        ag3Var4.j = false;
        ag3Var4.k = -1;
        arrayList.add(ag3Var4);
        ag3 ag3Var5 = new ag3();
        ag3Var5.a = md6.M0(2131743518, null);
        ag3Var5.b = md6.M0(2131743510, null);
        ag3Var5.c = (byte) 4;
        ag3Var5.d = (byte) 0;
        ag3Var5.e = false;
        ag3Var5.f = false;
        ag3Var5.g = (byte) 1;
        ag3Var5.h = currentTimeMillis - 14400;
        ag3Var5.i = false;
        ag3Var5.j = false;
        ag3Var5.k = 2;
        arrayList.add(ag3Var5);
        ag3 ag3Var6 = new ag3();
        ag3Var6.a = md6.M0(2131743517, null);
        ag3Var6.b = md6.M0(2131743509, null);
        ag3Var6.c = (byte) 5;
        ag3Var6.d = (byte) 0;
        ag3Var6.e = false;
        ag3Var6.f = false;
        ag3Var6.g = (byte) 0;
        ag3Var6.h = currentTimeMillis - 18000;
        ag3Var6.i = false;
        ag3Var6.j = false;
        ag3Var6.k = -1;
        arrayList.add(ag3Var6);
        ag3 ag3Var7 = new ag3();
        ag3Var7.a = md6.M0(2131743516, null);
        ag3Var7.b = md6.M0(2131743508, null);
        ag3Var7.c = (byte) 6;
        ag3Var7.d = (byte) 0;
        ag3Var7.e = false;
        ag3Var7.f = false;
        ag3Var7.g = (byte) 0;
        ag3Var7.h = currentTimeMillis - 21600;
        ag3Var7.i = true;
        ag3Var7.j = false;
        ag3Var7.k = -1;
        arrayList.add(ag3Var7);
        ag3 ag3Var8 = new ag3();
        ag3Var8.a = md6.M0(2131743515, null);
        ag3Var8.b = md6.M0(2131743507, null);
        ag3Var8.c = (byte) 0;
        ag3Var8.d = (byte) 0;
        ag3Var8.e = false;
        ag3Var8.f = false;
        ag3Var8.g = (byte) 0;
        ag3Var8.h = currentTimeMillis - 25200;
        ag3Var8.i = true;
        ag3Var8.j = false;
        ag3Var8.k = -1;
        arrayList.add(ag3Var8);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i;
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = z89Var.b();
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i = sessionsActivity.terminateAllSessionsRow;
                if (b2 != i && ((b2 < sessionsActivity.N || b2 >= sessionsActivity.O) && ((b2 < sessionsActivity.P || b2 >= sessionsActivity.Q) && ((b2 < sessionsActivity.J || b2 >= sessionsActivity.K) && b2 != sessionsActivity.y)))) {
                    i2 = sessionsActivity.ttlRow;
                    if (b2 != i2) {
                    }
                }
                break;
            case 1:
                pga[] pgaVarArr = ((yga) obj).i1;
                if (pgaVarArr[5].a.size() != 0 || pgaVarArr[5].g) {
                    break;
                }
                break;
            case 2:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                if (z89Var.f != 1) {
                    break;
                }
                break;
            case 6:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 7:
                break;
            default:
                if (z89Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // d89
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((SessionsActivity) obj).V;
            case 1:
                pga[] pgaVarArr = ((yga) obj).i1;
                if (pgaVarArr[5].a.size() != 0 || pgaVarArr[5].g) {
                    return pgaVarArr[5].a.size();
                }
                return 1;
            case 2:
                return df6.g() + 1;
            case 3:
                return ((j2b) obj).c.size();
            case 4:
                ArrayList arrayList = ((tcb) this.d).x;
                if (arrayList != null) {
                    return arrayList.size();
                }
                return 0;
            case 5:
                return ((ArrayList) obj).size();
            case 6:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
                    return 0;
                }
                return twoStepVerificationActivity.Z;
            case 7:
                return ((rrf) obj).h.size();
            default:
                return ((WallpapersListActivity) obj).a;
        }
    }

    @Override // d89
    public final long c(int i) {
        int i2;
        int i3;
        int hash;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i2 = sessionsActivity.terminateAllSessionsRow;
                if (i == i2) {
                    hash = Objects.hash(0, 0);
                } else if (i == sessionsActivity.H) {
                    hash = Objects.hash(0, 1);
                } else if (i == sessionsActivity.R) {
                    hash = Objects.hash(0, 2);
                } else if (i == sessionsActivity.L) {
                    hash = Objects.hash(0, 3);
                } else if (i == sessionsActivity.U) {
                    hash = Objects.hash(0, 4);
                } else if (i == sessionsActivity.X) {
                    hash = Objects.hash(0, 5);
                } else if (i == sessionsActivity.S) {
                    hash = Objects.hash(0, 6);
                } else if (i == sessionsActivity.x) {
                    hash = Objects.hash(0, 7);
                } else if (i == sessionsActivity.M) {
                    hash = Objects.hash(0, 8);
                } else if (i == sessionsActivity.I) {
                    hash = Objects.hash(0, 9);
                } else if (i == sessionsActivity.W) {
                    hash = Objects.hash(0, 10);
                } else if (i == sessionsActivity.y) {
                    hash = Objects.hash(0, 11);
                } else {
                    int i4 = sessionsActivity.N;
                    if (i < i4 || i >= sessionsActivity.O) {
                        int i5 = sessionsActivity.P;
                        if (i < i5 || i >= sessionsActivity.Q) {
                            int i6 = sessionsActivity.J;
                            if (i >= i6 && i < sessionsActivity.K) {
                                TLObject tLObject = (TLObject) sessionsActivity.e.get(i - i6);
                                if (tLObject instanceof qfb) {
                                    hash = Objects.hash(2, Long.valueOf(((qfb) tLObject).hash));
                                } else {
                                    if (tLObject instanceof rcd) {
                                        hash = Objects.hash(2, Long.valueOf(((rcd) tLObject).hash));
                                    }
                                    hash = Objects.hash(0, -1);
                                }
                            } else if (i == sessionsActivity.T) {
                                hash = Objects.hash(0, 12);
                            } else {
                                i3 = sessionsActivity.ttlRow;
                                if (i == i3) {
                                    hash = Objects.hash(0, 13);
                                }
                                hash = Objects.hash(0, -1);
                            }
                        } else {
                            hash = Objects.hash(3, Long.valueOf(((npb) sessionsActivity.f.get(i - i5)).bot_id));
                        }
                    } else {
                        TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i4);
                        if (tLObject2 instanceof qfb) {
                            hash = Objects.hash(1, Long.valueOf(((qfb) tLObject2).hash));
                        } else {
                            if (tLObject2 instanceof rcd) {
                                hash = Objects.hash(1, Long.valueOf(((rcd) tLObject2).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    }
                }
                return hash;
            case 1:
                return i;
            case 4:
                if (((tcb) this.d).x == null) {
                    return 0L;
                }
                return ((qt6) r9.get(i)).a.hashCode();
            case 7:
                return ((orf) ((rrf) obj).h.get(i)).a;
            default:
                return super.c(i);
        }
    }

    @Override // d89
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i2 = sessionsActivity.terminateAllSessionsRow;
                if (i != i2) {
                    if (i == sessionsActivity.H || i == sessionsActivity.R || i == sessionsActivity.L || i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                        return 1;
                    }
                    if (i == sessionsActivity.x || i == sessionsActivity.M || i == sessionsActivity.I || i == sessionsActivity.W) {
                        return 2;
                    }
                    if (i == sessionsActivity.y || ((i >= sessionsActivity.N && i < sessionsActivity.O) || ((i >= sessionsActivity.P && i < sessionsActivity.Q) || (i >= sessionsActivity.J && i < sessionsActivity.K)))) {
                        return 4;
                    }
                    if (i == sessionsActivity.T) {
                        return 5;
                    }
                    i3 = sessionsActivity.ttlRow;
                    if (i == i3) {
                        return 6;
                    }
                }
                return 0;
            case 1:
                pga[] pgaVarArr = ((yga) obj).i1;
                return (pgaVarArr[5].a.size() != 0 || pgaVarArr[5].g) ? 12 : 11;
            case 2:
                return i != 0 ? 0 : 1;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 6:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == twoStepVerificationActivity.O || i == twoStepVerificationActivity.R || i == twoStepVerificationActivity.Y) {
                    return 1;
                }
                if (i == twoStepVerificationActivity.S) {
                    return 2;
                }
                if (i == twoStepVerificationActivity.U) {
                    return 3;
                }
                return i != twoStepVerificationActivity.V ? 0 : 4;
            case 7:
                return 0;
            case 8:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                i4 = wallpapersListActivity.uploadImageRow;
                if (i == i4 || i == wallpapersListActivity.h || i == wallpapersListActivity.b || i == wallpapersListActivity.e) {
                    return 0;
                }
                return (i == wallpapersListActivity.f || i == wallpapersListActivity.n) ? 3 : 2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0158, code lost:
    
        if (((int) (r3.h * 100.0f)) == ((int) (r13.Y * 100.0f))) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x012e, code lost:
    
        if (r3.f == r13.X) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x013c, code lost:
    
        if (r3.a == null) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0161  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        int i2;
        n57 n57Var;
        dsb I0;
        TextView textView;
        int i3;
        int i4;
        qrf qrfVar;
        int i5;
        long j;
        Object obj;
        mbd mbdVar;
        String str;
        sja sjaVar;
        nbd nbdVar;
        switch (this.c) {
            case 0:
                int i6 = z89Var.f;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 5) {
                                View view = z89Var.a;
                                if (i6 != 6) {
                                    l8a l8aVar = (l8a) view;
                                    SessionsActivity sessionsActivity = (SessionsActivity) this.e;
                                    if (i == sessionsActivity.y) {
                                        qfb qfbVar = sessionsActivity.h;
                                        if (qfbVar == null) {
                                            qfbVar = new qfb();
                                            qfbVar.flags = 1;
                                            qfbVar.current = true;
                                            qfbVar.platform = "Android";
                                            qfbVar.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                                            StringBuilder sb = new StringBuilder("SDK ");
                                            sb.append(Build.VERSION.SDK_INT);
                                            qfbVar.system_version = sb.toString();
                                            qfbVar.app_name = "Telegram Android";
                                            qfbVar.app_version = "";
                                            try {
                                                PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                                                qfbVar.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                                                boolean z = i21.a;
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(qfbVar.app_version);
                                                sb2.append(" beta");
                                                qfbVar.app_version = sb2.toString();
                                            } catch (Exception e) {
                                                xc4.g(e, true);
                                            }
                                            qfbVar.country = "";
                                            qfbVar.region = "";
                                            qfbVar.ip = "";
                                        }
                                        l8aVar.c(qfbVar, (((SessionsActivity) this.e).d.isEmpty() && ((SessionsActivity) this.e).e.isEmpty() && ((SessionsActivity) this.e).T == -1) ? false : true);
                                        break;
                                    } else {
                                        int i7 = sessionsActivity.N;
                                        if (i >= i7 && i < sessionsActivity.O) {
                                            l8aVar.c((TLObject) sessionsActivity.d.get(i - i7), i != ((SessionsActivity) this.e).O - 1);
                                            break;
                                        } else {
                                            int i8 = sessionsActivity.P;
                                            if (i >= i8 && i < sessionsActivity.Q) {
                                                int i9 = i - i8;
                                                ArrayList arrayList = sessionsActivity.f;
                                                if (arrayList != null && i9 >= 0 && i9 < arrayList.size()) {
                                                    TLObject tLObject = (npb) ((SessionsActivity) this.e).f.get(i9);
                                                    SessionsActivity sessionsActivity2 = (SessionsActivity) this.e;
                                                    if (i != sessionsActivity2.Q - 1 && i != sessionsActivity2.O - 1) {
                                                        r5 = true;
                                                    }
                                                    l8aVar.c(tLObject, r5);
                                                    break;
                                                }
                                            } else {
                                                int i10 = sessionsActivity.J;
                                                if (i >= i10 && i < sessionsActivity.K) {
                                                    l8aVar.c((TLObject) sessionsActivity.e.get(i - i10), i != ((SessionsActivity) this.e).K - 1);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    tte tteVar = (tte) view;
                                    int i11 = ((SessionsActivity) this.e).s;
                                    tteVar.c(md6.M0(2131748914, null), (i11 <= 30 || i11 > 183) ? i11 == 365 ? md6.G(i11 / 365, "Years", new Object[0]) : md6.G(i11 / 7, "Weeks", new Object[0]) : md6.G(i11 / 30, "Months", new Object[0]), true, false);
                                    break;
                                }
                            }
                        } else {
                            bh5 bh5Var = (bh5) z89Var.a;
                            SessionsActivity sessionsActivity3 = (SessionsActivity) this.e;
                            if (i == sessionsActivity3.x) {
                                bh5Var.setText(md6.M0(2131751616, null));
                                break;
                            } else if (i == sessionsActivity3.M) {
                                if (sessionsActivity3.w) {
                                    bh5Var.setText(md6.M0(2131747295, null));
                                    break;
                                } else {
                                    bh5Var.setText(md6.M0(2131747298, null));
                                    break;
                                }
                            } else if (i == sessionsActivity3.I) {
                                bh5Var.setText(md6.M0(2131748345, null));
                                break;
                            } else if (i == sessionsActivity3.W) {
                                bh5Var.setText(md6.M0(2131743557, null));
                                break;
                            }
                        }
                    } else {
                        mse mseVar = (mse) z89Var.a;
                        mseVar.setFixedSize(0);
                        SessionsActivity sessionsActivity4 = (SessionsActivity) this.e;
                        if (i == sessionsActivity4.H) {
                            if (sessionsActivity4.w) {
                                mseVar.setText(md6.M0(2131751996, null));
                                break;
                            } else {
                                mseVar.setText(md6.M0(2131751997, null));
                                break;
                            }
                        } else if (i == sessionsActivity4.R) {
                            if (sessionsActivity4.w) {
                                mseVar.setText(md6.M0(2131743554, null));
                                break;
                            } else if (sessionsActivity4.d.isEmpty()) {
                                mseVar.setText("");
                                break;
                            } else {
                                mseVar.setText(md6.M0(2131745077, null));
                                break;
                            }
                        } else if (i == sessionsActivity4.L) {
                            mseVar.setText(md6.M0(2131748344, null));
                            break;
                        } else if (i == sessionsActivity4.U || i == sessionsActivity4.X || i == sessionsActivity4.S) {
                            mseVar.setText("");
                            mseVar.setFixedSize(12);
                            break;
                        }
                    }
                } else {
                    wre wreVar = (wre) z89Var.a;
                    i2 = ((SessionsActivity) this.e).terminateAllSessionsRow;
                    if (i == i2) {
                        int i12 = eve.j7;
                        wreVar.g(i12, i12);
                        wreVar.setTag(Integer.valueOf(i12));
                        if (((SessionsActivity) this.e).w) {
                            wreVar.o(R.drawable.msg_block2, md6.M0(2131743558, null), false);
                            break;
                        } else {
                            wreVar.o(R.drawable.msg_block2, md6.M0(2131743559, null), false);
                            break;
                        }
                    } else if (i == ((SessionsActivity) this.e).T) {
                        int i13 = eve.k6;
                        wreVar.g(i13, i13);
                        wreVar.setTag(Integer.valueOf(i13));
                        wreVar.o(R.drawable.msg_qrcode, md6.M0(2131753848, null), !((SessionsActivity) this.e).d.isEmpty());
                        break;
                    }
                }
                break;
            case 1:
                yga ygaVar = (yga) this.e;
                if (z89Var.f == 12 && (I0 = (n57Var = (n57) ygaVar.i1[5].a.get(i)).I0()) != null) {
                    View view2 = z89Var.a;
                    if (view2 instanceof ew2) {
                        ew2 ew2Var = (ew2) view2;
                        ew2Var.d(n57Var.k.date, I0, n57Var);
                        if (ygaVar.r1) {
                            ew2Var.c(ygaVar.S0[(n57.E0(n57Var.k) > ygaVar.c1 ? 1 : (n57.E0(n57Var.k) == ygaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(n57Var.j1()) >= 0, !ygaVar.U0);
                            break;
                        } else {
                            ew2Var.c(false, !ygaVar.U0);
                            break;
                        }
                    }
                }
                break;
            case 2:
                wha whaVar = (wha) this.e;
                int i14 = z89Var.f;
                if (i14 == 0) {
                    ((sha) z89Var.a).setDialog(wha.z0(i - 1));
                    break;
                } else if (i14 == 1 && (textView = whaVar.n1) != null) {
                    textView.setText(md6.a0("SharingLiveLocationTitle", null, 2131744915, md6.G(df6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 3:
                rt rtVar = (rt) z89Var.a;
                ArrayList arrayList2 = ((j2b) this.e).c;
                rtVar.b((vzc) arrayList2.get(i), i != arrayList2.size() - 1);
                break;
            case 4:
                scb scbVar = (scb) z89Var.a;
                tcb tcbVar = (tcb) this.d;
                ArrayList arrayList3 = tcbVar.x;
                String str2 = arrayList3 == null ? null : ((qt6) arrayList3.get(i)).a;
                int direction = tcbVar.getDirection();
                int i15 = scb.h;
                scbVar.a = str2;
                if (str2 == null || !str2.startsWith("animated_")) {
                    scbVar.setImageDrawable(lw3.f(str2));
                } else {
                    try {
                        long parseLong = Long.parseLong(str2.substring(9));
                        Drawable drawable = scbVar.b;
                        if (!(drawable instanceof en) || ((en) drawable).h() != parseLong) {
                            scbVar.setImageDrawable(en.m(yhf.w0, parseLong, null, scbVar.f.d()));
                        }
                    } catch (Exception unused) {
                        scbVar.setImageDrawable(null);
                    }
                }
                if (scbVar.d != direction) {
                    scbVar.d = direction;
                    scbVar.requestLayout();
                    break;
                }
                break;
            case 5:
                ArrayList arrayList4 = (ArrayList) this.e;
                if (z89Var.f == 0) {
                    fg3 fg3Var = (fg3) z89Var.a;
                    fg3Var.w2 = i != arrayList4.size() - 1;
                    fg3Var.setDialog((ag3) arrayList4.get(i));
                    break;
                }
                break;
            case 6:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                int i16 = z89Var.f;
                View view3 = z89Var.a;
                if (i16 != 0) {
                    if (i16 == 1) {
                        mse mseVar2 = (mse) view3;
                        if (i == twoStepVerificationActivity.O) {
                            mseVar2.setText(md6.M0(2131745071, null));
                            break;
                        } else if (i == twoStepVerificationActivity.R) {
                            mseVar2.setText(md6.M0(2131751065, null));
                            break;
                        } else if (i == twoStepVerificationActivity.Y) {
                            int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                            mseVar2.setText(md6.a0("RestorePasswordResetIn", null, 2131745597, max > 86400 ? md6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? md6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                            break;
                        }
                    }
                } else {
                    tte tteVar2 = (tte) view3;
                    if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
                        fwe.X(tteVar2.getTextView(), eve.k6, null);
                    } else {
                        fwe.X(tteVar2.getTextView(), eve.A6, null);
                    }
                    i3 = twoStepVerificationActivity.changePasswordRow;
                    if (i == i3) {
                        tteVar2.b(md6.M0(2131752484, null), true);
                        break;
                    } else if (i == twoStepVerificationActivity.N) {
                        tteVar2.b(md6.M0(2131745072, null), true);
                        break;
                    } else {
                        i4 = twoStepVerificationActivity.turnPasswordOffRow;
                        if (i == i4) {
                            tteVar2.b(md6.M0(2131743293, null), true);
                            break;
                        } else if (i == twoStepVerificationActivity.Q) {
                            tteVar2.b(md6.M0(2131752474, null), false);
                            break;
                        } else if (i == twoStepVerificationActivity.P) {
                            tteVar2.b(md6.M0(2131745038, null), false);
                            break;
                        } else if (i == twoStepVerificationActivity.W) {
                            tteVar2.b(md6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750509 : 2131745621, null), false);
                            break;
                        } else if (i == twoStepVerificationActivity.X) {
                            tteVar2.b(md6.M0(2131752514, null), false);
                            break;
                        }
                    }
                }
                break;
            case 7:
                prf prfVar = (prf) z89Var.a;
                rrf rrfVar = (rrf) this.e;
                orf orfVar = (orf) rrfVar.h.get(i);
                prfVar.a = orfVar;
                prfVar.setContentDescription(orfVar.b);
                prfVar.setAlpha(1.0f);
                prfVar.requestLayout();
                if (rrfVar.q0 && (qrfVar = rrfVar.H) != null && qrfVar.r(i)) {
                    r5 = true;
                }
                prfVar.setReordering(r5);
                break;
            default:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.e;
                ArrayList arrayList5 = wallpapersListActivity.e0;
                int i17 = z89Var.f;
                View view4 = z89Var.a;
                if (i17 != 0) {
                    if (i17 != 2) {
                        if (i17 == 3) {
                            mse mseVar3 = (mse) view4;
                            if (i == wallpapersListActivity.f) {
                                mseVar3.setText(md6.M0(2131745633, null));
                                break;
                            } else if (i == wallpapersListActivity.n) {
                                mseVar3.setText("Upload your own background for the channel.");
                                break;
                            }
                        }
                    } else {
                        f4g f4gVar = (f4g) view4;
                        int i18 = i - wallpapersListActivity.c;
                        byte b = wallpapersListActivity.R;
                        int i19 = i18 * b;
                        f4gVar.d(b, i19 == 0, i19 / b == wallpapersListActivity.d - 1);
                        for (int i20 = 0; i20 < wallpapersListActivity.R; i20++) {
                            int i21 = i19 + i20;
                            Object obj2 = i21 < arrayList5.size() ? arrayList5.get(i21) : null;
                            if (obj2 instanceof qbd) {
                                qbd qbdVar = (qbd) obj2;
                                zue zueVar = eve.I.m0;
                                obj = (wallpapersListActivity.S.equals(qbdVar.slug) && (!wallpapersListActivity.S.equals(qbdVar.slug) || (nbdVar = qbdVar.settings) == null || (wallpapersListActivity.T == eve.a1(nbdVar.background_color) && wallpapersListActivity.U == eve.a1(qbdVar.settings.second_background_color) && wallpapersListActivity.V == eve.a1(qbdVar.settings.third_background_color) && wallpapersListActivity.W == eve.a1(qbdVar.settings.fourth_background_color) && (wallpapersListActivity.U == 0 || wallpapersListActivity.V != 0 || wallpapersListActivity.X == pm.u1(qbdVar.settings.rotation, false) || !qbdVar.pattern || Math.abs(eve.U0(((float) qbdVar.settings.intensity) / 100.0f) - wallpapersListActivity.Y) <= 0.001f)))) ? qbdVar : null;
                                j = qbdVar.id;
                            } else {
                                j = 0;
                                if (obj2 instanceof b5g) {
                                    b5g b5gVar = (b5g) obj2;
                                    if (!"d".equals(b5gVar.a) || (str = wallpapersListActivity.S) == null || !str.equals(b5gVar.a)) {
                                        if (b5gVar.b == wallpapersListActivity.T) {
                                            int i22 = b5gVar.c;
                                            int i23 = wallpapersListActivity.U;
                                            if (i22 == i23) {
                                                if (b5gVar.d == wallpapersListActivity.V) {
                                                    if (b5gVar.e == wallpapersListActivity.W) {
                                                        if (i23 != 0) {
                                                            break;
                                                        }
                                                        if ("c".equals(wallpapersListActivity.S)) {
                                                            break;
                                                        }
                                                        if (!"c".equals(wallpapersListActivity.S)) {
                                                            if (TextUtils.equals(wallpapersListActivity.S, b5gVar.a)) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        obj = null;
                                        mbdVar = b5gVar.k;
                                        if (mbdVar != null) {
                                            j = mbdVar.id;
                                        }
                                    }
                                    obj = obj2;
                                    mbdVar = b5gVar.k;
                                    if (mbdVar != null) {
                                    }
                                } else {
                                    obj = ((obj2 instanceof c5g) && wallpapersListActivity.S.equals(((c5g) obj2).a)) ? obj2 : null;
                                }
                            }
                            f4gVar.e(obj2, wallpapersListActivity.r ? 1 : 0, i20, obj);
                            sjaVar = ((e) wallpapersListActivity).simpleActionBar;
                            if (sjaVar.N()) {
                                f4gVar.c(i20, wallpapersListActivity.i0.indexOfKey(j) >= 0, !wallpapersListActivity.j0);
                            } else {
                                f4gVar.c(i20, false, !wallpapersListActivity.j0);
                            }
                        }
                        break;
                    }
                } else {
                    wre wreVar2 = (wre) view4;
                    i5 = wallpapersListActivity.uploadImageRow;
                    if (i == i5) {
                        wreVar2.o(R.drawable.msg_photos, md6.M0(2131745179, null), true);
                        break;
                    } else if (i == wallpapersListActivity.b) {
                        wreVar2.o(R.drawable.msg_palette, md6.M0(2131745061, null), false);
                        break;
                    } else if (i == wallpapersListActivity.e) {
                        wreVar2.k(md6.M0(2131745636, null), false);
                        break;
                    } else if (i == wallpapersListActivity.h) {
                        wreVar2.o(R.drawable.msg_background, "Choose from gallery", false);
                        wreVar2.j(10);
                        break;
                    }
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout shaVar;
        View tteVar;
        View wreVar;
        byte b = this.c;
        byte b2 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                Context context = (Context) obj2;
                if (i == 0) {
                    frameLayout = new wre(context);
                } else if (i == 1) {
                    frameLayout = new mse(context);
                } else if (i == 2) {
                    frameLayout = new bh5(context);
                } else if (i == 5) {
                    frameLayout = new caa(sessionsActivity, context);
                } else if (i != 6) {
                    boolean z = sessionsActivity.w;
                    l8a l8aVar = new l8a(context);
                    l8aVar.s = new un(l8aVar);
                    l8aVar.x = yhf.w0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    l8aVar.w = linearLayout;
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    l8aVar.a = z;
                    int i2 = 21;
                    if (z) {
                        boolean z2 = md6.a0;
                        l8aVar.addView(linearLayout, f2i.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                        md0 md0Var = new md0((ave) null);
                        l8aVar.n = md0Var;
                        md0Var.s(pm.M(10.0f));
                        vf0 vf0Var = new vf0(context);
                        l8aVar.h = vf0Var;
                        vf0Var.setRoundRadius(pm.M(10.0f));
                        boolean z3 = md6.a0;
                        l8aVar.addView(vf0Var, f2i.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
                    } else {
                        vf0 vf0Var2 = new vf0(context);
                        l8aVar.f = vf0Var2;
                        vf0Var2.setRoundRadius(pm.M(10.0f));
                        boolean z4 = md6.a0;
                        l8aVar.addView(vf0Var2, f2i.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                        l8aVar.n = new md0((ave) null);
                        vf0 vf0Var3 = new vf0(context);
                        l8aVar.h = vf0Var3;
                        vf0Var3.setRoundRadius(pm.M(10.0f));
                        boolean z5 = md6.a0;
                        l8aVar.addView(vf0Var3, f2i.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                        boolean z6 = md6.a0;
                        l8aVar.addView(linearLayout, f2i.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
                    }
                    TextView textView = new TextView(context);
                    l8aVar.b = textView;
                    int i3 = eve.A6;
                    fwe.X(textView, i3, null);
                    textView.setTextSize(1, !z ? 15.0f : 16.0f);
                    textView.setLines(1);
                    textView.setTypeface(pm.o());
                    textView.setMaxLines(1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((md6.a0 ? 5 : 3) | 48);
                    TextView textView2 = new TextView(context);
                    l8aVar.c = textView2;
                    textView2.setTextSize(1, !z ? 12.0f : 13.0f);
                    textView2.setGravity((md6.a0 ? 3 : 5) | 48);
                    if (md6.a0) {
                        linearLayout.addView(textView2, f2i.t(-2, -1, 51, 0, 2, 0, 0));
                        linearLayout.addView(textView, f2i.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                    } else {
                        linearLayout.addView(textView, f2i.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                        linearLayout.addView(textView2, f2i.t(-2, -1, 53, 0, 2, 0, 0));
                    }
                    if (!md6.a0) {
                        i2 = z ? 21 : 72;
                        r6 = 21;
                    } else if (z) {
                        r6 = 21;
                    }
                    TextView textView3 = new TextView(context);
                    l8aVar.d = textView3;
                    fwe.X(textView3, i3, null);
                    qm8.x(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(truncateAt);
                    textView3.setGravity((md6.a0 ? 5 : 3) | 48);
                    float f = i2;
                    float f2 = r6;
                    l8aVar.addView(textView3, f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
                    TextView textView4 = new TextView(context);
                    l8aVar.e = textView4;
                    fwe.X(textView4, eve.u6, null);
                    qm8.x(textView4, 1, !z ? 13.0f : 14.0f, 1, 1);
                    textView4.setSingleLine(true);
                    textView4.setEllipsize(truncateAt);
                    textView4.setGravity((md6.a0 ? 5 : 3) | 48);
                    l8aVar.addView(textView4, f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
                    frameLayout = l8aVar;
                } else {
                    frameLayout = new tte(context);
                }
                return new k79(frameLayout);
            case 1:
                yga ygaVar = (yga) obj;
                ave aveVar = ygaVar.u1;
                Context context2 = (Context) obj2;
                if (i == 11) {
                    pj G = yga.G(5, ygaVar.c1, aveVar, context2);
                    G.setLayoutParams(new l89(-1, -1));
                    return new k79(G);
                }
                ew2 ew2Var = new ew2(aveVar, context2, true);
                ew2Var.setCanPreviewGif(true);
                return new k79(ew2Var);
            case 2:
                Context context3 = (Context) obj2;
                wha whaVar = (wha) obj;
                if (i != 0) {
                    shaVar = new eg8(context3, (byte) 13);
                    shaVar.setWillNotDraw(false);
                    TextView textView5 = new TextView(context3);
                    whaVar.n1 = textView5;
                    fwe.X(textView5, eve.D5, whaVar.K0);
                    whaVar.n1.setTextSize(1, 14.0f);
                    whaVar.n1.setGravity(17);
                    whaVar.n1.setPadding(0, 0, 0, pm.M(8.0f));
                    shaVar.addView(whaVar.n1, f2i.c(40.0f, -1));
                } else {
                    shaVar = new sha(54, whaVar.K0, context3, false);
                }
                return new k79(shaVar);
            case 3:
                rt rtVar = new rt((Activity) obj2, false);
                rtVar.setLayoutParams(new l89(-1, pm.M(82.0f)));
                return new k79(rtVar);
            case 4:
                return new k79(new scb((tcb) obj, ((tcb) obj2).getContext()));
            case 5:
                Context context4 = (Context) obj2;
                View fg3Var = i == 0 ? new fg3(context4, false) : new dc6(context4);
                fg3Var.setLayoutParams(new l89(-1, -2));
                return new k79(fg3Var);
            case 6:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    tteVar = new tte(context5);
                } else if (i == 2) {
                    tteVar = twoStepVerificationActivity.d;
                    pm.F2(tteVar);
                } else if (i != 3) {
                    tteVar = i != 4 ? new mse(context5) : new uba(context5, (s98) null);
                } else {
                    tteVar = twoStepVerificationActivity.n;
                    pm.F2(tteVar);
                }
                k79 k79Var = new k79(tteVar);
                if (i == 2 || i == 3) {
                    k79Var.q(false);
                }
                return k79Var;
            case 7:
                return new k79(new prf((rrf) obj, (Context) obj2));
            default:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    wreVar = new wre(context6);
                } else if (i != 3) {
                    wreVar = new c22(this, context6, b2);
                    wreVar.setTag(-33024);
                } else {
                    wreVar = new mse(context6);
                }
                return new k79(wreVar);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        switch (this.c) {
            case 1:
                View view = z89Var.a;
                if (view instanceof ew2) {
                    ImageReceiver photoImage = ((ew2) view).getPhotoImage();
                    if (((yga) this.e).b0[0].y != 5) {
                        photoImage.x0 = false;
                        photoImage.v0();
                        break;
                    } else {
                        photoImage.x0 = true;
                        photoImage.u0(false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ aaa(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public aaa(SessionsActivity sessionsActivity, Context context) {
        this.c = (byte) 0;
        this.e = sessionsActivity;
        this.d = context;
        C(true);
    }
}
