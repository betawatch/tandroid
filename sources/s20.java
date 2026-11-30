// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s20 extends k99 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public s20(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        sf3 sf3Var = new sf3();
        sf3Var.a = sc6.M0(2131743816, null);
        sf3Var.b = sc6.M0(2131743808, null);
        sf3Var.c = (byte) 0;
        sf3Var.d = (byte) 0;
        sf3Var.e = true;
        sf3Var.f = false;
        sf3Var.g = (byte) 0;
        sf3Var.h = currentTimeMillis;
        sf3Var.i = false;
        sf3Var.j = false;
        sf3Var.k = 2;
        arrayList.add(sf3Var);
        sf3 sf3Var2 = new sf3();
        sf3Var2.a = sc6.M0(2131743815, null);
        sf3Var2.b = sc6.M0(2131743807, null);
        sf3Var2.c = (byte) 1;
        sf3Var2.d = (byte) 2;
        sf3Var2.e = false;
        sf3Var2.f = false;
        sf3Var2.g = (byte) 0;
        sf3Var2.h = currentTimeMillis - 3600;
        sf3Var2.i = false;
        sf3Var2.j = false;
        sf3Var2.k = -1;
        arrayList.add(sf3Var2);
        sf3 sf3Var3 = new sf3();
        sf3Var3.a = sc6.M0(2131743814, null);
        sf3Var3.b = sc6.M0(2131743806, null);
        sf3Var3.c = (byte) 2;
        sf3Var3.d = (byte) 3;
        sf3Var3.e = false;
        sf3Var3.f = true;
        sf3Var3.g = (byte) 0;
        sf3Var3.h = currentTimeMillis - 7200;
        sf3Var3.i = false;
        sf3Var3.j = true;
        sf3Var3.k = -1;
        arrayList.add(sf3Var3);
        sf3 sf3Var4 = new sf3();
        sf3Var4.a = sc6.M0(2131743813, null);
        sf3Var4.b = sc6.M0(2131743805, null);
        sf3Var4.c = (byte) 3;
        sf3Var4.d = (byte) 0;
        sf3Var4.e = false;
        sf3Var4.f = false;
        sf3Var4.g = (byte) 2;
        sf3Var4.h = currentTimeMillis - 10800;
        sf3Var4.i = false;
        sf3Var4.j = false;
        sf3Var4.k = -1;
        arrayList.add(sf3Var4);
        sf3 sf3Var5 = new sf3();
        sf3Var5.a = sc6.M0(2131743812, null);
        sf3Var5.b = sc6.M0(2131743804, null);
        sf3Var5.c = (byte) 4;
        sf3Var5.d = (byte) 0;
        sf3Var5.e = false;
        sf3Var5.f = false;
        sf3Var5.g = (byte) 1;
        sf3Var5.h = currentTimeMillis - 14400;
        sf3Var5.i = false;
        sf3Var5.j = false;
        sf3Var5.k = 2;
        arrayList.add(sf3Var5);
        sf3 sf3Var6 = new sf3();
        sf3Var6.a = sc6.M0(2131743811, null);
        sf3Var6.b = sc6.M0(2131743803, null);
        sf3Var6.c = (byte) 5;
        sf3Var6.d = (byte) 0;
        sf3Var6.e = false;
        sf3Var6.f = false;
        sf3Var6.g = (byte) 0;
        sf3Var6.h = currentTimeMillis - 18000;
        sf3Var6.i = false;
        sf3Var6.j = false;
        sf3Var6.k = -1;
        arrayList.add(sf3Var6);
        sf3 sf3Var7 = new sf3();
        sf3Var7.a = sc6.M0(2131743810, null);
        sf3Var7.b = sc6.M0(2131743802, null);
        sf3Var7.c = (byte) 6;
        sf3Var7.d = (byte) 0;
        sf3Var7.e = false;
        sf3Var7.f = false;
        sf3Var7.g = (byte) 0;
        sf3Var7.h = currentTimeMillis - 21600;
        sf3Var7.i = true;
        sf3Var7.j = false;
        sf3Var7.k = -1;
        arrayList.add(sf3Var7);
        sf3 sf3Var8 = new sf3();
        sf3Var8.a = sc6.M0(2131743809, null);
        sf3Var8.b = sc6.M0(2131743801, null);
        sf3Var8.c = (byte) 0;
        sf3Var8.d = (byte) 0;
        sf3Var8.e = false;
        sf3Var8.f = false;
        sf3Var8.g = (byte) 0;
        sf3Var8.h = currentTimeMillis - 25200;
        sf3Var8.i = true;
        sf3Var8.j = false;
        sf3Var8.k = -1;
        arrayList.add(sf3Var8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void G(na9 na9Var, int i) {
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
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        CharSequence M0;
        ArrayList arrayList;
        int i21;
        int i22;
        int i23;
        ArrayList arrayList2;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z;
        int i28;
        int i29;
        int i30;
        int i31 = na9Var.f;
        if (i31 == 0) {
            kg5 kg5Var = (kg5) na9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                kg5Var.setText(sc6.M0(2131747628, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                kg5Var.setText(sc6.M0(2131748965, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                kg5Var.setText(sc6.M0(2131750842, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                kg5Var.setText(sc6.M0(2131747610, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                kg5Var.setText(sc6.M0(2131745837, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                kg5Var.setText(sc6.M0(2131742923, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                kg5Var.setText(sc6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    kg5Var.setText(sc6.M0(2131745056, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            lnb lnbVar = (lnb) na9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = ce7.s1(i2).X3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                lnbVar.f(sc6.M0(2131748961, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                lnbVar.f(sc6.M0(2131748960, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                lnbVar.f(sc6.M0(2131748962, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                lnbVar.g(sc6.M0(2131748964, null), sc6.M0(2131748963, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                lnbVar.f(sc6.M0(2131751747, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                lnbVar.f(sc6.M0(2131746947, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                lnbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                lnbVar.g(sc6.M0(2131747595, "NotificationsService"), sc6.M0(2131747592, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.G3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                lnbVar.g(sc6.M0(2131747594, "NotificationsServiceConnection"), sc6.M0(2131747593, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.H3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                lnbVar.f(sc6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                lnbVar.f(sc6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                lnbVar.f(sc6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                lnbVar.f(sc6.M0(2131748959, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                lnbVar.f(sc6.M0(2131743261, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                lnbVar.f(sc6.M0(2131754287, "AllAccounts"), ce7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            snb snbVar = (snb) na9Var.a;
            snbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                snbVar.a(sc6.M0(2131745831, "ResetAllNotifications"), sc6.M0(2131743533, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    xnb xnbVar = (xnb) na9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        xnbVar.setText(sc6.M0(2131745055, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            gpb gpbVar = (gpb) na9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = ce7.s1(i30).X3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", sc6.M0(2131751556, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = sc6.M0(2131747874, "NoSound");
                }
                gpbVar.c(sc6.M0(2131742885, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    gpbVar.c(sc6.M0(2131745994, "RepeatNotifications"), i32 == 0 ? sc6.M0(2131745993, "RepeatNotificationsNever") : i32 < 60 ? sc6.G(i32, "Minutes", new Object[0]) : sc6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                gpbVar.c(sc6.M0(2131743261, "Vibrate"), sc6.M0(2131743260, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                gpbVar.c(sc6.M0(2131743261, "Vibrate"), sc6.M0(2131745086, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                gpbVar.c(sc6.M0(2131743261, "Vibrate"), sc6.M0(2131743259, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                gpbVar.c(sc6.M0(2131743261, "Vibrate"), sc6.M0(2131748469, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                gpbVar.c(sc6.M0(2131743261, "Vibrate"), sc6.M0(2131747540, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        pq7 pq7Var = (pq7) na9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = ce7.s1(i15).X3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = sc6.M0(2131747597, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = sc6.M0(2131747651, null);
                    NotificationsSettingsActivity notificationsSettingsActivity5 = (NotificationsSettingsActivity) this.e;
                    ArrayList arrayList3 = notificationsSettingsActivity5.h;
                    ArrayList arrayList4 = notificationsSettingsActivity5.n;
                    if (sharedPreferences3.getBoolean("EnableAllStories", false)) {
                        i34 = 0;
                    }
                    i23 = R.drawable.msg_menu_stories;
                    i21 = i34;
                    arrayList = arrayList3;
                    arrayList2 = arrayList4;
                } else {
                    i20 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                    if (i == i20) {
                        M0 = sc6.M0(2131747655, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = sc6.M0(2131747640, null);
                        arrayList = ((NotificationsSettingsActivity) this.e).f;
                        i21 = sharedPreferences3.getInt("EnableChannel2", 0);
                        i22 = R.drawable.msg_channel;
                    }
                }
                i24 = i21 >= currentTime ? 1 : 0;
                if (i24 == 0 || i21 - 31536000 >= currentTime) {
                    i25 = 0;
                    i26 = 0;
                } else {
                    i26 = 0;
                    i25 = 2;
                }
                StringBuilder sb = new StringBuilder();
                i27 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                CharSequence charSequence = M0;
                if (i == i27) {
                    if (arrayList != null && !arrayList.isEmpty()) {
                        i24 = i21 < currentTime ? 1 : i26;
                        if (i24 != 0) {
                            sb.append(sc6.M0(2131747611, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(sc6.M0(2131747613, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = sc6.e1(i21);
                            sb.append(sc6.a0("NotificationsOffUntil", null, 2131747612, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(sc6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(sc6.M0(2131743906, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(sc6.M0(2131747613, "NotificationsOff"));
                        } else {
                            sb.append(sc6.M0(2131747611, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(sc6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(sc6.M0(2131747613, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(sc6.M0(2131747654, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(sc6.M0(2131747653, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                pq7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = sc6.M0(2131747626, null);
            arrayList = ((NotificationsSettingsActivity) this.e).e;
            i21 = sharedPreferences3.getInt("EnableGroup2", 0);
            i22 = R.drawable.msg_groups;
        }
        i23 = i22;
        arrayList2 = null;
        if (i21 >= currentTime) {
        }
        if (i24 == 0) {
        }
        i25 = 0;
        i26 = 0;
        StringBuilder sb2 = new StringBuilder();
        i27 = ((NotificationsSettingsActivity) this.e).reactionsRow;
        CharSequence charSequence2 = M0;
        if (i == i27) {
        }
        i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
        pq7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.C(r7).R() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(na9 na9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = na9Var.f;
        View view = na9Var.a;
        boolean z = true;
        if (i9 == 0) {
            lnb lnbVar = (lnb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                lnbVar.f(sc6.M0(2131743520, null), kha.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                lnbVar.f(sc6.M0(2131745561, null), kha.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = sc6.M0(2131742808, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    lnbVar.f(M0, c.C(i3).S(), false);
                    return;
                }
                return;
            }
            String M02 = sc6.M0(2131742809, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.C(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            lnbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            gpb gpbVar = (gpb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                gpbVar.b(sc6.M0(2131752517, null), true);
                if (kha.r.isEmpty()) {
                    int i10 = pqb.E6;
                    gpbVar.setTag(Integer.valueOf(i10));
                    nrb.X(gpbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = pqb.G6;
                    gpbVar.setTag(Integer.valueOf(i11));
                    nrb.X(gpbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = kha.x;
                gpbVar.c(sc6.M0(2131753785, null), i12 == 0 ? sc6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? sc6.a0("AutoLockInTime", null, 2131753783, sc6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? sc6.a0("AutoLockInTime", null, 2131753783, sc6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : sc6.a0("AutoLockInTime", null, 2131753783, sc6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = pqb.G6;
                gpbVar.setTag(Integer.valueOf(i13));
                nrb.X(gpbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                gpbVar.b(sc6.M0(2131751390, null), false);
                int i14 = pqb.q7;
                gpbVar.setTag(Integer.valueOf(i14));
                nrb.X(gpbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    q08 q08Var = (q08) view;
                    q08Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    q08Var.a.d();
                    return;
                }
                return;
            }
            kg5 kg5Var = (kg5) view;
            kg5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                kg5Var.setText(sc6.M0(2131745563, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    kg5Var.setText(sc6.M0(2131742721, null));
                    return;
                }
                return;
            }
        }
        xnb xnbVar = (xnb) view;
        if (i == passcodeActivity.H) {
            xnbVar.setText(sc6.M0(2131747374, null));
            xnbVar.setBackground(null);
            xnbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            xnbVar.setText(sc6.M0(2131753782, null));
            xnbVar.getTextView().setGravity(sc6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            xnbVar.setText(sc6.M0(2131742720, null));
            xnbVar.getTextView().setGravity(sc6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            xnbVar.setText(sc6.M0(2131745562, null));
            xnbVar.getTextView().setGravity(sc6.a0 ? 5 : 3);
        }
    }

    private final void I(na9 na9Var, int i) {
        ab8 ab8Var = (ab8) this.e;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ja8 ja8Var = (ja8) view;
                ja8Var.setTag(Integer.valueOf(i));
                if (i == ab8Var.E) {
                    ja8Var.a(ab8Var.O, sc6.M0(2131743759, null));
                    return;
                } else {
                    if (i == ab8Var.F) {
                        ja8Var.a(ab8Var.P, sc6.M0(2131743760, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ma8 ma8Var = (ma8) view;
        ma8Var.setTag(Integer.valueOf(i));
        if (i == ab8Var.b) {
            ma8Var.a(sc6.M0(2131751083, null), 0, ab8Var.H);
            return;
        }
        if (i == ab8Var.r) {
            ma8Var.a(sc6.M0(2131749048, null), -100, ab8Var.Q);
            return;
        }
        if (i == ab8Var.d) {
            ma8Var.a(sc6.M0(2131751726, null), -100, ab8Var.J);
            return;
        }
        if (i == ab8Var.c) {
            ma8Var.a(sc6.M0(2131750814, null), -100, ab8Var.I);
            return;
        }
        if (i == ab8Var.f) {
            ma8Var.a(sc6.M0(2131742572, null), -100, ab8Var.K);
            return;
        }
        if (i == ab8Var.e) {
            ma8Var.a(sc6.M0(2131745667, null), -100, ab8Var.L);
            return;
        }
        if (i == ab8Var.w) {
            ma8Var.a(sc6.M0(2131743168, null), 0, ab8Var.S);
            return;
        }
        if (i == ab8Var.s) {
            ma8Var.a(sc6.M0(2131745185, null), -100, ab8Var.R);
            return;
        }
        if (i == ab8Var.x) {
            ma8Var.a(sc6.M0(2131749287, null), 0, ab8Var.T);
            return;
        }
        if (i == ab8Var.y) {
            ma8Var.a(sc6.M0(2131745087, null), 0, ab8Var.V);
        } else if (i == ab8Var.h) {
            ma8Var.a(sc6.M0(2131750803, null), 0, ab8Var.M);
        } else if (i == ab8Var.n) {
            ma8Var.a(sc6.M0(2131745013, null), 0, ab8Var.N);
        }
    }

    private final void J(na9 na9Var, int i) {
        boolean Q0;
        jb8 jb8Var = (jb8) this.e;
        hp6 hp6Var = jb8Var.K;
        ArrayList arrayList = jb8Var.n;
        ArrayList arrayList2 = jb8Var.c;
        HashMap hashMap = jb8Var.b;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            ba8 ba8Var = (ba8) view;
            ba8Var.setItemSize(jb8Var.S);
            de0 imageView = ba8Var.getImageView();
            ba8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (hp6Var != null) {
                rp6 rp6Var = (rp6) hp6Var.e.get(i);
                ba8Var.d(rp6Var, arrayList2.size() > 1, true, false, false);
                int i3 = rp6Var.C;
                ba8Var.b(jb8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(rp6Var.I);
            } else {
                vp6 vp6Var = (vp6) jb8Var.f.get(i);
                ba8Var.e(vp6Var);
                ba8Var.getVideoInfoContainer().setVisibility(4);
                ba8Var.b(jb8Var.e ? arrayList2.indexOf(vp6Var.B) : -1, hashMap.containsKey(vp6Var.B), false);
                Q0 = PhotoViewer.Q0(vp6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            ba8Var.getCheckBox().setVisibility((jb8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = jb8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            rp6 rp6Var2 = (rp6) hp6Var.e.get(i);
            mha mhaVar = (mha) view;
            mhaVar.setPhotoEntry(rp6Var2);
            mhaVar.b(hashMap.containsKey(Integer.valueOf(rp6Var2.C)), false);
            mhaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            hnb hnbVar = (hnb) view;
            if (i < arrayList.size()) {
                hnbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                hnbVar.o(R.drawable.msg_clear_recent, sc6.M0(2131752024, null), false);
            }
        }
    }

    private final void K(na9 na9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        ob8 ob8Var = (ob8) na9Var.a;
        int M = gl.M(85.0f);
        int M2 = i != 0 ? gl.M(6.0f) : 0;
        ob8Var.f = M;
        xg2 xg2Var = ob8Var.c;
        de0 de0Var = ob8Var.a;
        nb8 nb8Var = ob8Var.e;
        ob8Var.h = M2;
        ((FrameLayout.LayoutParams) ob8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) de0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) nb8Var.getLayoutParams()).rightMargin = M2;
        de0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof rp6)) {
            if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                ob8Var.setTag(vp6Var);
                ob8Var.setImage(vp6Var);
                nb8Var.setVisibility(4);
                xg2Var.a.f(-1, true, false);
                xg2Var.setVisibility(0);
                return;
            }
            return;
        }
        rp6 rp6Var = (rp6) obj;
        int i2 = rp6Var.C;
        String str = rp6Var.I;
        ob8Var.setTag(rp6Var);
        nb8Var.setVisibility(4);
        String str2 = rp6Var.c;
        if (str2 != null) {
            de0Var.p(str2, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (str != null) {
            de0Var.s(rp6Var.J, rp6Var.K, true);
            if (!rp6Var.b || rp6Var.d()) {
                de0Var.p(a2f.d("thumb://", i2, ":", str), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                nb8Var.setVisibility(0);
                ob8Var.d.setText(gl.h0(rp6Var.E, false, false));
                de0Var.p("vthumb://" + i2 + ":" + str, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            de0Var.setImageResource(R.drawable.nophotos);
        }
        xg2Var.a.f(-1, true, false);
        xg2Var.setVisibility(0);
    }

    private final void L(na9 na9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = na9Var.f;
        View view = na9Var.a;
        switch (i4) {
            case 1:
                gpb gpbVar = (gpb) view;
                nrb.X(gpbVar.getTextView(), pqb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    gpbVar.b(sc6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    nrb.X(gpbVar.getTextView(), pqb.p7, null);
                    gpbVar.b(sc6.M0(2131751537, null), false);
                    break;
                }
                break;
            case 2:
                kg5 kg5Var = (kg5) view;
                if (i == proxyListActivity.h) {
                    kg5Var.setText(sc6.M0(2131746324, null));
                    break;
                }
                break;
            case 3:
                lnb lnbVar = (lnb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    lnbVar.f(sc6.M0(2131743430, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    lnbVar.f(sc6.M0(2131743432, null), kha.W0, true);
                    break;
                }
                break;
            case 4:
                xnb xnbVar = (xnb) view;
                if (i == proxyListActivity.y) {
                    xnbVar.setText(sc6.M0(2131746322, null));
                    break;
                }
                break;
            case 5:
                nz8 nz8Var = (nz8) view;
                jha jhaVar = (jha) arrayList2.get(i - proxyListActivity.n);
                nz8Var.setProxy(jhaVar);
                nz8Var.setChecked(kha.x1 == jhaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                nz8Var.h = contains;
                nz8Var.f.a(contains, false);
                nz8Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    mpa mpaVar = (mpa) view;
                    ArrayList arrayList3 = new ArrayList(oz8.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = sc6.a0(null, null, 2131746321, arrayList3.get(i5));
                    }
                    mpaVar.setCallback(new gw7((byte) 29));
                    mpaVar.b(kha.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(na9 na9Var, int i) {
        TextView textView;
        pma pmaVar = (pma) this.e;
        int i2 = na9Var.f;
        if (i2 == 0) {
            ((mma) na9Var.a).setDialog(pma.E0(i - 1));
        } else {
            if (i2 != 1 || (textView = pmaVar.o1) == null) {
                return;
            }
            textView.setText(sc6.a0("SharingLiveLocationTitle", null, 2131745112, sc6.G(me6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(na9 na9Var, int i) {
        phb phbVar = (phb) na9Var.a;
        qhb qhbVar = (qhb) this.d;
        ArrayList arrayList = qhbVar.x;
        String str = arrayList == null ? null : ((kt6) arrayList.get(i)).a;
        int direction = qhbVar.getDirection();
        int i2 = phb.h;
        phbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            phbVar.setImageDrawable(yv3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = phbVar.b;
                if (!(drawable instanceof vl) || ((vl) drawable).h() != parseLong) {
                    phbVar.setImageDrawable(vl.m(pdc.t0, parseLong, null, phbVar.f.d()));
                }
            } catch (Exception unused) {
                phbVar.setImageDrawable(null);
            }
        }
        if (phbVar.d != direction) {
            phbVar.d = direction;
            phbVar.requestLayout();
        }
    }

    private final void O(na9 na9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (na9Var.f == 0) {
            xf3 xf3Var = (xf3) na9Var.a;
            xf3Var.t2 = i != arrayList.size() - 1;
            xf3Var.setDialog((sf3) arrayList.get(i));
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i;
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
        int i16;
        int i17;
        int i18;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = na9Var.b();
                if (b2 != 1) {
                    i = ((e) ((ur9) obj)).currentAccount;
                    if (!MediaController.w0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = na9Var.b();
                g72 g72Var = (g72) obj;
                if (b3 == g72Var.v0 || b3 == g72Var.H0 || b3 == g72Var.C0 || b3 == g72Var.G0 || b3 == g72Var.D0 || b3 == g72Var.I0 || b3 == g72Var.E0 || b3 == g72Var.F0 || b3 == g72Var.J0 || b3 == g72Var.K0 || b3 == g72Var.O0.b || b3 == g72Var.N0.b || b3 == g72Var.M0) {
                    break;
                }
                break;
            case 2:
                int b4 = na9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i2 = dataAutoDownloadActivity.photosRow;
                if (b4 != i2) {
                    i3 = dataAutoDownloadActivity.videosRow;
                    if (b4 != i3) {
                        i4 = dataAutoDownloadActivity.filesRow;
                        if (b4 != i4) {
                            i5 = dataAutoDownloadActivity.storiesRow;
                            if (b4 != i5) {
                            }
                        }
                    }
                }
                break;
            case 3:
                int b5 = na9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s) {
                    i6 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b5 != i6 && b5 != dataSettingsActivity.w) {
                        i7 = dataSettingsActivity.proxyRow;
                        if (b5 != i7) {
                            i8 = dataSettingsActivity.clearDraftsRow;
                            if (b5 != i8 && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n) {
                                i9 = dataSettingsActivity.saveToGalleryGroupsRow;
                                if (b5 != i9) {
                                    i10 = dataSettingsActivity.saveToGalleryPeerRow;
                                    if (b5 != i10) {
                                        i11 = dataSettingsActivity.saveToGalleryChannelsRow;
                                        if (b5 != i11) {
                                            i12 = dataSettingsActivity.resetDownloadRow;
                                            if (b5 != i12) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 6:
                if (km8.G(3)[na9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = na9Var.b();
                yi6 yi6Var = (yi6) obj;
                if (b6 == yi6Var.c || b6 == yi6Var.d || b6 == yi6Var.e || b6 == yi6Var.f || b6 == yi6Var.h || b6 == yi6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = na9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = na9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i13 = passcodeActivity.fingerprintRow;
                if (b8 != i13) {
                    i14 = passcodeActivity.autoLockRow;
                    if (b8 != i14 && b8 != passcodeActivity.O) {
                        i15 = passcodeActivity.changePasscodeRow;
                        if (b8 != i15) {
                            i16 = passcodeActivity.disablePasscodeRow;
                            if (b8 != i16 && b8 != passcodeActivity.K && b8 != passcodeActivity.L) {
                            }
                        }
                    }
                }
                break;
            case 12:
                jb8 jb8Var = (jb8) obj;
                if (jb8Var.K == null) {
                    if (TextUtils.isEmpty(jb8Var.w)) {
                        if (na9Var.f != 3) {
                        }
                    } else if (na9Var.b() >= jb8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = na9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (na9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (na9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        vna vnaVar;
        vna vnaVar2;
        vna vnaVar3;
        vna vnaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        vnaVar = ((e) proxyListActivity).simpleActionBar;
        boolean z = vnaVar.z();
        if (size <= 0) {
            if (z) {
                vnaVar2 = ((e) proxyListActivity).simpleActionBar;
                vnaVar2.y();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        vnaVar3 = ((e) proxyListActivity).simpleActionBar;
        vnaVar3.H(size, z);
        if (z) {
            return;
        }
        vnaVar4 = ((e) proxyListActivity).simpleActionBar;
        vnaVar4.L();
        int i2 = proxyListActivity.n;
        n(i2, proxyListActivity.r - i2, 2);
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.F.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    public final void P(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        jha jhaVar = (jha) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(jhaVar)) {
            arrayList.remove(jhaVar);
        } else {
            arrayList.add(jhaVar);
        }
        h(i, 1);
        E();
    }

    @Override // r99
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((g72) obj).R0;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((ch4) obj).h.size();
            case 5:
                int size = ((xh4) obj).u1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((hm4) obj).F.size();
            case 7:
                return ((yi6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((u98) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.f);
                }
                return 0;
            case 11:
                return ((ab8) obj).G;
            case 12:
                jb8 jb8Var = (jb8) obj;
                ArrayList arrayList = jb8Var.n;
                ArrayList arrayList2 = jb8Var.f;
                hp6 hp6Var = jb8Var.K;
                if (hp6Var != null) {
                    return hp6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!jb8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(jb8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ef8 ef8Var = photoViewer.d;
                if (ef8Var == null || ef8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return me6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((qhb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((llc) obj).h.size();
        }
    }

    @Override // r99
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((ch4) obj).m0.get(i);
                break;
            case 11:
            case 12:
                return i;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                i3 = proxyListActivity.proxyAddRow;
                if (i == i3) {
                    return -3L;
                }
                i4 = proxyListActivity.useProxyRow;
                if (i == i4) {
                    return -4L;
                }
                if (i == proxyListActivity.h) {
                    return -6L;
                }
                if (i == proxyListActivity.E) {
                    return -8L;
                }
                if (i == proxyListActivity.w) {
                    return -9L;
                }
                if (i == proxyListActivity.x) {
                    return -10L;
                }
                if (i == proxyListActivity.y) {
                    return -11L;
                }
                if (i < proxyListActivity.n || i >= proxyListActivity.r) {
                    return -7L;
                }
                return ((jha) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((qhb) this.d).x == null) {
                    return 0L;
                }
                return ((kt6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((ilc) ((llc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // r99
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
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                return i == 2 ? 2 : 3;
            case 1:
                g72 g72Var = (g72) obj;
                if (i == g72Var.C0 || i == g72Var.G0 || i == g72Var.H0 || i == g72Var.D0 || i == g72Var.E0 || i == g72Var.F0 || i == g72Var.I0 || i == g72Var.N0.b || i == g72Var.O0.b) {
                    return 10;
                }
                if (i == g72Var.m0 || i == g72Var.t0 || i == g72Var.x0 || i == g72Var.p0) {
                    return 0;
                }
                if (i == g72Var.s0) {
                    return 1;
                }
                if (i == g72Var.w0 || i == g72Var.y0 || i == g72Var.r0 || i == g72Var.L0) {
                    return 2;
                }
                if (i == g72Var.v0 || i == g72Var.J0 || i == g72Var.M0) {
                    return 3;
                }
                if (i == g72Var.n0) {
                    return 4;
                }
                if (i == g72Var.o0) {
                    return 11;
                }
                if (i == g72Var.q0) {
                    return 7;
                }
                if (i == g72Var.z0 || i == g72Var.A0 || i == g72Var.K0) {
                    return 6;
                }
                if (i == g72Var.B0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i2 = dataAutoDownloadActivity.autoDownloadRow;
                if (i == i2) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                i3 = dataAutoDownloadActivity.usageProgressRow;
                if (i == i3) {
                    return 3;
                }
                i4 = dataAutoDownloadActivity.photosRow;
                if (i != i4) {
                    i5 = dataAutoDownloadActivity.videosRow;
                    if (i != i5) {
                        i6 = dataAutoDownloadActivity.filesRow;
                        if (i != i6) {
                            i7 = dataAutoDownloadActivity.storiesRow;
                            if (i != i7) {
                                return 5;
                            }
                        }
                    }
                }
                return 4;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.O || i == dataSettingsActivity.Q || i == dataSettingsActivity.M || i == dataSettingsActivity.R || i == dataSettingsActivity.T) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.N || i == 0 || i == dataSettingsActivity.P || i == dataSettingsActivity.J || i == dataSettingsActivity.S) {
                    return 2;
                }
                if (i == dataSettingsActivity.F || i == dataSettingsActivity.E || i == dataSettingsActivity.G || i == dataSettingsActivity.H || i == dataSettingsActivity.K || i == dataSettingsActivity.L) {
                    return 3;
                }
                if (i == dataSettingsActivity.I) {
                    return 4;
                }
                if (i != dataSettingsActivity.e && i != dataSettingsActivity.h && i != dataSettingsActivity.f) {
                    i8 = dataSettingsActivity.saveToGalleryGroupsRow;
                    if (i != i8) {
                        i9 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i != i9) {
                            i10 = dataSettingsActivity.saveToGalleryChannelsRow;
                            if (i != i10) {
                                return (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) ? 6 : 1;
                            }
                        }
                    }
                }
                return 5;
            case 4:
            case 5:
                return 0;
            case 6:
                return km8.F(((zl4) ((hm4) obj).F.get(i)).b);
            case 7:
                yi6 yi6Var = (yi6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == yi6Var.c || i == yi6Var.d || i == yi6Var.e || i == yi6Var.f || i == yi6Var.h) {
                    return 1;
                }
                if (i == yi6Var.n) {
                    return 2;
                }
                return i == yi6Var.r ? 3 : 4;
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i == notificationsSettingsActivity.L || i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.T || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.O || i == notificationsSettingsActivity.F || i == notificationsSettingsActivity.y || i == notificationsSettingsActivity.r) {
                    return 0;
                }
                i11 = notificationsSettingsActivity.inappSoundRow;
                if (i != i11) {
                    i12 = notificationsSettingsActivity.inappVibrateRow;
                    if (i != i12 && i != notificationsSettingsActivity.x) {
                        i13 = notificationsSettingsActivity.inappPreviewRow;
                        if (i != i13) {
                            i14 = notificationsSettingsActivity.contactJoinedRow;
                            if (i != i14) {
                                i15 = notificationsSettingsActivity.pinnedMessageRow;
                                if (i != i15 && i != notificationsSettingsActivity.w) {
                                    i16 = notificationsSettingsActivity.badgeNumberMutedRow;
                                    if (i != i16) {
                                        i17 = notificationsSettingsActivity.badgeNumberMessagesRow;
                                        if (i != i17) {
                                            i18 = notificationsSettingsActivity.badgeNumberShowRow;
                                            if (i != i18) {
                                                i19 = notificationsSettingsActivity.inappPriorityRow;
                                                if (i != i19) {
                                                    i20 = notificationsSettingsActivity.inchatSoundRow;
                                                    if (i != i20 && i != notificationsSettingsActivity.Q) {
                                                        i21 = notificationsSettingsActivity.accountsAllRow;
                                                        if (i != i21) {
                                                            i22 = notificationsSettingsActivity.resetNotificationsRow;
                                                            if (i == i22) {
                                                                return 2;
                                                            }
                                                            i23 = notificationsSettingsActivity.privateRow;
                                                            if (i != i23) {
                                                                i24 = notificationsSettingsActivity.groupRow;
                                                                if (i != i24) {
                                                                    i25 = notificationsSettingsActivity.channelsRow;
                                                                    if (i != i25) {
                                                                        i26 = notificationsSettingsActivity.storiesRow;
                                                                        if (i != i26) {
                                                                            i27 = notificationsSettingsActivity.reactionsRow;
                                                                            if (i != i27) {
                                                                                if (i == notificationsSettingsActivity.K || i == notificationsSettingsActivity.E || i == notificationsSettingsActivity.M || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.G || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.U) {
                                                                                    return 4;
                                                                                }
                                                                                return i != notificationsSettingsActivity.s ? 5 : 6;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return 3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return 1;
            case 9:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i28 = passcodeActivity.fingerprintRow;
                if (i != i28 && i != passcodeActivity.O && i != passcodeActivity.L && i != passcodeActivity.K) {
                    i29 = passcodeActivity.changePasscodeRow;
                    if (i != i29) {
                        i30 = passcodeActivity.autoLockRow;
                        if (i != i30) {
                            i31 = passcodeActivity.disablePasscodeRow;
                            if (i != i31) {
                                if (i == passcodeActivity.I || i == passcodeActivity.P || i == passcodeActivity.H || i == passcodeActivity.M) {
                                    return 2;
                                }
                                if (i == passcodeActivity.N || i == passcodeActivity.J) {
                                    return 3;
                                }
                                if (i == 0) {
                                    return 4;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return 0;
            case 10:
                return 0;
            case 11:
                ab8 ab8Var = (ab8) obj;
                return (i == ab8Var.E || i == ab8Var.F) ? 1 : 0;
            case 12:
                jb8 jb8Var = (jb8) obj;
                ArrayList arrayList = jb8Var.f;
                if (jb8Var.Z) {
                    return 2;
                }
                if (jb8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != jb8Var.n.size() ? 3 : 4;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 13:
                return 0;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                i32 = proxyListActivity.proxyAddRow;
                if (i == i32 || i == proxyListActivity.E) {
                    return 1;
                }
                i33 = proxyListActivity.useProxyRow;
                if (i == i33 || i == proxyListActivity.w) {
                    return 3;
                }
                if (i == proxyListActivity.h) {
                    return 2;
                }
                if (i != proxyListActivity.x) {
                    return (i < proxyListActivity.n || i >= proxyListActivity.r) ? 4 : 5;
                }
                return 6;
            case 15:
                return i != 0 ? 0 : 1;
            case 16:
            default:
                return super.d(i);
            case 17:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 18:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0654  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        int i2;
        boolean z;
        String G;
        int i3;
        int i4;
        int i5;
        int i6;
        String M0;
        int i7;
        int i8;
        uq3 o;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String M02;
        int i23;
        int i24;
        uq3 o2;
        int i25;
        boolean z2;
        boolean z3;
        int i26;
        boolean z4;
        int i27;
        String str;
        CharSequence charSequence;
        int i28;
        int i29;
        String M03;
        int i30;
        CharSequence c;
        int i31;
        boolean a;
        CharSequence charSequence2;
        int i32;
        hnb hnbVar;
        int i33;
        klc klcVar;
        byte b = this.c;
        Object obj = this.d;
        char c2 = 4;
        Object obj2 = this.e;
        r8 = false;
        r8 = false;
        boolean z5 = false;
        int i34 = 0;
        int i35 = 0;
        r8 = false;
        boolean z6 = false;
        boolean z7 = true;
        switch (b) {
            case 0:
                i2 = ((e) ((ur9) obj2)).currentAccount;
                boolean w0 = MediaController.w0(i2);
                int i36 = na9Var.f;
                View view = na9Var.a;
                if (i36 == 0) {
                    ((kg5) view).setText(sc6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((lnb) view).f(sc6.M0(2131753903, null), w0, false);
                    break;
                } else if (i36 == 2) {
                    gpb gpbVar = (gpb) view;
                    gpbVar.setEnabled(w0);
                    gpbVar.c(sc6.M0(2131753907, null), sc6.M0(((e30) mkd.c.a()) == e30.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((xnb) view).setText(sc6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                g72 g72Var = (g72) obj2;
                boolean z8 = g72Var.f0;
                tfc tfcVar = g72Var.N0;
                tfc tfcVar2 = g72Var.O0;
                kqb kqbVar = g72Var.a;
                boolean z9 = g72Var.n;
                int i37 = na9Var.f;
                View view2 = na9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        zj8 zj8Var = (zj8) view2;
                                        zj8Var.setDivider(false);
                                        if (i == g72Var.C0) {
                                            zj8Var.a(sc6.M0(2131746843, null), sc6.M0(2131746842, null), nm5.c, R.drawable.filled_poll_view_24, !g72Var.b0);
                                        } else {
                                            if (i == g72Var.G0) {
                                                zj8Var.a(sc6.M0(2131746868, null), sc6.M0(2131746867, null), nm5.f, R.drawable.filled_poll_multiple_24, g72Var.c0);
                                            } else if (i == g72Var.E0) {
                                                zj8Var.a(sc6.M0(2131746866, null), sc6.M0(2131746865, null), nm5.w, R.drawable.filled_poll_revote_24, g72Var.S);
                                            } else if (i == g72Var.D0) {
                                                zj8Var.a(sc6.M0(2131746870, null), sc6.M0(2131746869, null), nm5.s, R.drawable.filled_poll_add_24, g72Var.U);
                                            } else if (i == g72Var.F0) {
                                                zj8Var.a(sc6.M0(2131746841, null), sc6.M0(2131746840, null), nm5.h, R.drawable.filled_poll_shuffle_24, g72Var.T);
                                            } else if (i == g72Var.H0) {
                                                zj8Var.a(sc6.M0(2131746845, null), sc6.M0(2131746844, null), nm5.n, R.drawable.filled_poll_correct_24, g72Var.d0);
                                            } else if (i == tfcVar2.b) {
                                                zj8Var.a(sc6.M0(2131746856, null), sc6.M0(2131746855, null), nm5.e, R.drawable.filled_location, tfcVar2.a);
                                            } else if (i == tfcVar.b) {
                                                zj8Var.a(sc6.M0(2131746848, null), sc6.M0(2131746847, null), nm5.d, R.drawable.msg_folders_groups, tfcVar.a);
                                            } else if (i == g72Var.I0) {
                                                zj8Var.a(sc6.M0(2131746854, null), sc6.M0(2131746853, null), nm5.r, R.drawable.filled_poll_deadline_24, (g72Var.V == 0 && g72Var.W == 0) ? false : true);
                                                zj8Var = zj8Var;
                                                zj8Var.setDivider((g72Var.V == 0 && g72Var.W == 0) ? false : true);
                                            }
                                            zj8Var = zj8Var;
                                        }
                                        if (i == g72Var.H0) {
                                            zj8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == g72Var.D0) {
                                            Switch checkBox = zj8Var.getCheckBox();
                                            if (!g72Var.d0 && !g72Var.b0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            zj8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                hnb hnbVar2 = (hnb) view2;
                                if (i == g72Var.M0) {
                                    String M04 = sc6.M0(2131746864, null);
                                    ArrayList arrayList = g72Var.Q0;
                                    if (arrayList.isEmpty()) {
                                        G = sc6.M0(2131745531, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = sc6.i0(2131750473, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = sc6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    hnbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == g72Var.J0) {
                                    g72Var.T(hnbVar2, false);
                                    break;
                                } else {
                                    hnbVar2.g(-1, pqb.Zl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int v0 = pqb.v0(pqb.N6, kqbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.k7, kqbVar), mode));
                                    g72Var.o1 = drawable;
                                    g72Var.p1 = drawable2;
                                    hnbVar2.p(sc6.M0(z9 ? 2131743713 : 2131754464, null), new in2(drawable, drawable2), false);
                                    hnbVar2.x = 20;
                                    hnbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            xnb xnbVar = (xnb) view2;
                            xnbVar.setFixedSize(0);
                            new in2(new ColorDrawable(pqb.v0(pqb.a7, kqbVar)), pqb.W0(context, R.drawable.greydivider_bottom, pqb.b7)).x = true;
                            if (i == g72Var.r0) {
                                xnbVar.setText(sc6.M0(2131754465, null));
                                break;
                            } else if (i == g72Var.y0) {
                                xnbVar.setFixedSize(12);
                                xnbVar.setText(null);
                                break;
                            } else {
                                int i38 = g72Var.K - g72Var.N;
                                if (i38 <= 0) {
                                    xnbVar.setText(sc6.M0(z9 ? 2131743753 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    xnbVar.setText(sc6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == g72Var.L0) {
                                    xnbVar.setText(sc6.M0(2131746857, null));
                                    break;
                                } else {
                                    xnbVar.setText(sc6.a0(null, null, 2131754463, sc6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        lnb lnbVar = (lnb) view2;
                        if (i == g72Var.z0) {
                            lnbVar.f(sc6.M0(2131743738, null), g72Var.g0, g72Var.A0 != -1);
                            lnbVar.e(null, true);
                            break;
                        } else if (i == g72Var.A0) {
                            lnbVar.f(sc6.M0(2131743737, null), g72Var.h0, false);
                            lnbVar.e(null, true);
                            break;
                        } else if (i == g72Var.K0) {
                            lnbVar.f(sc6.M0(2131746858, null), g72Var.a0, false);
                            lnbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    kg5 kg5Var = (kg5) view2;
                    if (i == g72Var.m0) {
                        kg5Var.getTextView().setGravity(19);
                        kg5Var.setText(sc6.M0(z9 ? 2131743699 : 2131746884, null));
                        break;
                    } else if (i == g72Var.p0) {
                        kg5Var.getTextView().setGravity(19);
                        kg5Var.setText(sc6.M0(2131754466, null));
                        break;
                    } else {
                        kg5Var.getTextView().setGravity((sc6.a0 ? 5 : 3) | 16);
                        if (i == g72Var.t0) {
                            if (z8) {
                                kg5Var.setText(sc6.M0(2131746166, null));
                                break;
                            } else {
                                kg5Var.setText(sc6.M0(z9 ? 2131743717 : 2131754231, null));
                                break;
                            }
                        } else if (i == g72Var.x0) {
                            kg5Var.setText(sc6.M0(2131745215, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                uq3 uq3Var = dataAutoDownloadActivity.H;
                int i40 = na9Var.f;
                View view3 = na9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    xnb xnbVar2 = (xnb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        xnbVar2.setText(sc6.M0(2131753828, null));
                                        xnbVar2.setFixedSize(0);
                                        xnbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                xnbVar2.setText(sc6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                xnbVar2.setText(sc6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                xnbVar2.setText(sc6.M0(2131753806, null));
                                            }
                                            xnbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            xnbVar2.setText(null);
                                            xnbVar2.setFixedSize(12);
                                            xnbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                pq7 pq7Var = (pq7) view3;
                                pq7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = sc6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = sc6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = sc6.M0(2131753794, null);
                                            pq7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = sc6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = vq3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = vq3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = vq3.q(i8).o();
                                }
                                long j = o.b[vq3.x(i7)];
                                StringBuilder sb = new StringBuilder();
                                i10 = dataAutoDownloadActivity.storiesRow;
                                if (i != i10) {
                                    i11 = 0;
                                    int i41 = 0;
                                    while (true) {
                                        int[] iArr = o.a;
                                        if (i41 < iArr.length) {
                                            if ((iArr[i41] & i7) != 0) {
                                                if (sb.length() != 0) {
                                                    sb.append(", ");
                                                }
                                                if (i41 == 0) {
                                                    sb.append(sc6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(sc6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(sc6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(sc6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(sc6.M0(2131753811, null));
                                            } else {
                                                sb.append(sc6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, gl.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(sc6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(sc6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(sc6.a0("AutoDownloadOnUpToFor", null, 2131753805, gl.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(sc6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(sc6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    pq7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                pq7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.p0((mpa) view3);
                            break;
                        }
                    } else {
                        kg5 kg5Var2 = (kg5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            kg5Var2.setText(sc6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            kg5Var2.setText(sc6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    lnb lnbVar2 = (lnb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        lnbVar2.setDrawCheckRipple(true);
                        lnbVar2.f(sc6.M0(2131753815, null), uq3Var.g, false);
                        lnbVar2.setTag(Integer.valueOf(uq3Var.g ? pqb.f6 : pqb.e6));
                        nrb.h(uq3Var.g ? pqb.f6 : pqb.e6, null, lnbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = na9Var.f;
                View view4 = na9Var.a;
                switch (i42) {
                    case 1:
                        gpb gpbVar2 = (gpb) view4;
                        gpbVar2.setCanDisable(false);
                        nrb.X(gpbVar2.getTextView(), pqb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            gpbVar2.setIcon(0);
                            int i43 = ce7.e1().getInt("VoipDataSaving", pnc.c());
                            gpbVar2.c(sc6.M0(2131742873, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : sc6.M0(2131743440, null) : sc6.M0(2131743443, null) : sc6.M0(2131743441, null) : sc6.M0(2131743442, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                gpbVar2.setIcon(0);
                                gpbVar2.b(sc6.M0(2131746320, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    gpbVar2.setIcon(0);
                                    gpbVar2.setCanDisable(true);
                                    nrb.X(gpbVar2.getTextView(), pqb.p7, null);
                                    gpbVar2.b(sc6.M0(2131745830, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        gpbVar2.setIcon(0);
                                        gpbVar2.b(sc6.M0(2131746562, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        kg5 kg5Var3 = (kg5) view4;
                        if (i == dataSettingsActivity.d) {
                            kg5Var3.setText(sc6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            kg5Var3.setText(sc6.M0(2131751633, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            kg5Var3.setText(sc6.M0(2131752569, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            kg5Var3.setText(sc6.M0(2131746330, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            kg5Var3.setText(sc6.M0(2131744083, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            kg5Var3.setText(sc6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            kg5Var3.setText(sc6.M0(2131745638, null));
                            break;
                        }
                        break;
                    case 3:
                        lnb lnbVar3 = (lnb) view4;
                        if (i == dataSettingsActivity.E) {
                            lnbVar3.f(sc6.M0(2131751101, null), kha.x0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                lnbVar3.f("(beta only) Show MKV as Video", kha.z0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                lnbVar3.f("(beta only) Stream All Videos", kha.y0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = sc6.M0(2131753750, null);
                                boolean z11 = kha.a;
                                lnbVar3.f(M05, l96.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = sc6.M0(2131753748, null);
                                boolean z12 = kha.a;
                                lnbVar3.f(M06, l96.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        xnb xnbVar3 = (xnb) view4;
                        if (i == dataSettingsActivity.I) {
                            xnbVar3.setText(sc6.M0(2131751115, null));
                            break;
                        }
                        break;
                    case 5:
                        pq7 pq7Var2 = (pq7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = sc6.M0(2131745639, null);
                            tv9 tv9Var = c1f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = tv9Var.c(i32);
                            a = c1f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = sc6.M0(2131745646, null);
                                tv9 tv9Var2 = c1f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = tv9Var2.c(i31);
                                a = c1f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = sc6.M0(2131745648, null);
                                    tv9 tv9Var3 = c1f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = tv9Var3.c(i30);
                                    z3 = c1f.c.a();
                                    z2 = false;
                                    str = M03;
                                    charSequence = c;
                                    o2 = null;
                                    if (o2 == null) {
                                        long[] jArr = o2.b;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i44 = 0;
                                        boolean z13 = false;
                                        int i45 = 0;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        while (true) {
                                            int[] iArr2 = o2.a;
                                            char c3 = c2;
                                            boolean z16 = z13;
                                            if (i44 < iArr2.length) {
                                                if (!z13) {
                                                    z16 = z13;
                                                    if ((iArr2[i44] & 1) != 0) {
                                                        i45++;
                                                        z16 = true;
                                                    }
                                                }
                                                if (!z14 && (iArr2[i44] & 4) != 0) {
                                                    i45++;
                                                    z14 = true;
                                                }
                                                if (!z15 && (iArr2[i44] & 8) != 0) {
                                                    i45++;
                                                    z15 = true;
                                                }
                                                i44++;
                                                c2 = c3;
                                                z13 = z16;
                                                z14 = z14;
                                                z15 = z15;
                                            } else {
                                                if (!o2.g || i45 == 0) {
                                                    sb2.append(sc6.M0(2131747920, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(sc6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(sc6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", gl.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(sc6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", gl.j0(jArr[vq3.x(8)], true, false)));
                                                    }
                                                }
                                                if ((z13 || z14 || z15) && z3) {
                                                    z6 = true;
                                                }
                                                z3 = z6;
                                                charSequence2 = sb2;
                                            }
                                        }
                                    } else {
                                        charSequence2 = charSequence;
                                    }
                                    pq7Var2.setAnimationsEnabled(true);
                                    pq7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = sc6.M0(2131742507, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = vq3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = vq3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = sc6.M0(2131742509, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = vq3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = vq3.q(i27).p();
                                    } else {
                                        M02 = sc6.M0(2131742508, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = vq3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = vq3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        pq7Var2.setAnimationsEnabled(true);
                                        pq7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    pq7Var2.setAnimationsEnabled(true);
                                    pq7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                }
                            }
                        }
                        z3 = a;
                        z2 = true;
                        str = M03;
                        charSequence = c;
                        o2 = null;
                        if (o2 == null) {
                        }
                        pq7Var2.setAnimationsEnabled(true);
                        pq7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        hnb hnbVar3 = (hnb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                hnbVar3.r(sc6.M0(2131744465, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                hnbVar = hnbVar3;
                                hnbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                hnbVar = hnbVar3;
                                String M07 = sc6.M0(2131744465, null);
                                long j2 = dataSettingsActivity.Y;
                                hnbVar.r(M07, j2 <= 0 ? "" : gl.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                hnbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            hnbVar = hnbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                o4b c4 = o4b.c(i33);
                                hnbVar.r(sc6.M0(2131748044, null), gl.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(kha.e0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(kha.e0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    hnbVar.r(sc6.M0(2131744469, null), sc6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748934 : 2131745560, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                hnbVar = hnbVar;
                            }
                        }
                        hnbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                ah4 ah4Var = (ah4) na9Var.a;
                int id = ah4Var.b != null ? ah4Var.getId() : -1;
                yg4 yg4Var = (yg4) ((ch4) obj2).h.get(i);
                ah4Var.b = yg4Var;
                ah4Var.e = i;
                ah4Var.setContentDescription(yg4Var.b);
                ah4Var.requestLayout();
                boolean z18 = ah4Var.n;
                yg4 yg4Var2 = ah4Var.b;
                if (z18 != (yg4Var2 != null && yg4Var2.g)) {
                    gm.release(ah4Var, ah4Var.r);
                    gm.release(ah4Var, ah4Var.P);
                    gm.release(ah4Var, ah4Var.R);
                    gm.release(ah4Var, ah4Var.T);
                    if (ah4Var.m0) {
                        ah4Var.r = gm.update(ah4Var.b.g ? 26 : 0, ah4Var, ah4Var.r, ah4Var.s);
                        ah4Var.P = gm.update(ah4Var.b.g ? 26 : 0, ah4Var, ah4Var.P, ah4Var.Q);
                        ah4Var.R = gm.update(ah4Var.b.g ? 26 : 0, ah4Var, ah4Var.R, ah4Var.S);
                        ah4Var.T = gm.update(ah4Var.b.g ? 26 : 0, ah4Var, ah4Var.T, ah4Var.U);
                    }
                    ah4Var.n = ah4Var.b.g;
                }
                if (id != ah4Var.getId()) {
                    ah4Var.l0 = ah4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                hx0 hx0Var = (hx0) na9Var.a;
                xh4 xh4Var = (xh4) obj2;
                ArrayList arrayList2 = xh4Var.v1;
                ArrayList arrayList3 = xh4Var.u1;
                if (i < arrayList3.size()) {
                    nrb.s(hx0Var.getImageView(), pqb.J5, null, PorterDuff.Mode.MULTIPLY);
                    id7 id7Var = (id7) arrayList3.get(i);
                    nrb.X(hx0Var.getTextView(), pqb.j5, null);
                    int i46 = id7Var.g;
                    int i47 = ce7.t5;
                    int i48 = i46 & 31;
                    hx0Var.a(y57.A5(yv3.m(id7Var.b, hx0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), id7Var.c, hx0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new oo4(xh4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, id7Var.m), false);
                    hx0Var.getTextView().setEmojiColor(pqb.v0(pqb.Fi, xh4Var.J0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!id7Var.a(k5.a(xh4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    hx0Var.setChecked(z7);
                    break;
                } else {
                    hx0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = hx0Var.getImageView();
                    int i50 = pqb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    nrb.x(imageView, drawable3, i50, null, mode2);
                    nrb.x(hx0Var.getImageView(), drawable4, pqb.k7, null, mode2);
                    in2 in2Var = new in2(drawable3, drawable4);
                    nrb.X(hx0Var.getTextView(), pqb.q6, null);
                    hx0Var.a(sc6.M0(2131751673, null), 0, in2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = na9Var.a;
                zl4 zl4Var = (zl4) ((hm4) obj2).F.get(i);
                int i51 = zl4Var.b;
                qn qnVar = zl4Var.f;
                String str2 = zl4Var.a;
                int F = km8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            gm4 gm4Var = (gm4) view5;
                            gm4Var.f = str2.toString();
                            gm4Var.d = ((Float) qnVar.get(null)).floatValue();
                            gm4Var.b = zl4Var.d;
                            gm4Var.c = zl4Var.e;
                            gm4Var.e = qnVar;
                            gm4Var.invalidate();
                            break;
                        }
                    } else {
                        kg5 kg5Var4 = (kg5) view5;
                        kg5Var4.setTextColor(pqb.w0(null, pqb.L6, false));
                        kg5Var4.setText(str2);
                        break;
                    }
                } else {
                    ad adVar = (ad) view5;
                    adVar.setTextColor(pqb.w0(null, pqb.j5, false));
                    adVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                yi6 yi6Var = (yi6) obj2;
                int i52 = na9Var.f;
                View view6 = na9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                xnb xnbVar4 = (xnb) view6;
                                if (i == yi6Var.s) {
                                    xnbVar4.setText(sc6.M0(2131748488, null));
                                    break;
                                }
                            }
                        } else {
                            gpb gpbVar3 = (gpb) view6;
                            if (i == yi6Var.r) {
                                nrb.X(gpbVar3.getTextView(), pqb.p7, null);
                                gpbVar3.b(sc6.M0(2131748487, null), false);
                                break;
                            }
                        }
                    } else {
                        snb snbVar = (snb) view6;
                        if (i == yi6Var.c) {
                            snbVar.b(R.drawable.msg_contact_add, sc6.M0(2131754461, null), sc6.M0(2131754460, null), true);
                            break;
                        } else if (i == yi6Var.d) {
                            snbVar.b(R.drawable.msg_permissions, sc6.M0(2131745241, null), sc6.M0(2131745240, null), true);
                            break;
                        } else if (i == yi6Var.e) {
                            snbVar.b(R.drawable.msg_clearcache, sc6.M0(2131752055, null), sc6.M0(2131752051, null), true);
                            break;
                        } else if (i == yi6Var.f) {
                            snbVar.b(R.drawable.msg_newphone, sc6.M0(2131752510, null), sc6.M0(2131752509, null), true);
                            break;
                        } else if (i == yi6Var.h) {
                            snbVar.b(R.drawable.msg_help, sc6.M0(2131751740, null), sc6.M0(2131751739, null), false);
                            break;
                        }
                    }
                } else {
                    kg5 kg5Var5 = (kg5) view6;
                    if (i == 0) {
                        kg5Var5.setText(sc6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(na9Var, i);
                break;
            case 9:
                H(na9Var, i);
                break;
            case 10:
                mb8 mb8Var = (mb8) na9Var.a;
                u98 u98Var = (u98) obj2;
                mb8Var.setAlbumsCount(u98Var.f);
                while (true) {
                    byte b2 = u98Var.f;
                    if (i34 >= b2) {
                        mb8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < u98Var.d.size()) {
                            mb8Var.a(i34, (hp6) u98Var.d.get(i53));
                        } else {
                            mb8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(na9Var, i);
                break;
            case 12:
                J(na9Var, i);
                break;
            case 13:
                K(na9Var, i);
                break;
            case 14:
                L(na9Var, i);
                break;
            case 15:
                M(na9Var, i);
                break;
            case 16:
                N(na9Var, i);
                break;
            case 17:
                O(na9Var, i);
                break;
            default:
                jlc jlcVar = (jlc) na9Var.a;
                llc llcVar = (llc) obj2;
                ilc ilcVar = (ilc) llcVar.h.get(i);
                jlcVar.a = ilcVar;
                jlcVar.setContentDescription(ilcVar.b);
                jlcVar.setAlpha(1.0f);
                jlcVar.requestLayout();
                if (llcVar.n0 && (klcVar = llcVar.E) != null && klcVar.A(i)) {
                    z5 = true;
                }
                jlcVar.setReordering(z5);
                break;
        }
    }

    @Override // r99
    public final void u(na9 na9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = na9Var.f;
                View view = na9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    nz8 nz8Var = (nz8) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != nz8Var.h) {
                        nz8Var.h = contains;
                        nz8Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        nz8Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (na9Var.f != 3 || !list.contains(0)) {
                    t(na9Var, i);
                    break;
                } else {
                    lnb lnbVar = (lnb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            lnbVar.setChecked(kha.W0);
                            break;
                        }
                    } else {
                        lnbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.u(na9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [a72] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        View kg5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        View kg5Var2;
        kqb kqbVar;
        kqb kqbVar2;
        kqb kqbVar3;
        kqb kqbVar4;
        kqb kqbVar5;
        View lnbVar;
        ja8 ja8Var;
        ViewGroup viewGroup2;
        View efaVar;
        FrameLayout frameLayout3;
        byte b = this.c;
        byte b2 = 6;
        byte b3 = 4;
        Object obj = this.e;
        final byte b4 = 2;
        final byte b5 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    frameLayout = new kg5(context);
                } else if (i == 1) {
                    frameLayout = new lnb(context);
                } else if (i == 2) {
                    gpb gpbVar = new gpb(context);
                    gpbVar.setCanDisable(true);
                    frameLayout = gpbVar;
                } else {
                    frameLayout = new xnb(context);
                }
                frameLayout.setLayoutParams(new z99(-1, -2));
                return new v89(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                g72 g72Var = (g72) obj;
                boolean z = g72Var.n;
                kqb kqbVar6 = g72Var.a;
                switch (i) {
                    case 0:
                        i2 = -2;
                        kg5Var = new kg5((Context) obj2, pqb.L6, 21, 15, false, g72Var.a);
                        break;
                    case 1:
                        i2 = -2;
                        View efaVar2 = new efa(context2, (ck9) null);
                        new in2(new ColorDrawable(pqb.v0(pqb.a7, kqbVar6)), pqb.W0(context2, R.drawable.greydivider, pqb.b7)).x = true;
                        kg5Var = efaVar2;
                        break;
                    case 2:
                        i2 = -2;
                        kg5Var = new xnb(context2, kqbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        kg5Var = new hnb(context2, kqbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        b72 b72Var = new b72(this, (Context) obj2, g72Var.J ? 1 : 0, g72Var.a, i);
                        if (i == 11 && !z) {
                            b72Var.setTextRight(98);
                            aj8 b6 = b72Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b6.setOnClickListener(new View.OnClickListener(this) { // from class: a72
                                public final /* synthetic */ s20 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b7 = z2;
                                    s20 s20Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((g72) s20Var.e).d0(-2);
                                            break;
                                        case 1:
                                            ((g72) s20Var.e).d0(-3);
                                            break;
                                        default:
                                            ((g72) s20Var.e).W(view4, (bk8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        b72Var.e();
                        b72Var.setIconsColor(pqb.o7);
                        b72Var.c(new c72(this, b72Var, i));
                        kg5Var = b72Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        e72 e72Var = new e72(this, (Context) obj2, g72Var.J ? 1 : 0, new View.OnClickListener(this) { // from class: a72
                            public final /* synthetic */ s20 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b7 = b4;
                                s20 s20Var = this.b;
                                switch (b7) {
                                    case 0:
                                        ((g72) s20Var.e).d0(-2);
                                        break;
                                    case 1:
                                        ((g72) s20Var.e).d0(-3);
                                        break;
                                    default:
                                        ((g72) s20Var.e).W(view4, (bk8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, g72Var.a);
                        if (!z) {
                            e72Var.setTextRight(ep7.V1);
                            e72Var.b().setOnClickListener(new ub1((Object) this, (Object) e72Var, (byte) 12));
                        }
                        int i4 = pqb.o7;
                        e72Var.setIconsColor(i4);
                        xg2 xg2Var = e72Var.r;
                        if (xg2Var != null) {
                            xg2Var.getCheckBoxBase().i(gl.M(6.0f));
                            CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
                            float f = e72Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        e72Var.getCheckBox().b(-1, i4, pqb.k7);
                        e72Var.c(new qy(this, e72Var, b4));
                        e72Var.setShowNextButton(true);
                        EditTextBoldCursor textView = e72Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, e72Var, b4));
                        textView.setOnKeyListener(new w6(e72Var, b4));
                        view = e72Var;
                        i2 = i3;
                        kg5Var = view;
                        break;
                    case 6:
                        i2 = -2;
                        kg5Var = new lnb(context2, kqbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        d72 d72Var = new d72(this, context2, g72Var.J ? 1 : 0);
                        d72Var.e();
                        if (!z) {
                            d72Var.setTextRight(98);
                            d72Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: a72
                                public final /* synthetic */ s20 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b7 = b5;
                                    s20 s20Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((g72) s20Var.e).d0(-2);
                                            break;
                                        case 1:
                                            ((g72) s20Var.e).d0(-3);
                                            break;
                                        default:
                                            ((g72) s20Var.e).W(view4, (bk8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        d72Var.setIconsColor(pqb.o7);
                        d72Var.c(new qy(this, d72Var, b5));
                        kg5Var = d72Var;
                        break;
                    case 8:
                        i3 = -2;
                        View z62Var = new z62(context2, false ? 1 : 0);
                        z62Var.setTag(-33024);
                        view = z62Var;
                        i2 = i3;
                        kg5Var = view;
                        break;
                    case 9:
                        i3 = -2;
                        View sbVar = new sb(b2, context2, this);
                        sbVar.setTag(-33024);
                        view = sbVar;
                        i2 = i3;
                        kg5Var = view;
                        break;
                    case 10:
                        i3 = -2;
                        zj8 zj8Var = new zj8(context2, kqbVar6);
                        zj8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = zj8Var;
                        i2 = i3;
                        kg5Var = view;
                        break;
                }
                return uv6.h(kg5Var, kg5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    lnb lnbVar2 = new lnb(context3);
                    lnbVar2.d(pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
                    lnbVar2.setTypeface(gl.o());
                    lnbVar2.setHeight(56);
                    view2 = lnbVar2;
                } else if (i == 1) {
                    view2 = new efa(context3, (ck9) null);
                } else if (i == 2) {
                    view2 = new kg5(context3);
                } else if (i != 3) {
                    view2 = i != 4 ? new xnb(context3) : new pq7(context3);
                } else {
                    mpa mpaVar = new mpa(context3, null);
                    mpaVar.setCallback(new qt2(this, (byte) 14));
                    view2 = mpaVar;
                }
                return uv6.h(view2, view2, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View hnbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new hnb(context4) : new pq7(context4) : new xnb(context4) : new lnb(context4) : new kg5(context4, 22) : new gpb(context4) : new efa(context4, (ck9) null);
                return uv6.h(hnbVar, hnbVar, -1, -2);
            case 4:
                return new v89(new ah4((ch4) obj, (Context) obj2));
            case 5:
                hx0 hx0Var = new hx0(0, null, (Activity) obj2);
                hx0Var.setBackground(null);
                hx0Var.setLayoutParams(new z99(-1, -2));
                return new v89(hx0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = km8.F(km8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new kg5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new ad(launchActivity, null);
                } else {
                    gm4 gm4Var = new gm4(launchActivity);
                    gm4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    gm4Var.h = textPaint;
                    textPaint.setTextSize(gl.M(16.0f));
                    f1a f1aVar = new f1a(launchActivity);
                    gm4Var.a = f1aVar;
                    f1aVar.setReportChanges(true);
                    f1aVar.setDelegate(new jj3((Object) gm4Var, (byte) 5));
                    f1aVar.setImportantForAccessibility(2);
                    gm4Var.addView(f1aVar, que.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = gm4Var;
                }
                frameLayout2.setLayoutParams(new z99(-1, -2));
                return new v89(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View kg5Var3 = new kg5(context5);
                    nrb.h(pqb.d6, null, kg5Var3);
                    view3 = kg5Var3;
                } else if (i == 1) {
                    snb snbVar = new snb(context5);
                    snbVar.setMultilineDetail(true);
                    nrb.h(pqb.d6, null, snbVar);
                    view3 = snbVar;
                } else if (i == 2) {
                    view3 = new efa(context5, (ck9) null);
                } else if (i != 3) {
                    view3 = new xnb(context5);
                } else {
                    View gpbVar2 = new gpb(context5);
                    nrb.h(pqb.d6, null, gpbVar2);
                    view3 = gpbVar2;
                }
                return uv6.h(view3, view3, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    kqbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    kg5Var2 = new kg5(context6, kqbVar);
                } else if (i == 1) {
                    kqbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    kg5Var2 = new lnb(context6, kqbVar2);
                } else if (i == 2) {
                    kg5Var2 = new snb(context6);
                } else if (i == 3) {
                    kqbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    kg5Var2 = new pq7((Context) obj2, 21, 64, true, kqbVar3);
                } else if (i == 4) {
                    kg5Var2 = new efa(context6, (ck9) null);
                } else if (i != 5) {
                    kqbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    kg5Var2 = new xnb(context6, kqbVar5);
                } else {
                    kqbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    kg5Var2 = new gpb(0, kqbVar4, context6);
                }
                return new v89(kg5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    lnbVar = new lnb(context7);
                } else if (i == 1) {
                    lnbVar = new gpb(context7);
                } else if (i == 3) {
                    lnbVar = new kg5(context7);
                } else if (i != 4) {
                    lnbVar = new xnb(context7);
                } else {
                    lnbVar = new q08(context7);
                    lnbVar.setTag(-33024);
                }
                return new v89(lnbVar);
            case 10:
                Context context8 = (Context) obj2;
                mb8 mb8Var = new mb8(context8);
                mb8Var.e = new Paint();
                mb8Var.b = new hp6[4];
                mb8Var.a = new kb8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    mb8Var.a[i5] = new kb8(mb8Var, context8);
                    mb8Var.addView(mb8Var.a[i5]);
                    mb8Var.a[i5].setVisibility(4);
                    mb8Var.a[i5].setTag(Integer.valueOf(i5));
                    mb8Var.a[i5].setOnClickListener(new ls7(mb8Var, (byte) 14));
                }
                mb8Var.setDelegate(new t08(this, b3));
                return new v89(mb8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    kqb kqbVar7 = ((ab8) obj).J0;
                    ma8 ma8Var = new ma8(context9);
                    ma8Var.e = new uj7(ma8Var, (byte) 7);
                    TextView textView2 = new TextView(context9);
                    ma8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    ma8Var.addView(textView2, que.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    ma8Var.b = textView3;
                    nrb.X(textView3, pqb.qg, kqbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    ma8Var.addView(textView3, que.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    oa8 oa8Var = new oa8(context9);
                    Paint paint = new Paint();
                    oa8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    oa8Var.b = paint2;
                    oa8Var.c = gl.M(16.0f);
                    oa8Var.d = 0;
                    oa8Var.e = 0.0f;
                    oa8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    ma8Var.c = oa8Var;
                    ma8Var.addView(oa8Var, que.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    ma8Var.setSeekBarDelegate(new t08((Object) this, (byte) 5));
                    ja8Var = ma8Var;
                } else {
                    ja8 ja8Var2 = new ja8(context9);
                    ja8Var2.setOnClickListener(new ls7(this, (byte) 12));
                    ja8Var = ja8Var2;
                }
                return new v89(ja8Var);
            case 12:
                jb8 jb8Var = (jb8) obj;
                boolean z3 = jb8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    ba8 ba8Var = new ba8(context10, null);
                    ba8Var.setDelegate(new gb8(this));
                    ba8Var.getCheckFrame().setVisibility(jb8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = ba8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new z99(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, que.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new mha(1, null, context10);
                } else if (i != 3) {
                    rp3 rp3Var = new rp3(context10, null);
                    rp3Var.setForceDarkTheme(z3);
                    viewGroup2 = rp3Var;
                } else {
                    hnb hnbVar2 = new hnb(23, context10, true);
                    hnbVar2.setLayoutParams(new z99(-1, -2));
                    viewGroup2 = hnbVar2;
                    if (z3) {
                        nrb.W(hnbVar2.a, jb8Var.w0, null);
                        nrb.s(hnbVar2.e, pqb.ih, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = hnbVar2;
                    }
                }
                return new v89(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                ob8 ob8Var = new ob8(context11);
                ob8Var.setWillNotDraw(false);
                de0 de0Var = new de0(context11);
                ob8Var.a = de0Var;
                de0Var.setRoundRadius(gl.M(4.0f));
                ob8Var.addView(de0Var, que.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                ob8Var.b = frameLayout5;
                ob8Var.addView(frameLayout5, que.e(42, 42, 53));
                nb8 nb8Var = new nb8(context11);
                ob8Var.e = nb8Var;
                nb8Var.setWillNotDraw(false);
                nb8Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
                ob8Var.addView(nb8Var, que.e(-1, 16, 83));
                nb8Var.addView(me4.k(context11, R.drawable.ic_video), que.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                ob8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                nb8Var.addView(textView4, que.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                xg2 xg2Var2 = new xg2(24, null, context11);
                ob8Var.c = xg2Var2;
                xg2Var2.setDrawBackgroundAsArc(11);
                xg2Var2.b(pqb.W9, pqb.X9, pqb.V9);
                ob8Var.addView(xg2Var2, que.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                xg2Var2.setVisibility(0);
                ob8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new ls7(this, (byte) 16));
                return new v89(ob8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    efaVar = new efa(context12, (ck9) null);
                } else if (i == 1) {
                    efaVar = new gpb(context12);
                    nrb.h(pqb.d6, null, efaVar);
                } else if (i == 2) {
                    efaVar = new kg5(context12);
                    nrb.h(pqb.d6, null, efaVar);
                } else if (i == 3) {
                    efaVar = new lnb(context12);
                    nrb.h(pqb.d6, null, efaVar);
                } else if (i == 4) {
                    efaVar = new xnb(context12);
                } else if (i != 6) {
                    efaVar = new nz8((ProxyListActivity) obj, context12);
                    nrb.h(pqb.d6, null, efaVar);
                } else {
                    efaVar = new mpa(context12, null);
                    nrb.h(pqb.d6, null, efaVar);
                }
                return uv6.h(efaVar, efaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                pma pmaVar = (pma) obj;
                if (i != 0) {
                    FrameLayout ot8Var = new ot8(context13, r11);
                    ot8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    pmaVar.o1 = textView5;
                    nrb.X(textView5, pqb.J5, pmaVar.J0);
                    pmaVar.o1.setTextSize(1, 14.0f);
                    pmaVar.o1.setGravity(17);
                    pmaVar.o1.setPadding(0, 0, 0, gl.M(8.0f));
                    ot8Var.addView(pmaVar.o1, que.c(40.0f, -1));
                    frameLayout3 = ot8Var;
                } else {
                    frameLayout3 = new mma(54, pmaVar.J0, context13, false);
                }
                return new v89(frameLayout3);
            case 16:
                return new v89(new phb((qhb) obj, ((qhb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View xf3Var = i == 0 ? new xf3(context14, false) : new yb6(context14);
                xf3Var.setLayoutParams(new z99(-1, -2));
                return new v89(xf3Var);
            default:
                return new v89(new jlc((llc) obj, (Context) obj2));
        }
    }

    @Override // r99
    public final void y(na9 na9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                g72 g72Var = (g72) obj;
                kj8 kj8Var = g72Var.n1;
                boolean z = g72Var.n;
                int i2 = na9Var.f;
                View view = na9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                bk8 bk8Var = (bk8) view;
                                bk8Var.setTag(1);
                                CharSequence charSequence = g72Var.Q;
                                bk8Var.o(charSequence != null ? charSequence : "", sc6.M0(2131754467, null), false);
                                bk8Var.setTag(null);
                                if (!z) {
                                    bk8Var.e.a(kj8Var.b(-3), false);
                                }
                                g72Var.h0(na9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = na9Var.b();
                            bk8 bk8Var2 = (bk8) view;
                            bk8Var2.setTag(1);
                            bk8Var2.a.a(g72Var.c0, false);
                            int i3 = b2 - g72Var.u0;
                            bk8Var2.o(g72Var.L[i3], sc6.M0(z ? 2131743700 : 2131747493, null), true);
                            bk8Var2.setTag(null);
                            if (g72Var.l0 == b2) {
                                EditTextBoldCursor textView = bk8Var2.getTextView();
                                textView.requestFocus();
                                gl.F3(textView);
                                g72Var.l0 = -1;
                            }
                            if (!z) {
                                bk8Var2.e.a(kj8Var.b(i3), false);
                            }
                            g72Var.h0(b2, view);
                            break;
                        }
                    } else {
                        bk8 bk8Var3 = (bk8) view;
                        bk8Var3.setTag(1);
                        CharSequence charSequence2 = g72Var.P;
                        bk8Var3.o(charSequence2 != null ? charSequence2 : "", sc6.M0(2131746168, null), false);
                        bk8Var3.setTag(null);
                        bk8Var3.e.a(kj8Var.b(-2), false);
                        g72Var.h0(na9Var.b(), view);
                        break;
                    }
                } else {
                    bk8 bk8Var4 = (bk8) view;
                    bk8Var4.setTag(1);
                    CharSequence charSequence3 = g72Var.O;
                    bk8Var4.o(charSequence3 != null ? charSequence3 : "", sc6.M0(z ? 2131743698 : 2131746167, null), true);
                    bk8Var4.setTag(null);
                    g72Var.h0(na9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (na9Var.f == 3) {
                    lnb lnbVar = (lnb) na9Var.a;
                    int b3 = na9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = kha.a;
                                            lnbVar.setChecked(l96.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = kha.a;
                                        lnbVar.setChecked(l96.e(2048));
                                        break;
                                    }
                                } else {
                                    lnbVar.setChecked(kha.z0);
                                    break;
                                }
                            } else {
                                lnbVar.setChecked(kha.y0);
                                break;
                            }
                        } else {
                            lnbVar.setChecked(kha.x0);
                            break;
                        }
                    } else {
                        lnbVar.setChecked(kha.A0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (na9Var.f == 3) {
                    lnb lnbVar2 = (lnb) na9Var.a;
                    int b4 = na9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            lnbVar2.setChecked(kha.W0);
                            break;
                        }
                    } else {
                        lnbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // r99
    public final void z(na9 na9Var) {
        switch (this.c) {
            case 1:
                g72 g72Var = (g72) this.e;
                int i = na9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((bk8) na9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (g72Var.J) {
                            y62 y62Var = g72Var.y;
                            if (y62Var != null) {
                                y62Var.f();
                            }
                            g72Var.Y(true);
                        }
                        g72Var.h1 = null;
                        textView.clearFocus();
                        gl.u1(textView);
                        break;
                    }
                }
                break;
        }
    }

    public s20(hm4 hm4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = hm4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ s20(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public s20(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
