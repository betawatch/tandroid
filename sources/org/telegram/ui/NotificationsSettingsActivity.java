package org.telegram.ui;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class NotificationsSettingsActivity extends org.telegram.ui.ActionBar.e implements r18 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public bn9 a;
    public boolean a0;
    private int accountsAllRow;
    public boolean b;
    public boolean b0;
    private int badgeNumberMessagesRow;
    private int badgeNumberMutedRow;
    private int badgeNumberShowRow;
    public w92 c;
    private int channelsRow;
    private int contactJoinedRow;
    public ArrayList d;
    public ArrayList e;
    public ArrayList f;
    private int groupRow;
    public ArrayList h;
    private int inappPreviewRow;
    private int inappPriorityRow;
    private int inappSoundRow;
    private int inappVibrateRow;
    private int inchatSoundRow;
    public ArrayList n;
    private int pinnedMessageRow;
    private int privateRow;
    public int r;
    private int reactionsRow;
    private int resetNotificationsRow;
    public int s;
    private int storiesRow;
    public int w;
    public int x;
    public int y;

    public NotificationsSettingsActivity() {
        super(null);
        this.b = false;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = null;
        this.Y = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(float f, int i, View view) {
        int i2;
        boolean v;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String G;
        ArrayList arrayList4;
        if (getParentActivity() == null) {
            return;
        }
        int i3 = this.privateRow;
        Parcelable parcelable = null;
        parcelable = null;
        byte b = 1;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        z = false;
        if (i != i3 && i != this.groupRow && i != this.channelsRow && i != this.storiesRow && i != this.reactionsRow) {
            if (i == this.M) {
                try {
                    SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
                    Intent intent = new Intent("android.intent.action.RINGTONE_PICKER");
                    intent.putExtra("android.intent.extra.ringtone.TYPE", 1);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_DEFAULT", true);
                    intent.putExtra("android.intent.extra.ringtone.SHOW_SILENT", true);
                    intent.putExtra("android.intent.extra.ringtone.DEFAULT_URI", RingtoneManager.getDefaultUri(1));
                    Uri uri = Settings.System.DEFAULT_RINGTONE_URI;
                    String path = uri != null ? uri.getPath() : null;
                    String string = sharedPreferences.getString("CallsRingtonePath", path);
                    if (string != null && !string.equals("NoSound")) {
                        parcelable = string.equals(path) ? uri : Uri.parse(string);
                    }
                    intent.putExtra("android.intent.extra.ringtone.EXISTING_URI", parcelable);
                    startActivityForResult(intent, i);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } else if (i == this.resetNotificationsRow) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.a.V = on6.M0(2131745698, "ResetNotificationsAlertTitle");
                alertDialog$Builder.a.X = on6.M0(2131745699, "ResetNotificationsAlert");
                alertDialog$Builder.j(on6.M0(2131745721, "Reset"), new e48(this));
                alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                ee eeVar = alertDialog$Builder.a;
                showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                }
            } else if (i == this.inappSoundRow) {
                SharedPreferences sharedPreferences2 = ep7.s1(this.currentAccount).c4;
                SharedPreferences.Editor edit = sharedPreferences2.edit();
                z = sharedPreferences2.getBoolean("EnableInAppSounds", true);
                edit.putBoolean("EnableInAppSounds", !z);
                edit.commit();
            } else if (i == this.inappVibrateRow) {
                SharedPreferences sharedPreferences3 = ep7.s1(this.currentAccount).c4;
                SharedPreferences.Editor edit2 = sharedPreferences3.edit();
                z = sharedPreferences3.getBoolean("EnableInAppVibrate", true);
                edit2.putBoolean("EnableInAppVibrate", !z);
                edit2.commit();
            } else if (i == this.inappPreviewRow) {
                SharedPreferences sharedPreferences4 = ep7.s1(this.currentAccount).c4;
                SharedPreferences.Editor edit3 = sharedPreferences4.edit();
                z = sharedPreferences4.getBoolean("EnableInAppPreview", true);
                edit3.putBoolean("EnableInAppPreview", !z);
                edit3.commit();
            } else if (i == this.inchatSoundRow) {
                SharedPreferences sharedPreferences5 = ep7.s1(this.currentAccount).c4;
                SharedPreferences.Editor edit4 = sharedPreferences5.edit();
                z = sharedPreferences5.getBoolean("EnableInChatSound", true);
                boolean z2 = !z;
                edit4.putBoolean("EnableInChatSound", z2);
                edit4.commit();
                getNotificationsController().Q = z2;
            } else if (i == this.inappPriorityRow) {
                SharedPreferences sharedPreferences6 = ep7.s1(this.currentAccount).c4;
                SharedPreferences.Editor edit5 = sharedPreferences6.edit();
                z = sharedPreferences6.getBoolean("EnableInAppPopup", true);
                edit5.putBoolean("EnableInAppPopup", !z);
                edit5.commit();
            } else if (i == this.contactJoinedRow) {
                SharedPreferences sharedPreferences7 = ep7.s1(this.currentAccount).c4;
                SharedPreferences.Editor edit6 = sharedPreferences7.edit();
                boolean z3 = sharedPreferences7.getBoolean("EnableContactJoined", true);
                ep7.s1(this.currentAccount);
                edit6.putBoolean("EnableContactJoined", !z3);
                edit6.commit();
                TL_account.setContactSignUpNotification setcontactsignupnotification = new TL_account.setContactSignUpNotification();
                setcontactsignupnotification.silent = z3;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(setcontactsignupnotification, new hi2(z ? (byte) 1 : (byte) 0));
                z = z3;
            } else if (i == this.pinnedMessageRow) {
                SharedPreferences sharedPreferences8 = ep7.s1(this.currentAccount).c4;
                SharedPreferences.Editor edit7 = sharedPreferences8.edit();
                z = sharedPreferences8.getBoolean("PinnedMessages", true);
                edit7.putBoolean("PinnedMessages", !z);
                edit7.commit();
            } else if (i == this.T) {
                SharedPreferences sharedPreferences9 = ep7.s1(this.currentAccount).c4;
                SharedPreferences.Editor edit8 = sharedPreferences9.edit();
                z = sharedPreferences9.getBoolean("EnableAutoNotifications", false);
                edit8.putBoolean("EnableAutoNotifications", !z);
                edit8.commit();
            } else {
                byte b2 = 10;
                if (i == this.badgeNumberShowRow) {
                    SharedPreferences.Editor edit9 = ep7.s1(this.currentAccount).c4.edit();
                    z = getNotificationsController().V;
                    getNotificationsController().V = !z;
                    edit9.putBoolean("badgeNumber", getNotificationsController().V);
                    edit9.commit();
                    t38 notificationsController = getNotificationsController();
                    notificationsController.getClass();
                    t38.o0.b(new h38(notificationsController, b2));
                } else if (i == this.badgeNumberMutedRow) {
                    SharedPreferences.Editor edit10 = ep7.s1(this.currentAccount).c4.edit();
                    z = getNotificationsController().W;
                    getNotificationsController().W = !z;
                    edit10.putBoolean("badgeNumberMuted", getNotificationsController().W);
                    edit10.commit();
                    t38 notificationsController2 = getNotificationsController();
                    notificationsController2.getClass();
                    t38.o0.b(new h38(notificationsController2, b2));
                    sr7 messagesStorage = getMessagesStorage();
                    messagesStorage.a.b(new qp7(messagesStorage, (byte) 14));
                } else if (i == this.badgeNumberMessagesRow) {
                    SharedPreferences.Editor edit11 = ep7.s1(this.currentAccount).c4.edit();
                    z = getNotificationsController().X;
                    getNotificationsController().X = !z;
                    edit11.putBoolean("badgeNumberMessages", getNotificationsController().X);
                    edit11.commit();
                    t38 notificationsController3 = getNotificationsController();
                    notificationsController3.getClass();
                    t38.o0.b(new h38(notificationsController3, b2));
                } else if (i == this.x) {
                    SharedPreferences sharedPreferences10 = ep7.s1(this.currentAccount).c4;
                    boolean z4 = sharedPreferences10.getBoolean("pushConnection", getMessagesController().q4.J3.f);
                    SharedPreferences.Editor edit12 = sharedPreferences10.edit();
                    edit12.putBoolean("pushConnection", !z4);
                    edit12.commit();
                    int i4 = this.currentAccount;
                    if (z4) {
                        ConnectionsManager.getInstance(i4).setPushConnectionEnabled(false);
                    } else {
                        ConnectionsManager.getInstance(i4).setPushConnectionEnabled(true);
                    }
                    z = z4;
                } else if (i == this.accountsAllRow) {
                    SharedPreferences f1 = ep7.f1();
                    v = f1.getBoolean("AllAccounts", true);
                    SharedPreferences.Editor edit13 = f1.edit();
                    boolean z5 = !v;
                    edit13.putBoolean("AllAccounts", z5);
                    edit13.commit();
                    hwa.M0 = z5;
                    for (int i5 = 0; i5 < 4; i5++) {
                        if (hwa.M0) {
                            t38.n(i5).Y();
                        } else if (i5 == this.currentAccount) {
                            t38.n(i5).Y();
                        } else {
                            t38.o0.b(new h38(t38.n(i5), (byte) 9));
                        }
                    }
                } else if (i == this.w) {
                    SharedPreferences sharedPreferences11 = ep7.s1(this.currentAccount).c4;
                    z = sharedPreferences11.getBoolean("pushService", getMessagesController().q4.I3.f);
                    SharedPreferences.Editor edit14 = sharedPreferences11.edit();
                    edit14.putBoolean("pushService", !z);
                    edit14.commit();
                    org.telegram.messenger.a.w();
                } else {
                    byte b3 = 6;
                    if (i == this.L) {
                        if (getParentActivity() == null) {
                            return;
                        } else {
                            showDialog(ek.V(getParentActivity(), 0L, 0L, i == this.L ? "vibrate_calls" : null, new do7(this, i, b3), null));
                        }
                    } else if (i == this.U) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder2.a.V = on6.M0(2131745879, "RepeatNotifications");
                        alertDialog$Builder2.e(new CharSequence[]{on6.M0(2131745881, "RepeatDisabled"), on6.G(5, "Minutes", new Object[0]), on6.G(10, "Minutes", new Object[0]), on6.G(30, "Minutes", new Object[0]), on6.G(1, "Hours", new Object[0]), on6.G(2, "Hours", new Object[0]), on6.G(4, "Hours", new Object[0])}, new c04(this, i, b));
                        alertDialog$Builder2.g(on6.M0(2131752564, "Cancel"), null);
                        showDialog(alertDialog$Builder2.a);
                    }
                }
            }
            if (view instanceof f3c) {
                return;
            }
            ((f3c) view).setChecked(!z);
            return;
        }
        if (i == i3) {
            ArrayList arrayList5 = this.d;
            v = getNotificationsController().v(1);
            arrayList = arrayList5;
            i2 = 1;
        } else if (i == this.groupRow) {
            ArrayList arrayList6 = this.e;
            v = getNotificationsController().v(0);
            arrayList = arrayList6;
            i2 = 0;
        } else if (i == this.storiesRow) {
            ArrayList arrayList7 = this.h;
            arrayList2 = this.n;
            arrayList = arrayList7;
            v = getNotificationsSettings().getBoolean("EnableAllStories", false);
            i2 = 3;
            if (arrayList != null && i2 != 4) {
                return;
            }
            g38 g38Var = (g38) view;
            if ((on6.a0 || f > cm.M(76.0f)) && (on6.a0 || f < view.getMeasuredWidth() - cm.M(76.0f))) {
                presentFragment(new NotificationsCustomSettingsActivity(i2, arrayList, arrayList2, false));
            } else {
                f48 f48Var = new f48(this, i2, v, g38Var, i);
                if (i == this.storiesRow) {
                    arrayList3 = this.h;
                    arrayList4 = this.n;
                    G = (arrayList3 == null || arrayList3.isEmpty()) ? null : on6.G(arrayList3.size(), "ChatsException", new Object[0]);
                } else if (i == this.privateRow) {
                    arrayList3 = this.d;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        G = on6.G(arrayList3.size(), "ChatsException", new Object[0]);
                        arrayList4 = null;
                    }
                    G = null;
                    arrayList4 = null;
                } else if (i == this.groupRow) {
                    arrayList3 = this.e;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        G = on6.G(arrayList3.size(), "Groups", new Object[0]);
                        arrayList4 = null;
                    }
                    G = null;
                    arrayList4 = null;
                } else if (i == this.reactionsRow) {
                    f48Var.run();
                } else {
                    arrayList3 = this.f;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        G = on6.G(arrayList3.size(), "Channels", new Object[0]);
                        arrayList4 = null;
                    }
                    G = null;
                    arrayList4 = null;
                }
                if (G == null) {
                    f48Var.run();
                } else {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(getParentActivity());
                    if (arrayList3.size() == 1) {
                        alertDialog$Builder3.a.X = cm.V2(on6.a0(null, null, 2131747516, G));
                    } else {
                        alertDialog$Builder3.a.X = cm.V2(on6.a0(null, null, 2131747517, G));
                    }
                    alertDialog$Builder3.a.V = on6.M0(2131747518, "NotificationsExceptions");
                    alertDialog$Builder3.h(on6.M0(2131743073, "ViewExceptions"), new by2((Object) this, (Object) arrayList3, (Object) arrayList4, (byte) 20));
                    alertDialog$Builder3.g(on6.M0(2131747437, "OK"), new vw6(f48Var, (byte) 21));
                    showDialog(alertDialog$Builder3.a);
                }
            }
        } else if (i == this.reactionsRow) {
            v = getNotificationsSettings().getBoolean("EnableReactionsMessages", true) || getNotificationsSettings().getBoolean("EnableReactionsStories", true);
            i2 = 4;
            arrayList = null;
        } else {
            ArrayList arrayList8 = this.f;
            i2 = 2;
            v = getNotificationsController().v(2);
            arrayList = arrayList8;
        }
        arrayList2 = null;
        if (arrayList != null) {
        }
        g38 g38Var2 = (g38) view;
        if (on6.a0) {
        }
        presentFragment(new NotificationsCustomSettingsActivity(i2, arrayList, arrayList2, false));
        z = v;
        if (view instanceof f3c) {
        }
    }

    public final void I0() {
        getMessagesController().getClass();
        this.b = false;
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
        edit.clear();
        edit.commit();
        this.e.clear();
        this.d.clear();
        this.c.f();
        if (getParentActivity() != null) {
            Toast.makeText(getParentActivity(), on6.M0(2131745697, "ResetNotificationsText"), 0).show();
        }
        sr7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new qp7(messagesStorage, (byte) 14));
    }

    public final /* synthetic */ void J0() {
        if (this.b) {
            return;
        }
        this.b = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetNotifySettings(), new ic5(this, (byte) 16));
    }

    public final void K0(int i, int i2) {
        ep7.s1(this.currentAccount).c4.edit().putInt("repeat_messages", i2 != 1 ? i2 == 2 ? 10 : i2 == 3 ? 30 : i2 == 4 ? 60 : i2 == 5 ? v18.E1 : i2 == 6 ? 240 : 0 : 5).commit();
        this.b0 = true;
        this.c.g(i);
    }

    public final /* synthetic */ void L0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, wy2 wy2Var) {
        ep7.s1(this.currentAccount).k4(arrayList, true);
        ep7.s1(this.currentAccount).d4(arrayList2, true);
        ep7.s1(this.currentAccount).h4(arrayList3);
        this.d = arrayList4;
        this.e = arrayList5;
        this.f = arrayList6;
        this.h = arrayList7;
        this.n = arrayList8;
        w92 w92Var = this.c;
        if (w92Var != null) {
            w92Var.g(this.privateRow);
            this.c.g(this.groupRow);
            this.c.g(this.channelsRow);
            this.c.g(this.storiesRow);
        }
        if (wy2Var != null) {
            wy2Var.run();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:95|(2:109|110)(2:97|(1:99)(2:108|105))|100|101|102|103|104|105) */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02a4, code lost:
    
        if (r8.deleted != false) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03a1 A[LOOP:5: B:194:0x039f->B:195:0x03a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M0(ArrayList arrayList, wy2 wy2Var) {
        ArrayList arrayList2;
        boolean z;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int i;
        boolean z2;
        int size;
        int i2;
        ArrayList arrayList6;
        int size2;
        int i3;
        int size3;
        int i4;
        int size4;
        int i5;
        ArrayList arrayList7;
        int i6;
        ArrayList arrayList8;
        ArrayList arrayList9;
        Long A;
        long longValue;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        Integer num;
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        ArrayList arrayList20 = new ArrayList();
        ArrayList arrayList21 = new ArrayList();
        ArrayList arrayList22 = new ArrayList();
        ArrayList arrayList23 = new ArrayList();
        long j = ztc.h(this.currentAccount).n;
        SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
        Map<String, ?> all = sharedPreferences.getAll();
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (true) {
            arrayList2 = arrayList22;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it.next();
            String key = next.getKey();
            ArrayList arrayList24 = arrayList21;
            if (key.startsWith("notify2_")) {
                arrayList12 = arrayList23;
                String replace = key.replace("notify2_", "");
                if (replace.contains("_")) {
                    arrayList22 = arrayList2;
                    arrayList21 = arrayList24;
                    arrayList23 = arrayList12;
                } else {
                    Long A2 = Utilities.A(replace);
                    ArrayList arrayList25 = arrayList16;
                    arrayList11 = arrayList17;
                    long longValue2 = A2.longValue();
                    if (longValue2 == 0 || longValue2 == j) {
                        arrayList10 = arrayList25;
                    } else {
                        arrayList10 = arrayList25;
                        g48 g48Var = new g48();
                        g48Var.d = longValue2;
                        ArrayList arrayList26 = arrayList14;
                        g48Var.b = ny6.w("custom_", longValue2, sharedPreferences, false);
                        int intValue = ((Integer) next.getValue()).intValue();
                        g48Var.c = intValue;
                        if (intValue != 0 && (num = (Integer) all.get("notifyuntil_".concat(replace))) != null) {
                            g48Var.a = num.intValue();
                        }
                        boolean B = gl3.B(longValue2);
                        int i7 = this.currentAccount;
                        if (B) {
                            int i8 = (int) (4294967295L & longValue2);
                            TLRPC.EncryptedChat a1 = ep7.s1(i7).a1(Integer.valueOf(i8));
                            if (a1 == null) {
                                arrayList20.add(Integer.valueOf(i8));
                                longSparseArray.put(longValue2, g48Var);
                            } else {
                                TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(a1.user_id));
                                if (X1 == null) {
                                    arrayList18.add(Long.valueOf(a1.user_id));
                                    longSparseArray.put(a1.user_id, g48Var);
                                } else if (X1.deleted) {
                                    arrayList22 = arrayList2;
                                    arrayList21 = arrayList24;
                                    arrayList23 = arrayList12;
                                    arrayList17 = arrayList11;
                                    arrayList16 = arrayList10;
                                    arrayList14 = arrayList26;
                                }
                            }
                            arrayList13.add(g48Var);
                            arrayList14 = arrayList26;
                        } else if (gl3.D(longValue2)) {
                            TLRPC.User X12 = ep7.s1(i7).X1(A2);
                            if (X12 == null) {
                                arrayList18.add(A2);
                                longSparseArray.put(longValue2, g48Var);
                            } else if (X12.deleted) {
                                arrayList22 = arrayList2;
                                arrayList21 = arrayList24;
                                arrayList23 = arrayList12;
                                arrayList17 = arrayList11;
                                arrayList16 = arrayList10;
                                arrayList14 = arrayList26;
                            }
                            arrayList13.add(g48Var);
                            arrayList14 = arrayList26;
                        } else {
                            long j2 = -longValue2;
                            TLRPC.Chat M0 = ep7.s1(i7).M0(Long.valueOf(j2));
                            if (M0 == null) {
                                arrayList19.add(Long.valueOf(j2));
                                longSparseArray.put(longValue2, g48Var);
                            } else if (!M0.left && !M0.kicked && M0.migrated_to == null) {
                                if (!dg2.T(M0) || M0.megagroup) {
                                    arrayList14 = arrayList26;
                                    arrayList14.add(g48Var);
                                } else {
                                    arrayList15.add(g48Var);
                                    arrayList14 = arrayList26;
                                }
                            }
                            arrayList22 = arrayList2;
                            arrayList21 = arrayList24;
                            arrayList23 = arrayList12;
                            arrayList17 = arrayList11;
                            arrayList16 = arrayList10;
                            arrayList14 = arrayList26;
                        }
                    }
                }
            } else {
                arrayList10 = arrayList16;
                arrayList11 = arrayList17;
                arrayList12 = arrayList23;
            }
            arrayList22 = arrayList2;
            arrayList21 = arrayList24;
            arrayList23 = arrayList12;
            arrayList17 = arrayList11;
            arrayList16 = arrayList10;
        }
        ArrayList arrayList27 = arrayList16;
        ArrayList arrayList28 = arrayList17;
        ArrayList arrayList29 = arrayList21;
        ArrayList arrayList30 = arrayList23;
        HashSet hashSet = new HashSet();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next2 = it2.next();
            String key2 = next2.getKey();
            if (key2.startsWith("stories_")) {
                try {
                    A = Utilities.A(key2.substring(8));
                    longValue = A.longValue();
                } catch (Exception unused) {
                }
                if (longValue != 0 && longValue != j) {
                    g48 g48Var2 = new g48();
                    g48Var2.d = longValue;
                    g48Var2.c = ((Boolean) next2.getValue()).booleanValue() ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    g48Var2.e = true;
                    if (gl3.D(longValue)) {
                        TLRPC.User X13 = getMessagesController().X1(A);
                        if (X13 == null) {
                            arrayList18.add(A);
                            longSparseArray.put(longValue, g48Var2);
                        } else if (!X13.deleted) {
                        }
                        arrayList9 = arrayList27;
                        arrayList9.add(g48Var2);
                        hashSet.add(A);
                        arrayList27 = arrayList9;
                    }
                }
            }
            arrayList9 = arrayList27;
            arrayList27 = arrayList9;
        }
        ArrayList arrayList31 = arrayList27;
        Collections.sort(arrayList, Comparator$-CC.comparingDouble(new x38((byte) 2)));
        int max = Math.max(0, arrayList.size() - 5);
        while (max < arrayList.size()) {
            long n = gl3.n(((TLRPC.TL_topPeer) arrayList.get(max)).peer);
            if (hashSet.contains(Long.valueOf(n))) {
                i6 = max;
            } else {
                g48 g48Var3 = new g48();
                g48Var3.d = n;
                i6 = max;
                g48Var3.c = 0;
                g48Var3.f = z;
                g48Var3.e = z;
                if (gl3.D(n)) {
                    TLRPC.User X14 = getMessagesController().X1(Long.valueOf(n));
                    if (X14 == null) {
                        arrayList18.add(Long.valueOf(n));
                        longSparseArray.put(n, g48Var3);
                    }
                    arrayList8 = arrayList28;
                    arrayList8.add(0, g48Var3);
                    hashSet.add(Long.valueOf(n));
                    arrayList28 = arrayList8;
                    max = i6 + 1;
                    z = true;
                }
            }
            arrayList8 = arrayList28;
            arrayList28 = arrayList8;
            max = i6 + 1;
            z = true;
        }
        ArrayList arrayList32 = arrayList28;
        if (longSparseArray.size() != 0) {
            try {
                if (arrayList20.isEmpty()) {
                    arrayList5 = arrayList30;
                } else {
                    try {
                        arrayList5 = arrayList30;
                        try {
                            sr7.a0(this.currentAccount).V(TextUtils.join(",", arrayList20), arrayList5, arrayList18);
                        } catch (Exception e) {
                            e = e;
                            arrayList3 = arrayList2;
                            arrayList4 = arrayList29;
                            z2 = true;
                            i = 0;
                            pj4.g(e, z2);
                            size = arrayList3.size();
                            i2 = i;
                            while (i2 < size) {
                            }
                            arrayList6 = arrayList31;
                            size2 = arrayList4.size();
                            while (i3 < size2) {
                            }
                            size3 = arrayList5.size();
                            while (i4 < size3) {
                            }
                            size4 = longSparseArray.size();
                            while (i5 < size4) {
                            }
                            cm.f3(new wj7(this, arrayList4, arrayList3, arrayList5, arrayList13, arrayList14, arrayList15, arrayList6, arrayList32, wy2Var));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        arrayList5 = arrayList30;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                arrayList3 = arrayList2;
                arrayList4 = arrayList29;
                arrayList5 = arrayList30;
            }
            try {
                if (arrayList18.isEmpty()) {
                    arrayList4 = arrayList29;
                    i = 0;
                } else {
                    try {
                        arrayList4 = arrayList29;
                        i = 0;
                    } catch (Exception e4) {
                        e = e4;
                        arrayList4 = arrayList29;
                        i = 0;
                        arrayList3 = arrayList2;
                        z2 = true;
                        pj4.g(e, z2);
                        size = arrayList3.size();
                        i2 = i;
                        while (i2 < size) {
                        }
                        arrayList6 = arrayList31;
                        size2 = arrayList4.size();
                        while (i3 < size2) {
                        }
                        size3 = arrayList5.size();
                        while (i4 < size3) {
                        }
                        size4 = longSparseArray.size();
                        while (i5 < size4) {
                        }
                        cm.f3(new wj7(this, arrayList4, arrayList3, arrayList5, arrayList13, arrayList14, arrayList15, arrayList6, arrayList32, wy2Var));
                    }
                    try {
                        sr7.a0(this.currentAccount).m0(arrayList18, arrayList4, false);
                    } catch (Exception e5) {
                        e = e5;
                        arrayList3 = arrayList2;
                        z2 = true;
                        pj4.g(e, z2);
                        size = arrayList3.size();
                        i2 = i;
                        while (i2 < size) {
                        }
                        arrayList6 = arrayList31;
                        size2 = arrayList4.size();
                        while (i3 < size2) {
                        }
                        size3 = arrayList5.size();
                        while (i4 < size3) {
                        }
                        size4 = longSparseArray.size();
                        while (i5 < size4) {
                        }
                        cm.f3(new wj7(this, arrayList4, arrayList3, arrayList5, arrayList13, arrayList14, arrayList15, arrayList6, arrayList32, wy2Var));
                    }
                }
                if (arrayList19.isEmpty()) {
                    arrayList3 = arrayList2;
                } else {
                    sr7 a0 = sr7.a0(this.currentAccount);
                    String join = TextUtils.join(",", arrayList19);
                    arrayList3 = arrayList2;
                    try {
                        a0.R(join, arrayList3);
                    } catch (Exception e6) {
                        e = e6;
                        z2 = true;
                        pj4.g(e, z2);
                        size = arrayList3.size();
                        i2 = i;
                        while (i2 < size) {
                        }
                        arrayList6 = arrayList31;
                        size2 = arrayList4.size();
                        while (i3 < size2) {
                        }
                        size3 = arrayList5.size();
                        while (i4 < size3) {
                        }
                        size4 = longSparseArray.size();
                        while (i5 < size4) {
                        }
                        cm.f3(new wj7(this, arrayList4, arrayList3, arrayList5, arrayList13, arrayList14, arrayList15, arrayList6, arrayList32, wy2Var));
                    }
                }
            } catch (Exception e7) {
                e = e7;
                arrayList3 = arrayList2;
                arrayList4 = arrayList29;
                i = 0;
                z2 = true;
                pj4.g(e, z2);
                size = arrayList3.size();
                i2 = i;
                while (i2 < size) {
                }
                arrayList6 = arrayList31;
                size2 = arrayList4.size();
                while (i3 < size2) {
                }
                size3 = arrayList5.size();
                while (i4 < size3) {
                }
                size4 = longSparseArray.size();
                while (i5 < size4) {
                }
                cm.f3(new wj7(this, arrayList4, arrayList3, arrayList5, arrayList13, arrayList14, arrayList15, arrayList6, arrayList32, wy2Var));
            }
            size = arrayList3.size();
            i2 = i;
            while (i2 < size) {
                TLRPC.Chat chat = (TLRPC.Chat) arrayList3.get(i2);
                if (chat.left || chat.kicked || chat.migrated_to != null) {
                    arrayList7 = arrayList31;
                } else {
                    g48 g48Var4 = (g48) longSparseArray.get(-chat.id);
                    arrayList7 = arrayList31;
                    longSparseArray.remove(-chat.id);
                    if (g48Var4 != null) {
                        if (!dg2.T(chat) || chat.megagroup) {
                            arrayList14.add(g48Var4);
                        } else {
                            arrayList15.add(g48Var4);
                        }
                    }
                }
                i2++;
                arrayList31 = arrayList7;
            }
            arrayList6 = arrayList31;
            size2 = arrayList4.size();
            for (i3 = 0; i3 < size2; i3++) {
                TLRPC.User user = (TLRPC.User) arrayList4.get(i3);
                if (!user.deleted) {
                    longSparseArray.remove(user.id);
                }
            }
            size3 = arrayList5.size();
            for (i4 = 0; i4 < size3; i4++) {
                longSparseArray.remove(gl3.E(((TLRPC.EncryptedChat) arrayList5.get(i4)).id));
            }
            size4 = longSparseArray.size();
            for (i5 = 0; i5 < size4; i5++) {
                if (gl3.y(longSparseArray.keyAt(i5))) {
                    arrayList14.remove(longSparseArray.valueAt(i5));
                    arrayList15.remove(longSparseArray.valueAt(i5));
                } else {
                    arrayList13.remove(longSparseArray.valueAt(i5));
                }
            }
        } else {
            arrayList6 = arrayList31;
            arrayList3 = arrayList2;
            arrayList4 = arrayList29;
            arrayList5 = arrayList30;
        }
        cm.f3(new wj7(this, arrayList4, arrayList3, arrayList5, arrayList13, arrayList14, arrayList15, arrayList6, arrayList32, wy2Var));
    }

    public final void N0(wy2 wy2Var) {
        l47.d0(this.currentAccount).P0(true);
        sr7.a0(this.currentAccount).a.b(new ln7((Object) this, (Object) new ArrayList(l47.d0(this.currentAccount).m1), (Object) wy2Var, (byte) 21));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.C6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131747528, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 13));
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.y1();
        this.a.setItemAnimator(null);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        this.a.setLayoutManager(new zs((byte) 9, i, false));
        this.a.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        bn9 bn9Var2 = this.a;
        w92 w92Var = new w92(this, context, (byte) 7);
        this.c = w92Var;
        bn9Var2.setAdapter(w92Var);
        this.a.setOnItemClickListener(new e48(this));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.h0) {
            this.c.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.a, 16, new Class[]{qq5.class, f3c.class, m3c.class, z4c.class, g38.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        int i = j6c.G6;
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.H6;
        arrayList.add(new o7c(this.a, 0, new Class[]{g38.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.a, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        String str;
        Ringtone ringtone;
        if (i2 == -1) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.ringtone.PICKED_URI");
            if (uri == null || (ringtone = RingtoneManager.getRingtone(getParentActivity(), uri)) == null) {
                str = null;
            } else {
                str = i == this.M ? uri.equals(Settings.System.DEFAULT_RINGTONE_URI) ? on6.M0(2131751558, "DefaultRingtone") : ringtone.getTitle(getParentActivity()) : uri.equals(Settings.System.DEFAULT_NOTIFICATION_URI) ? on6.M0(2131744878, "SoundDefault") : ringtone.getTitle(getParentActivity());
                ringtone.stop();
            }
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
            if (i == this.M) {
                if (str == null || uri == null) {
                    edit.putString("CallsRingtone", "NoSound");
                    edit.putString("CallsRingtonePath", "NoSound");
                } else {
                    edit.putString("CallsRingtone", str);
                    edit.putString("CallsRingtonePath", uri.toString());
                }
                this.a0 = true;
            }
            edit.commit();
            this.c.g(i);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ep7 s1 = ep7.s1(this.currentAccount);
        if (!s1.q2) {
            s1.q2 = true;
            s1.getConnectionsManager().sendRequest(new TL_account.getContactSignUpNotification(), new pj7(s1, (byte) 13));
        }
        N0(null);
        if (ztc.c() > 1) {
            int i = this.Y;
            this.r = i;
            this.accountsAllRow = i + 1;
            this.Y = i + 3;
            this.s = i + 2;
        } else {
            this.r = -1;
            this.accountsAllRow = -1;
            this.s = -1;
        }
        int i2 = this.Y;
        this.y = i2;
        this.privateRow = i2 + 1;
        this.groupRow = i2 + 2;
        this.channelsRow = i2 + 3;
        this.storiesRow = i2 + 4;
        this.reactionsRow = i2 + 5;
        this.H = i2 + 6;
        this.K = i2 + 7;
        this.L = i2 + 8;
        this.M = i2 + 9;
        this.N = i2 + 10;
        this.R = i2 + 11;
        this.badgeNumberShowRow = i2 + 12;
        this.badgeNumberMutedRow = i2 + 13;
        this.badgeNumberMessagesRow = i2 + 14;
        this.S = i2 + 15;
        this.I = i2 + 16;
        this.inappSoundRow = i2 + 17;
        this.inappVibrateRow = i2 + 18;
        this.inappPreviewRow = i2 + 19;
        this.inchatSoundRow = i2 + 20;
        this.inappPriorityRow = i2 + 21;
        this.J = i2 + 22;
        this.O = i2 + 23;
        this.contactJoinedRow = i2 + 24;
        this.pinnedMessageRow = i2 + 25;
        this.P = i2 + 26;
        this.Q = i2 + 27;
        this.w = i2 + 28;
        this.x = i2 + 29;
        this.T = -1;
        this.U = i2 + 30;
        this.V = i2 + 31;
        this.W = i2 + 32;
        this.resetNotificationsRow = i2 + 33;
        this.Y = i2 + 35;
        this.X = i2 + 34;
        v18.f(this.currentAccount).b(this, v18.h0);
        ep7 messagesController = getMessagesController();
        messagesController.getConnectionsManager().sendRequest(new TL_account.getReactionsNotifySettings(), new pj7(messagesController, (byte) 16));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.h0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.c;
        if (w92Var != null) {
            w92Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
