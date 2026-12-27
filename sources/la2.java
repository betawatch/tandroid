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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class la2 extends on9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public la2(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        pl3 pl3Var = new pl3();
        pl3Var.a = oo6.M0(2131743620, null);
        pl3Var.b = oo6.M0(2131743612, null);
        pl3Var.c = (byte) 0;
        pl3Var.d = (byte) 0;
        pl3Var.e = true;
        pl3Var.f = false;
        pl3Var.g = (byte) 0;
        pl3Var.h = currentTimeMillis;
        pl3Var.i = false;
        pl3Var.j = false;
        pl3Var.k = 2;
        arrayList.add(pl3Var);
        pl3 pl3Var2 = new pl3();
        pl3Var2.a = oo6.M0(2131743619, null);
        pl3Var2.b = oo6.M0(2131743611, null);
        pl3Var2.c = (byte) 1;
        pl3Var2.d = (byte) 2;
        pl3Var2.e = false;
        pl3Var2.f = false;
        pl3Var2.g = (byte) 0;
        pl3Var2.h = currentTimeMillis - 3600;
        pl3Var2.i = false;
        pl3Var2.j = false;
        pl3Var2.k = -1;
        arrayList.add(pl3Var2);
        pl3 pl3Var3 = new pl3();
        pl3Var3.a = oo6.M0(2131743618, null);
        pl3Var3.b = oo6.M0(2131743610, null);
        pl3Var3.c = (byte) 2;
        pl3Var3.d = (byte) 3;
        pl3Var3.e = false;
        pl3Var3.f = true;
        pl3Var3.g = (byte) 0;
        pl3Var3.h = currentTimeMillis - 7200;
        pl3Var3.i = false;
        pl3Var3.j = true;
        pl3Var3.k = -1;
        arrayList.add(pl3Var3);
        pl3 pl3Var4 = new pl3();
        pl3Var4.a = oo6.M0(2131743617, null);
        pl3Var4.b = oo6.M0(2131743609, null);
        pl3Var4.c = (byte) 3;
        pl3Var4.d = (byte) 0;
        pl3Var4.e = false;
        pl3Var4.f = false;
        pl3Var4.g = (byte) 2;
        pl3Var4.h = currentTimeMillis - 10800;
        pl3Var4.i = false;
        pl3Var4.j = false;
        pl3Var4.k = -1;
        arrayList.add(pl3Var4);
        pl3 pl3Var5 = new pl3();
        pl3Var5.a = oo6.M0(2131743616, null);
        pl3Var5.b = oo6.M0(2131743608, null);
        pl3Var5.c = (byte) 4;
        pl3Var5.d = (byte) 0;
        pl3Var5.e = false;
        pl3Var5.f = false;
        pl3Var5.g = (byte) 1;
        pl3Var5.h = currentTimeMillis - 14400;
        pl3Var5.i = false;
        pl3Var5.j = false;
        pl3Var5.k = 2;
        arrayList.add(pl3Var5);
        pl3 pl3Var6 = new pl3();
        pl3Var6.a = oo6.M0(2131743615, null);
        pl3Var6.b = oo6.M0(2131743607, null);
        pl3Var6.c = (byte) 5;
        pl3Var6.d = (byte) 0;
        pl3Var6.e = false;
        pl3Var6.f = false;
        pl3Var6.g = (byte) 0;
        pl3Var6.h = currentTimeMillis - 18000;
        pl3Var6.i = false;
        pl3Var6.j = false;
        pl3Var6.k = -1;
        arrayList.add(pl3Var6);
        pl3 pl3Var7 = new pl3();
        pl3Var7.a = oo6.M0(2131743614, null);
        pl3Var7.b = oo6.M0(2131743606, null);
        pl3Var7.c = (byte) 6;
        pl3Var7.d = (byte) 0;
        pl3Var7.e = false;
        pl3Var7.f = false;
        pl3Var7.g = (byte) 0;
        pl3Var7.h = currentTimeMillis - 21600;
        pl3Var7.i = true;
        pl3Var7.j = false;
        pl3Var7.k = -1;
        arrayList.add(pl3Var7);
        pl3 pl3Var8 = new pl3();
        pl3Var8.a = oo6.M0(2131743613, null);
        pl3Var8.b = oo6.M0(2131743605, null);
        pl3Var8.c = (byte) 0;
        pl3Var8.d = (byte) 0;
        pl3Var8.e = false;
        pl3Var8.f = false;
        pl3Var8.g = (byte) 0;
        pl3Var8.h = currentTimeMillis - 25200;
        pl3Var8.i = true;
        pl3Var8.j = false;
        pl3Var8.k = -1;
        arrayList.add(pl3Var8);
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
    private final void G(qo9 qo9Var, int i) {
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
        int i31 = qo9Var.f;
        if (i31 == 0) {
            mr5 mr5Var = (mr5) qo9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                mr5Var.setText(oo6.M0(2131747474, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                mr5Var.setText(oo6.M0(2131748861, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                mr5Var.setText(oo6.M0(2131750808, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                mr5Var.setText(oo6.M0(2131747456, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                mr5Var.setText(oo6.M0(2131745679, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                mr5Var.setText(oo6.M0(2131742724, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                mr5Var.setText(oo6.M0(2131753687, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    mr5Var.setText(oo6.M0(2131744892, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            cnd cndVar = (cnd) qo9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = wp7.w1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                cndVar.f(oo6.M0(2131748857, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                cndVar.f(oo6.M0(2131748856, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                cndVar.f(oo6.M0(2131748858, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                cndVar.g(oo6.M0(2131748860, null), oo6.M0(2131748859, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                cndVar.f(oo6.M0(2131751713, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                cndVar.f(oo6.M0(2131746792, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                cndVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                cndVar.g(oo6.M0(2131747441, "NotificationsService"), oo6.M0(2131747438, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.O3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                cndVar.g(oo6.M0(2131747440, "NotificationsServiceConnection"), oo6.M0(2131747439, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.P3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                cndVar.f(oo6.M0(2131753685, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                cndVar.f(oo6.M0(2131753686, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                cndVar.f(oo6.M0(2131753684, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                cndVar.f(oo6.M0(2131748855, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                cndVar.f(oo6.M0(2131743063, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                cndVar.f(oo6.M0(2131754255, "AllAccounts"), wp7.h1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            jnd jndVar = (jnd) qo9Var.a;
            jndVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                jndVar.a(oo6.M0(2131745673, "ResetAllNotifications"), oo6.M0(2131743335, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    ond ondVar = (ond) qo9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        ondVar.setText(oo6.M0(2131744891, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            wod wodVar = (wod) qo9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = wp7.w1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", oo6.M0(2131751522, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = oo6.M0(2131747720, "NoSound");
                }
                wodVar.c(oo6.M0(2131742686, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    wodVar.c(oo6.M0(2131745837, "RepeatNotifications"), i32 == 0 ? oo6.M0(2131745836, "RepeatNotificationsNever") : i32 < 60 ? oo6.G(i32, "Minutes", new Object[0]) : oo6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                wodVar.c(oo6.M0(2131743063, "Vibrate"), oo6.M0(2131743062, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                wodVar.c(oo6.M0(2131743063, "Vibrate"), oo6.M0(2131744922, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                wodVar.c(oo6.M0(2131743063, "Vibrate"), oo6.M0(2131743061, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                wodVar.c(oo6.M0(2131743063, "Vibrate"), oo6.M0(2131748362, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                wodVar.c(oo6.M0(2131743063, "Vibrate"), oo6.M0(2131747386, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        b48 b48Var = (b48) qo9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = wp7.w1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = oo6.M0(2131747443, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = oo6.M0(2131747497, null);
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
                        M0 = oo6.M0(2131747501, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = oo6.M0(2131747486, null);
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
                            sb.append(oo6.M0(2131747457, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(oo6.M0(2131747459, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = oo6.e1(i21);
                            sb.append(oo6.a0("NotificationsOffUntil", null, 2131747458, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(oo6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(oo6.M0(2131743710, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(oo6.M0(2131747459, "NotificationsOff"));
                        } else {
                            sb.append(oo6.M0(2131747457, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(oo6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(oo6.M0(2131747459, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(oo6.M0(2131747500, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(oo6.M0(2131747499, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                b48Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = oo6.M0(2131747472, null);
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
        b48Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(qo9 qo9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = qo9Var.f;
        View view = qo9Var.a;
        boolean z = true;
        if (i9 == 0) {
            cnd cndVar = (cnd) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                cndVar.f(oo6.M0(2131743322, null), pwa.B, false);
                return;
            }
            if (i == passcodeActivity.R) {
                cndVar.f(oo6.M0(2131745403, null), pwa.y, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = oo6.M0(2131742608, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    cndVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = oo6.M0(2131742609, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            cndVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            wod wodVar = (wod) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                wodVar.b(oo6.M0(2131752487, null), true);
                if (pwa.q.isEmpty()) {
                    int i10 = fqd.y6;
                    wodVar.setTag(Integer.valueOf(i10));
                    hrd.X(wodVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = fqd.A6;
                    wodVar.setTag(Integer.valueOf(i11));
                    hrd.X(wodVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = pwa.w;
                wodVar.c(oo6.M0(2131753754, null), i12 == 0 ? oo6.a0("AutoLockDisabled", null, 2131753753, new Object[0]) : i12 < 3600 ? oo6.a0("AutoLockInTime", null, 2131753752, oo6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? oo6.a0("AutoLockInTime", null, 2131753752, oo6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : oo6.a0("AutoLockInTime", null, 2131753752, oo6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = fqd.A6;
                wodVar.setTag(Integer.valueOf(i13));
                hrd.X(wodVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                wodVar.b(oo6.M0(2131751356, null), false);
                int i14 = fqd.k7;
                wodVar.setTag(Integer.valueOf(i14));
                hrd.X(wodVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    he8 he8Var = (he8) view;
                    he8Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    he8Var.a.d();
                    return;
                }
                return;
            }
            mr5 mr5Var = (mr5) view;
            mr5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                mr5Var.setText(oo6.M0(2131745405, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    mr5Var.setText(oo6.M0(2131742521, null));
                    return;
                }
                return;
            }
        }
        ond ondVar = (ond) view;
        if (i == passcodeActivity.K) {
            ondVar.setText(oo6.M0(2131747220, null));
            ondVar.setBackground(null);
            ondVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            ondVar.setText(oo6.M0(2131753751, null));
            ondVar.getTextView().setGravity(oo6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            ondVar.setText(oo6.M0(2131742520, null));
            ondVar.getTextView().setGravity(oo6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            ondVar.setText(oo6.M0(2131745404, null));
            ondVar.getTextView().setGravity(oo6.a0 ? 5 : 3);
        }
    }

    private final void I(qo9 qo9Var, int i) {
        so8 so8Var = (so8) this.e;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                co8 co8Var = (co8) view;
                co8Var.setTag(Integer.valueOf(i));
                if (i == so8Var.H) {
                    co8Var.a(so8Var.R, oo6.M0(2131743561, null));
                    return;
                } else {
                    if (i == so8Var.I) {
                        co8Var.a(so8Var.S, oo6.M0(2131743562, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        do8 do8Var = (do8) view;
        do8Var.setTag(Integer.valueOf(i));
        if (i == so8Var.b) {
            do8Var.a(oo6.M0(2131751049, null), 0, so8Var.K);
            return;
        }
        if (i == so8Var.r) {
            do8Var.a(oo6.M0(2131748944, null), -100, so8Var.T);
            return;
        }
        if (i == so8Var.d) {
            do8Var.a(oo6.M0(2131751692, null), -100, so8Var.M);
            return;
        }
        if (i == so8Var.c) {
            do8Var.a(oo6.M0(2131750780, null), -100, so8Var.L);
            return;
        }
        if (i == so8Var.f) {
            do8Var.a(oo6.M0(2131742295, null), -100, so8Var.N);
            return;
        }
        if (i == so8Var.e) {
            do8Var.a(oo6.M0(2131745509, null), -100, so8Var.O);
            return;
        }
        if (i == so8Var.w) {
            do8Var.a(oo6.M0(2131742970, null), 0, so8Var.V);
            return;
        }
        if (i == so8Var.s) {
            do8Var.a(oo6.M0(2131745021, null), -100, so8Var.U);
            return;
        }
        if (i == so8Var.x) {
            do8Var.a(oo6.M0(2131749183, null), 0, so8Var.W);
            return;
        }
        if (i == so8Var.y) {
            do8Var.a(oo6.M0(2131744923, null), 0, so8Var.b0);
        } else if (i == so8Var.h) {
            do8Var.a(oo6.M0(2131750769, null), 0, so8Var.P);
        } else if (i == so8Var.n) {
            do8Var.a(oo6.M0(2131744820, null), 0, so8Var.Q);
        }
    }

    private final void J(qo9 qo9Var, int i) {
        boolean R0;
        bp8 bp8Var = (bp8) this.e;
        v07 v07Var = bp8Var.N;
        ArrayList arrayList = bp8Var.n;
        ArrayList arrayList2 = bp8Var.c;
        HashMap hashMap = bp8Var.b;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            un8 un8Var = (un8) view;
            un8Var.setItemSize(bp8Var.V);
            un8Var.setUnderColor(fqd.v0(null, bp8Var.y0, false));
            vg0 imageView = un8Var.getImageView();
            un8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (v07Var != null) {
                f17 f17Var = (f17) v07Var.e.get(i);
                un8Var.h(f17Var, arrayList2.size() > 1, true, false, false);
                int i3 = f17Var.C;
                un8Var.e(bp8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                R0 = PhotoViewer.R0(f17Var.I);
            } else {
                j17 j17Var = (j17) bp8Var.f.get(i);
                un8Var.i(j17Var);
                un8Var.getVideoInfoContainer().setVisibility(4);
                un8Var.e(bp8Var.e ? arrayList2.indexOf(j17Var.B) : -1, hashMap.containsKey(j17Var.B), false);
                R0 = PhotoViewer.R0(j17Var.g());
            }
            imageView.getImageReceiver().u0(!R0, true);
            un8Var.getCheckBox().setVisibility((bp8Var.X != 0 || R0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = bp8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            f17 f17Var2 = (f17) v07Var.e.get(i);
            rwa rwaVar = (rwa) view;
            rwaVar.setPhotoEntry(f17Var2);
            rwaVar.b(hashMap.containsKey(Integer.valueOf(f17Var2.C)), false);
            rwaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            ymd ymdVar = (ymd) view;
            if (i < arrayList.size()) {
                ymdVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                ymdVar.o(R.drawable.msg_clear_recent, oo6.M0(2131751990, null), false);
            }
        }
    }

    private final void K(qo9 qo9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        gp8 gp8Var = (gp8) qo9Var.a;
        int M = an.M(85.0f);
        int M2 = i != 0 ? an.M(6.0f) : 0;
        gp8Var.f = M;
        vk2 vk2Var = gp8Var.c;
        vg0 vg0Var = gp8Var.a;
        fp8 fp8Var = gp8Var.e;
        gp8Var.h = M2;
        ((FrameLayout.LayoutParams) gp8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) vg0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) fp8Var.getLayoutParams()).rightMargin = M2;
        vg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof f17)) {
            if (obj instanceof j17) {
                j17 j17Var = (j17) obj;
                gp8Var.setTag(j17Var);
                gp8Var.setImage(j17Var);
                fp8Var.setVisibility(4);
                vk2Var.a.f(-1, true, false);
                vk2Var.setVisibility(0);
                return;
            }
            return;
        }
        f17 f17Var = (f17) obj;
        int i2 = f17Var.C;
        gp8Var.setTag(f17Var);
        fp8Var.setVisibility(4);
        String str = f17Var.c;
        if (str != null) {
            vg0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (f17Var.I != null) {
            vg0Var.s(f17Var.J, f17Var.K, true);
            if (!f17Var.b || f17Var.d()) {
                StringBuilder l = uwb.l(i2, "thumb://", ":");
                l.append(f17Var.I);
                vg0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                fp8Var.setVisibility(0);
                gp8Var.d.setText(an.h0(f17Var.E, false, false));
                vg0Var.p("vthumb://" + i2 + ":" + f17Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            vg0Var.setImageResource(R.drawable.nophotos);
        }
        vk2Var.a.f(-1, true, false);
        vk2Var.setVisibility(0);
    }

    private final void L(qo9 qo9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = qo9Var.f;
        View view = qo9Var.a;
        switch (i4) {
            case 1:
                wod wodVar = (wod) view;
                hrd.X(wodVar.getTextView(), fqd.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    wodVar.b(oo6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    hrd.X(wodVar.getTextView(), fqd.j7, null);
                    wodVar.b(oo6.M0(2131751503, null), false);
                    break;
                }
                break;
            case 2:
                mr5 mr5Var = (mr5) view;
                if (i == proxyListActivity.h) {
                    mr5Var.setText(oo6.M0(2131746169, null));
                    break;
                }
                break;
            case 3:
                cnd cndVar = (cnd) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    cndVar.f(oo6.M0(2131743232, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    cndVar.f(oo6.M0(2131743234, null), pwa.W0, true);
                    break;
                }
                break;
            case 4:
                ond ondVar = (ond) view;
                if (i == proxyListActivity.y) {
                    ondVar.setText(oo6.M0(2131746167, null));
                    break;
                }
                break;
            case 5:
                wd9 wd9Var = (wd9) view;
                owa owaVar = (owa) arrayList2.get(i - proxyListActivity.n);
                wd9Var.setProxy(owaVar);
                wd9Var.setChecked(pwa.x1 == owaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                wd9Var.h = contains;
                wd9Var.f.a(contains, false);
                wd9Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    f5b f5bVar = (f5b) view;
                    ArrayList arrayList3 = new ArrayList(xd9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = oo6.a0(null, null, 2131746166, arrayList3.get(i5));
                    }
                    f5bVar.setCallback(new le8((byte) 19));
                    f5bVar.b(pwa.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(qo9 qo9Var, int i) {
        uxb uxbVar = (uxb) qo9Var.a;
        vxb vxbVar = (vxb) this.d;
        ArrayList arrayList = vxbVar.x;
        String str = arrayList == null ? null : ((y47) arrayList.get(i)).a;
        int direction = vxbVar.getDirection();
        int i2 = uxb.h;
        uxbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            uxbVar.setImageDrawable(o24.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = uxbVar.b;
                if (!(drawable instanceof pn) || ((pn) drawable).h() != parseLong) {
                    uxbVar.setImageDrawable(pn.m(aee.w0, parseLong, null, uxbVar.f.d()));
                }
            } catch (Exception unused) {
                uxbVar.setImageDrawable(null);
            }
        }
        if (uxbVar.d != direction) {
            uxbVar.d = direction;
            uxbVar.requestLayout();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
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
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = qo9Var.b();
                na2 na2Var = (na2) obj;
                if (b2 == na2Var.J0 || b2 == na2Var.V0 || b2 == na2Var.Q0 || b2 == na2Var.U0 || b2 == na2Var.R0 || b2 == na2Var.W0 || b2 == na2Var.S0 || b2 == na2Var.T0 || b2 == na2Var.X0 || b2 == na2Var.Y0 || b2 == na2Var.c1.b || b2 == na2Var.b1.b || b2 == na2Var.a1) {
                    break;
                }
                break;
            case 1:
                int b3 = qo9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i = dataAutoDownloadActivity.photosRow;
                if (b3 != i) {
                    i2 = dataAutoDownloadActivity.videosRow;
                    if (b3 != i2) {
                        i3 = dataAutoDownloadActivity.filesRow;
                        if (b3 != i3) {
                            i4 = dataAutoDownloadActivity.storiesRow;
                            if (b3 != i4) {
                            }
                        }
                    }
                }
                break;
            case 2:
                int b4 = qo9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s) {
                    i5 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b4 != i5 && b4 != dataSettingsActivity.w) {
                        i6 = dataSettingsActivity.proxyRow;
                        if (b4 != i6) {
                            i7 = dataSettingsActivity.clearDraftsRow;
                            if (b4 != i7 && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n) {
                                i8 = dataSettingsActivity.saveToGalleryGroupsRow;
                                if (b4 != i8) {
                                    i9 = dataSettingsActivity.saveToGalleryPeerRow;
                                    if (b4 != i9) {
                                        i10 = dataSettingsActivity.saveToGalleryChannelsRow;
                                        if (b4 != i10) {
                                            i11 = dataSettingsActivity.resetDownloadRow;
                                            if (b4 != i11) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 5:
                if (g09.G(3)[qo9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = qo9Var.b();
                yu6 yu6Var = (yu6) obj;
                if (b5 == yu6Var.c || b5 == yu6Var.d || b5 == yu6Var.e || b5 == yu6Var.f || b5 == yu6Var.h || b5 == yu6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = qo9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.I && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.Q && b6 != notificationsSettingsActivity.W && b6 != notificationsSettingsActivity.R && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.V && b6 != notificationsSettingsActivity.J && b6 != notificationsSettingsActivity.K && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.X && b6 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 8:
                int b7 = qo9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i12 = passcodeActivity.fingerprintRow;
                if (b7 != i12) {
                    i13 = passcodeActivity.autoLockRow;
                    if (b7 != i13 && b7 != passcodeActivity.R) {
                        i14 = passcodeActivity.changePasscodeRow;
                        if (b7 != i14) {
                            i15 = passcodeActivity.disablePasscodeRow;
                            if (b7 != i15 && b7 != passcodeActivity.N && b7 != passcodeActivity.O) {
                            }
                        }
                    }
                }
                break;
            case 11:
                bp8 bp8Var = (bp8) obj;
                if (bp8Var.N == null) {
                    if (TextUtils.isEmpty(bp8Var.w)) {
                        if (qo9Var.f != 3) {
                        }
                    } else if (qo9Var.b() >= bp8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = qo9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (qo9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (qo9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        o3b o3bVar;
        o3b o3bVar2;
        o3b o3bVar3;
        o3b o3bVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        o3bVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = o3bVar.M();
        if (size <= 0) {
            if (M) {
                o3bVar2 = ((e) proxyListActivity).simpleActionBar;
                o3bVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        o3bVar3 = ((e) proxyListActivity).simpleActionBar;
        o3bVar3.Z(size, M);
        if (M) {
            return;
        }
        o3bVar4 = ((e) proxyListActivity).simpleActionBar;
        o3bVar4.h0();
        int i2 = proxyListActivity.n;
        n(i2, proxyListActivity.r - i2, 2);
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.I.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        owa owaVar = (owa) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(owaVar)) {
            arrayList.remove(owaVar);
        } else {
            arrayList.add(owaVar);
        }
        h(i, 1);
        E();
    }

    @Override // un9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((na2) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((ro4) obj).h.size();
            case 4:
                int size = ((pp4) obj).t1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((zt4) obj).I.size();
            case 6:
                return ((yu6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                if (((nn8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((so8) obj).J;
            case 11:
                bp8 bp8Var = (bp8) obj;
                ArrayList arrayList = bp8Var.n;
                ArrayList arrayList2 = bp8Var.f;
                v07 v07Var = bp8Var.N;
                if (v07Var != null) {
                    return v07Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!bp8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(bp8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ys8 ys8Var = photoViewer.d;
                if (ys8Var == null || ys8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return jq6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((vxb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((pne) obj).h.size();
        }
    }

    @Override // un9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((ro4) obj).p0.get(i);
                break;
            case 10:
            case 11:
                return i;
            case 13:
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
                if (i == proxyListActivity.H) {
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
                return ((owa) proxyListActivity.J.get(i - r2)).hashCode();
            case 15:
                if (((vxb) this.d).x == null) {
                    return 0L;
                }
                return ((y47) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((mne) ((pne) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // un9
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
                na2 na2Var = (na2) obj;
                if (i == na2Var.Q0 || i == na2Var.U0 || i == na2Var.V0 || i == na2Var.R0 || i == na2Var.S0 || i == na2Var.T0 || i == na2Var.W0 || i == na2Var.b1.b || i == na2Var.c1.b) {
                    return 10;
                }
                if (i == na2Var.A0 || i == na2Var.H0 || i == na2Var.L0 || i == na2Var.D0) {
                    return 0;
                }
                if (i == na2Var.G0) {
                    return 1;
                }
                if (i == na2Var.K0 || i == na2Var.M0 || i == na2Var.F0 || i == na2Var.Z0) {
                    return 2;
                }
                if (i == na2Var.J0 || i == na2Var.X0 || i == na2Var.a1) {
                    return 3;
                }
                if (i == na2Var.B0) {
                    return 4;
                }
                if (i == na2Var.C0) {
                    return 11;
                }
                if (i == na2Var.E0) {
                    return 7;
                }
                if (i == na2Var.N0 || i == na2Var.O0 || i == na2Var.Y0) {
                    return 6;
                }
                if (i == na2Var.P0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 1:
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
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.R || i == dataSettingsActivity.T || i == dataSettingsActivity.P || i == dataSettingsActivity.U || i == dataSettingsActivity.W) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.Q || i == 0 || i == dataSettingsActivity.S || i == dataSettingsActivity.M || i == dataSettingsActivity.V) {
                    return 2;
                }
                if (i == dataSettingsActivity.I || i == dataSettingsActivity.H || i == dataSettingsActivity.J || i == dataSettingsActivity.K || i == dataSettingsActivity.N || i == dataSettingsActivity.O) {
                    return 3;
                }
                if (i == dataSettingsActivity.L) {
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
            case 3:
            case 4:
                return 0;
            case 5:
                return g09.F(((rt4) ((zt4) obj).I.get(i)).b);
            case 6:
                yu6 yu6Var = (yu6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == yu6Var.c || i == yu6Var.d || i == yu6Var.e || i == yu6Var.f || i == yu6Var.h) {
                    return 1;
                }
                if (i == yu6Var.n) {
                    return 2;
                }
                return i != yu6Var.r ? 4 : 3;
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i == notificationsSettingsActivity.O || i == notificationsSettingsActivity.Q || i == notificationsSettingsActivity.W || i == notificationsSettingsActivity.K || i == notificationsSettingsActivity.R || i == notificationsSettingsActivity.I || i == notificationsSettingsActivity.y || i == notificationsSettingsActivity.r) {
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
                                                    if (i != i20 && i != notificationsSettingsActivity.T) {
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
                                                                                if (i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.V || i == notificationsSettingsActivity.J || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.X) {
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
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i28 = passcodeActivity.fingerprintRow;
                if (i != i28 && i != passcodeActivity.R && i != passcodeActivity.O && i != passcodeActivity.N) {
                    i29 = passcodeActivity.changePasscodeRow;
                    if (i != i29) {
                        i30 = passcodeActivity.autoLockRow;
                        if (i != i30) {
                            i31 = passcodeActivity.disablePasscodeRow;
                            if (i != i31) {
                                if (i == passcodeActivity.L || i == passcodeActivity.S || i == passcodeActivity.K || i == passcodeActivity.P) {
                                    return 2;
                                }
                                if (i == passcodeActivity.Q || i == passcodeActivity.M) {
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
            case 9:
                return 0;
            case 10:
                so8 so8Var = (so8) obj;
                return (i == so8Var.H || i == so8Var.I) ? 1 : 0;
            case 11:
                bp8 bp8Var = (bp8) obj;
                ArrayList arrayList = bp8Var.f;
                if (bp8Var.c0) {
                    return 2;
                }
                if (bp8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == bp8Var.n.size() ? 4 : 3;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                i32 = proxyListActivity.proxyAddRow;
                if (i == i32 || i == proxyListActivity.H) {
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
            case 14:
                return i != 0 ? 0 : 1;
            case 15:
            default:
                return super.d(i);
            case 16:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 17:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06a1  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        ax3 o;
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
        String M02;
        int i22;
        int i23;
        ax3 o2;
        int i24;
        boolean z2;
        boolean z3;
        int i25;
        boolean z4;
        int i26;
        String str;
        CharSequence charSequence;
        int i27;
        int i28;
        String M03;
        int i29;
        CharSequence c;
        int i30;
        boolean a;
        CharSequence charSequence2;
        int i31;
        ymd ymdVar;
        int i32;
        TextView textView;
        one oneVar;
        byte b = this.c;
        Object obj = this.d;
        char c2 = 4;
        Object obj2 = this.e;
        r8 = false;
        r8 = false;
        boolean z5 = false;
        int i33 = 0;
        int i34 = 0;
        r8 = false;
        boolean z6 = false;
        boolean z7 = true;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                na2 na2Var = (na2) obj2;
                boolean z8 = na2Var.t0;
                rge rgeVar = na2Var.b1;
                rge rgeVar2 = na2Var.c1;
                bqd bqdVar = na2Var.c;
                boolean z9 = na2Var.M;
                int i35 = qo9Var.f;
                View view = qo9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        tx8 tx8Var = (tx8) view;
                                        tx8Var.setDivider(false);
                                        if (i == na2Var.Q0) {
                                            tx8Var.a(oo6.M0(2131746688, null), oo6.M0(2131746687, null), px5.c, R.drawable.filled_poll_view_24, !na2Var.p0);
                                        } else {
                                            if (i == na2Var.U0) {
                                                tx8Var.a(oo6.M0(2131746713, null), oo6.M0(2131746712, null), px5.f, R.drawable.filled_poll_multiple_24, na2Var.q0);
                                            } else if (i == na2Var.S0) {
                                                tx8Var.a(oo6.M0(2131746711, null), oo6.M0(2131746710, null), px5.w, R.drawable.filled_poll_revote_24, na2Var.j0);
                                            } else if (i == na2Var.R0) {
                                                tx8Var.a(oo6.M0(2131746715, null), oo6.M0(2131746714, null), px5.s, R.drawable.filled_poll_add_24, na2Var.l0);
                                            } else if (i == na2Var.T0) {
                                                tx8Var.a(oo6.M0(2131746686, null), oo6.M0(2131746685, null), px5.h, R.drawable.filled_poll_shuffle_24, na2Var.k0);
                                            } else if (i == na2Var.V0) {
                                                tx8Var.a(oo6.M0(2131746690, null), oo6.M0(2131746689, null), px5.n, R.drawable.filled_poll_correct_24, na2Var.r0);
                                            } else if (i == rgeVar2.b) {
                                                tx8Var.a(oo6.M0(2131746701, null), oo6.M0(2131746700, null), px5.e, R.drawable.filled_location, rgeVar2.a);
                                            } else if (i == rgeVar.b) {
                                                tx8Var.a(oo6.M0(2131746693, null), oo6.M0(2131746692, null), px5.d, R.drawable.msg_folders_groups, rgeVar.a);
                                            } else if (i == na2Var.W0) {
                                                tx8Var.a(oo6.M0(2131746699, null), oo6.M0(2131746698, null), px5.r, R.drawable.filled_poll_deadline_24, (na2Var.m0 == 0 && na2Var.n0 == 0) ? false : true);
                                                tx8Var = tx8Var;
                                                tx8Var.setDivider((na2Var.m0 == 0 && na2Var.n0 == 0) ? false : true);
                                            }
                                            tx8Var = tx8Var;
                                        }
                                        if (i == na2Var.V0) {
                                            tx8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == na2Var.R0) {
                                            Switch checkBox = tx8Var.getCheckBox();
                                            if (!na2Var.r0 && !na2Var.p0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            tx8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                ymd ymdVar2 = (ymd) view;
                                if (i == na2Var.a1) {
                                    String M04 = oo6.M0(2131746709, null);
                                    ArrayList arrayList = na2Var.e1;
                                    if (arrayList.isEmpty()) {
                                        i0 = oo6.M0(2131745373, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? oo6.i0(2131750439, (String) arrayList.get(0)) : oo6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    ymdVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == na2Var.X0) {
                                    na2Var.j0(ymdVar2, false);
                                    break;
                                } else {
                                    ymdVar2.g(-1, fqd.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = fqd.u0(fqd.H6, bqdVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.e7, bqdVar), mode));
                                    na2Var.D1 = drawable;
                                    na2Var.E1 = drawable2;
                                    ymdVar2.p(oo6.M0(z9 ? 2131743515 : 2131754464, null), new jr2(drawable, drawable2), false);
                                    ymdVar2.y = 20;
                                    ymdVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            ond ondVar = (ond) view;
                            ondVar.setFixedSize(0);
                            new jr2(new ColorDrawable(fqd.u0(fqd.U6, bqdVar)), fqd.Y0(context, R.drawable.greydivider_bottom, fqd.V6)).x = true;
                            if (i == na2Var.F0) {
                                ondVar.setText(oo6.M0(2131754465, null));
                                break;
                            } else if (i == na2Var.M0) {
                                ondVar.setFixedSize(12);
                                ondVar.setText(null);
                                break;
                            } else {
                                int i36 = na2Var.b0 - na2Var.e0;
                                if (i36 <= 0) {
                                    ondVar.setText(oo6.M0(z9 ? 2131743555 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    ondVar.setText(oo6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == na2Var.Z0) {
                                    ondVar.setText(oo6.M0(2131746702, null));
                                    break;
                                } else {
                                    ondVar.setText(oo6.a0(null, null, 2131754463, oo6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        cnd cndVar = (cnd) view;
                        if (i == na2Var.N0) {
                            cndVar.f(oo6.M0(2131743540, null), na2Var.u0, na2Var.O0 != -1);
                            cndVar.e(null, true);
                            break;
                        } else if (i == na2Var.O0) {
                            cndVar.f(oo6.M0(2131743539, null), na2Var.v0, false);
                            cndVar.e(null, true);
                            break;
                        } else if (i == na2Var.Y0) {
                            cndVar.f(oo6.M0(2131746703, null), na2Var.o0, false);
                            cndVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    mr5 mr5Var = (mr5) view;
                    if (i == na2Var.A0) {
                        mr5Var.getTextView().setGravity(19);
                        mr5Var.setText(oo6.M0(z9 ? 2131743501 : 2131746729, null));
                        break;
                    } else if (i == na2Var.D0) {
                        mr5Var.getTextView().setGravity(19);
                        mr5Var.setText(oo6.M0(2131754466, null));
                        break;
                    } else {
                        mr5Var.getTextView().setGravity((oo6.a0 ? 5 : 3) | 16);
                        if (i == na2Var.H0) {
                            if (z8) {
                                mr5Var.setText(oo6.M0(2131746011, null));
                                break;
                            } else {
                                mr5Var.setText(oo6.M0(z9 ? 2131743519 : 2131754199, null));
                                break;
                            }
                        } else if (i == na2Var.L0) {
                            mr5Var.setText(oo6.M0(2131745051, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                ax3 ax3Var = dataAutoDownloadActivity.K;
                int i38 = qo9Var.f;
                View view2 = qo9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    ond ondVar2 = (ond) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        ondVar2.setText(oo6.M0(2131753797, null));
                                        ondVar2.setFixedSize(0);
                                        ondVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                ondVar2.setText(oo6.M0(2131753777, null));
                                            } else if (i37 == 1) {
                                                ondVar2.setText(oo6.M0(2131753772, null));
                                            } else if (i37 == 2) {
                                                ondVar2.setText(oo6.M0(2131753775, null));
                                            }
                                            ondVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            ondVar2.setText(null);
                                            ondVar2.setFixedSize(12);
                                            ondVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                b48 b48Var = (b48) view2;
                                b48Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = oo6.M0(2131753771, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = oo6.M0(2131753760, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = oo6.M0(2131753763, null);
                                            b48Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = oo6.M0(2131753792, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = bx3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = bx3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = bx3.q(i7).o();
                                }
                                long j = o.b[bx3.x(i6)];
                                StringBuilder sb = new StringBuilder();
                                i9 = dataAutoDownloadActivity.storiesRow;
                                if (i != i9) {
                                    i10 = 0;
                                    int i39 = 0;
                                    while (true) {
                                        int[] iArr = o.a;
                                        if (i39 < iArr.length) {
                                            if ((iArr[i39] & i6) != 0) {
                                                if (sb.length() != 0) {
                                                    sb.append(", ");
                                                }
                                                if (i39 == 0) {
                                                    sb.append(oo6.M0(2131753795, null));
                                                } else if (i39 == 1) {
                                                    sb.append(oo6.M0(2131753768, null));
                                                } else if (i39 == 2) {
                                                    sb.append(oo6.M0(2131753789, null));
                                                } else if (i39 == 3) {
                                                    sb.append(oo6.M0(2131753796, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(oo6.M0(2131753780, null));
                                            } else {
                                                sb.append(oo6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, an.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(oo6.M0(2131753782, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(oo6.a0("AutoDownloadOnFor", null, 2131753779, sb.toString())) : new StringBuilder(oo6.a0("AutoDownloadOnUpToFor", null, 2131753774, an.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(oo6.a0("AutoDownloadOn", null, 2131753781, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(oo6.a0("AutoDownloadOff", null, 2131753782, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    b48Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                b48Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.z0((f5b) view2);
                            break;
                        }
                    } else {
                        mr5 mr5Var2 = (mr5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            mr5Var2.setText(oo6.M0(2131753793, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            mr5Var2.setText(oo6.M0(2131753762, null));
                            break;
                        }
                    }
                } else {
                    cnd cndVar2 = (cnd) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        cndVar2.setDrawCheckRipple(true);
                        cndVar2.f(oo6.M0(2131753784, null), ax3Var.g, false);
                        cndVar2.setTag(Integer.valueOf(ax3Var.g ? fqd.Z5 : fqd.Y5));
                        hrd.h(ax3Var.g ? fqd.Z5 : fqd.Y5, null, cndVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = qo9Var.f;
                View view3 = qo9Var.a;
                switch (i40) {
                    case 1:
                        wod wodVar = (wod) view3;
                        wodVar.setCanDisable(false);
                        hrd.X(wodVar.getTextView(), fqd.A6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            wodVar.setIcon(0);
                            int i41 = wp7.g1().getInt("VoipDataSaving", wpe.c());
                            wodVar.c(oo6.M0(2131742674, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : oo6.M0(2131743242, null) : oo6.M0(2131743245, null) : oo6.M0(2131743243, null) : oo6.M0(2131743244, null), dataSettingsActivity.Y, true);
                            dataSettingsActivity.Y = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                wodVar.setIcon(0);
                                wodVar.b(oo6.M0(2131746165, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    wodVar.setIcon(0);
                                    wodVar.setCanDisable(true);
                                    hrd.X(wodVar.getTextView(), fqd.j7, null);
                                    wodVar.b(oo6.M0(2131745672, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        wodVar.setIcon(0);
                                        wodVar.b(oo6.M0(2131746407, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        mr5 mr5Var3 = (mr5) view3;
                        if (i == dataSettingsActivity.d) {
                            mr5Var3.setText(oo6.M0(2131753721, null));
                            break;
                        } else if (i == 0) {
                            mr5Var3.setText(oo6.M0(2131751599, null));
                            break;
                        } else if (i == dataSettingsActivity.Q) {
                            mr5Var3.setText(oo6.M0(2131752539, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            mr5Var3.setText(oo6.M0(2131746175, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            mr5Var3.setText(oo6.M0(2131743887, null));
                            break;
                        } else if (i == dataSettingsActivity.M) {
                            mr5Var3.setText(oo6.M0(2131753718, null));
                            break;
                        } else if (i == dataSettingsActivity.V) {
                            mr5Var3.setText(oo6.M0(2131745480, null));
                            break;
                        }
                        break;
                    case 3:
                        cnd cndVar3 = (cnd) view3;
                        if (i == dataSettingsActivity.H) {
                            cndVar3.f(oo6.M0(2131751067, null), pwa.v0, dataSettingsActivity.J != -1);
                            break;
                        } else if (i != dataSettingsActivity.I) {
                            if (i == dataSettingsActivity.K) {
                                cndVar3.f("(beta only) Show MKV as Video", pwa.x0, true);
                                break;
                            } else if (i == dataSettingsActivity.J) {
                                cndVar3.f("(beta only) Stream All Videos", pwa.w0, false);
                                break;
                            } else if (i == dataSettingsActivity.N) {
                                String M05 = oo6.M0(2131753719, null);
                                boolean z11 = pwa.a;
                                cndVar3.f(M05, gl6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.O) {
                                String M06 = oo6.M0(2131753717, null);
                                boolean z12 = pwa.a;
                                cndVar3.f(M06, gl6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        ond ondVar3 = (ond) view3;
                        if (i == dataSettingsActivity.L) {
                            ondVar3.setText(oo6.M0(2131751081, null));
                            break;
                        }
                        break;
                    case 5:
                        b48 b48Var2 = (b48) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = oo6.M0(2131745481, null);
                            faa faaVar = u4h.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = faaVar.c(i31);
                            a = u4h.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = oo6.M0(2131745488, null);
                                faa faaVar2 = u4h.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = faaVar2.c(i30);
                                a = u4h.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = oo6.M0(2131745490, null);
                                    faa faaVar3 = u4h.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = faaVar3.c(i29);
                                    z3 = u4h.c.a();
                                    z2 = false;
                                    str = M03;
                                    charSequence = c;
                                    o2 = null;
                                    if (o2 == null) {
                                        long[] jArr = o2.b;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i42 = 0;
                                        boolean z13 = false;
                                        int i43 = 0;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        while (true) {
                                            int[] iArr2 = o2.a;
                                            char c3 = c2;
                                            boolean z16 = z13;
                                            if (i42 < iArr2.length) {
                                                if (!z13) {
                                                    z16 = z13;
                                                    if ((iArr2[i42] & 1) != 0) {
                                                        i43++;
                                                        z16 = true;
                                                    }
                                                }
                                                if (!z14 && (iArr2[i42] & 4) != 0) {
                                                    i43++;
                                                    z14 = true;
                                                }
                                                if (!z15 && (iArr2[i42] & 8) != 0) {
                                                    i43++;
                                                    z15 = true;
                                                }
                                                i42++;
                                                c2 = c3;
                                                z13 = z16;
                                                z14 = z14;
                                                z15 = z15;
                                            } else {
                                                if (!o2.g || i43 == 0) {
                                                    sb2.append(oo6.M0(2131747766, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(oo6.M0(2131753770, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(oo6.M0(2131753759, null));
                                                        sb2.append(String.format(" (%1$s)", an.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(oo6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", an.j0(jArr[bx3.x(8)], true, false)));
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
                                    b48Var2.setAnimationsEnabled(true);
                                    b48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = oo6.M0(2131742230, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = bx3.q(i27).Q.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bx3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = oo6.M0(2131742232, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = bx3.q(i25).R.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bx3.q(i26).p();
                                    } else {
                                        M02 = oo6.M0(2131742231, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = bx3.q(i22).S.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bx3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        b48Var2.setAnimationsEnabled(true);
                                        b48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    b48Var2.setAnimationsEnabled(true);
                                    b48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        b48Var2.setAnimationsEnabled(true);
                        b48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        ymd ymdVar3 = (ymd) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.a0) {
                                ymdVar3.r(oo6.M0(2131744269, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                ymdVar = ymdVar3;
                                ymdVar.h(45, true, dataSettingsActivity.Z);
                            } else {
                                ymdVar = ymdVar3;
                                String M07 = oo6.M0(2131744269, null);
                                long j2 = dataSettingsActivity.b0;
                                ymdVar.r(M07, j2 <= 0 ? "" : an.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                ymdVar.h(45, false, dataSettingsActivity.Z);
                            }
                            dataSettingsActivity.Z = false;
                        } else {
                            ymdVar = ymdVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                jkb c4 = jkb.c(i32);
                                ymdVar.r(oo6.M0(2131747932, null), an.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(pwa.c0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(pwa.c0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    ymdVar.r(oo6.M0(2131744273, null), oo6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748830 : 2131745402, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                ymdVar = ymdVar;
                            }
                        }
                        ymdVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                po4 po4Var = (po4) qo9Var.a;
                int id = po4Var.b != null ? po4Var.getId() : -1;
                no4 no4Var = (no4) ((ro4) obj2).h.get(i);
                po4Var.b = no4Var;
                po4Var.e = i;
                po4Var.setContentDescription(no4Var.b);
                po4Var.requestLayout();
                boolean z18 = po4Var.n;
                no4 no4Var2 = po4Var.b;
                if (z18 != (no4Var2 != null && no4Var2.g)) {
                    ao.release(po4Var, po4Var.r);
                    ao.release(po4Var, po4Var.S);
                    ao.release(po4Var, po4Var.U);
                    ao.release(po4Var, po4Var.W);
                    if (po4Var.p0) {
                        po4Var.r = ao.update(po4Var.b.g ? 26 : 0, po4Var, po4Var.r, po4Var.s);
                        po4Var.S = ao.update(po4Var.b.g ? 26 : 0, po4Var, po4Var.S, po4Var.T);
                        po4Var.U = ao.update(po4Var.b.g ? 26 : 0, po4Var, po4Var.U, po4Var.V);
                        po4Var.W = ao.update(po4Var.b.g ? 26 : 0, po4Var, po4Var.W, po4Var.a0);
                    }
                    po4Var.n = po4Var.b.g;
                }
                if (id != po4Var.getId()) {
                    po4Var.o0 = po4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                xz0 xz0Var = (xz0) qo9Var.a;
                pp4 pp4Var = (pp4) obj2;
                ArrayList arrayList2 = pp4Var.u1;
                ArrayList arrayList3 = pp4Var.t1;
                if (i < arrayList3.size()) {
                    hrd.s(xz0Var.getImageView(), fqd.D5, null, PorterDuff.Mode.MULTIPLY);
                    cp7 cp7Var = (cp7) arrayList3.get(i);
                    hrd.X(xz0Var.getTextView(), fqd.d5, null);
                    int i44 = cp7Var.g;
                    int i45 = wp7.B5;
                    int i46 = i44 & 31;
                    xz0Var.a(hh7.O5(o24.m(cp7Var.b, xz0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), cp7Var.c, xz0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new hw4(pp4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, cp7Var.m), false);
                    xz0Var.getTextView().setEmojiColor(fqd.u0(fqd.xi, pp4Var.K0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!cp7Var.a(k5.a(pp4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
                            z7 = false;
                        }
                    }
                    xz0Var.setChecked(z7);
                    break;
                } else {
                    xz0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = xz0Var.getImageView();
                    int i48 = fqd.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    hrd.x(imageView, drawable3, i48, null, mode2);
                    hrd.x(xz0Var.getImageView(), drawable4, fqd.e7, null, mode2);
                    jr2 jr2Var = new jr2(drawable3, drawable4);
                    hrd.X(xz0Var.getTextView(), fqd.k6, null);
                    xz0Var.a(oo6.M0(2131751639, null), 0, jr2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = qo9Var.a;
                rt4 rt4Var = (rt4) ((zt4) obj2).I.get(i);
                int i49 = rt4Var.b;
                rp rpVar = rt4Var.f;
                String str2 = rt4Var.a;
                int F = g09.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            yt4 yt4Var = (yt4) view4;
                            yt4Var.f = str2.toString();
                            yt4Var.d = ((Float) rpVar.get(null)).floatValue();
                            yt4Var.b = rt4Var.d;
                            yt4Var.c = rt4Var.e;
                            yt4Var.e = rpVar;
                            yt4Var.invalidate();
                            break;
                        }
                    } else {
                        mr5 mr5Var4 = (mr5) view4;
                        mr5Var4.setTextColor(fqd.v0(null, fqd.F6, false));
                        mr5Var4.setText(str2);
                        break;
                    }
                } else {
                    oe oeVar = (oe) view4;
                    oeVar.setTextColor(fqd.v0(null, fqd.d5, false));
                    oeVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                yu6 yu6Var = (yu6) obj2;
                int i50 = qo9Var.f;
                View view5 = qo9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                ond ondVar4 = (ond) view5;
                                if (i == yu6Var.s) {
                                    ondVar4.setText(oo6.M0(2131748381, null));
                                    break;
                                }
                            }
                        } else {
                            wod wodVar2 = (wod) view5;
                            if (i == yu6Var.r) {
                                hrd.X(wodVar2.getTextView(), fqd.j7, null);
                                wodVar2.b(oo6.M0(2131748380, null), false);
                                break;
                            }
                        }
                    } else {
                        jnd jndVar = (jnd) view5;
                        if (i == yu6Var.c) {
                            jndVar.b(R.drawable.msg_contact_add, oo6.M0(2131754461, null), oo6.M0(2131754460, null), true);
                            break;
                        } else if (i == yu6Var.d) {
                            jndVar.b(R.drawable.msg_permissions, oo6.M0(2131745077, null), oo6.M0(2131745076, null), true);
                            break;
                        } else if (i == yu6Var.e) {
                            jndVar.b(R.drawable.msg_clearcache, oo6.M0(2131752021, null), oo6.M0(2131752017, null), true);
                            break;
                        } else if (i == yu6Var.f) {
                            jndVar.b(R.drawable.msg_newphone, oo6.M0(2131752480, null), oo6.M0(2131752479, null), true);
                            break;
                        } else if (i == yu6Var.h) {
                            jndVar.b(R.drawable.msg_help, oo6.M0(2131751706, null), oo6.M0(2131751705, null), false);
                            break;
                        }
                    }
                } else {
                    mr5 mr5Var5 = (mr5) view5;
                    if (i == 0) {
                        mr5Var5.setText(oo6.M0(2131754223, null));
                        break;
                    }
                }
                break;
            case 7:
                G(qo9Var, i);
                break;
            case 8:
                H(qo9Var, i);
                break;
            case 9:
                ep8 ep8Var = (ep8) qo9Var.a;
                nn8 nn8Var = (nn8) obj2;
                ep8Var.setAlbumsCount(nn8Var.n);
                while (true) {
                    byte b2 = nn8Var.n;
                    if (i33 >= b2) {
                        ep8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < nn8Var.d.size()) {
                            ep8Var.a(i33, (v07) nn8Var.d.get(i51));
                        } else {
                            ep8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(qo9Var, i);
                break;
            case 11:
                J(qo9Var, i);
                break;
            case 12:
                K(qo9Var, i);
                break;
            case 13:
                L(qo9Var, i);
                break;
            case 14:
                q1b q1bVar = (q1b) obj2;
                int i52 = qo9Var.f;
                if (i52 == 0) {
                    ((n1b) qo9Var.a).setDialog(q1b.z0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = q1bVar.n1) != null) {
                    textView.setText(oo6.a0("SharingLiveLocationTitle", null, 2131744948, oo6.G(jq6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(qo9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (qo9Var.f == 0) {
                    ul3 ul3Var = (ul3) qo9Var.a;
                    ul3Var.w2 = i != arrayList4.size() - 1;
                    ul3Var.setDialog((pl3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                nne nneVar = (nne) qo9Var.a;
                pne pneVar = (pne) obj2;
                mne mneVar = (mne) pneVar.h.get(i);
                nneVar.a = mneVar;
                nneVar.setContentDescription(mneVar.b);
                nneVar.setAlpha(1.0f);
                nneVar.requestLayout();
                if (pneVar.q0 && (oneVar = pneVar.H) != null && oneVar.S(i)) {
                    z5 = true;
                }
                nneVar.setReordering(z5);
                break;
        }
    }

    @Override // un9
    public final void w(qo9 qo9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = qo9Var.f;
                View view = qo9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    wd9 wd9Var = (wd9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != wd9Var.h) {
                        wd9Var.h = contains;
                        wd9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        wd9Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (qo9Var.f != 3 || !list.contains(0)) {
                    t(qo9Var, i);
                    break;
                } else {
                    cnd cndVar = (cnd) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            cndVar.setChecked(pwa.W0);
                            break;
                        }
                    } else {
                        cndVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(qo9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [ga2] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View mr5Var;
        View view;
        FrameLayout frameLayout;
        View view2;
        View mr5Var2;
        bqd bqdVar;
        bqd bqdVar2;
        bqd bqdVar3;
        bqd bqdVar4;
        bqd bqdVar5;
        View cndVar;
        co8 co8Var;
        ViewGroup viewGroup2;
        View iuaVar;
        FrameLayout frameLayout2;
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
                na2 na2Var = (na2) obj;
                boolean z = na2Var.M;
                bqd bqdVar6 = na2Var.c;
                switch (i) {
                    case 0:
                        mr5Var = new mr5((Context) obj2, fqd.F6, 21, 15, false, na2Var.c);
                        break;
                    case 1:
                        View iuaVar2 = new iua(context, (dd9) null);
                        new jr2(new ColorDrawable(fqd.u0(fqd.U6, bqdVar6)), fqd.Y0(context, R.drawable.greydivider, fqd.V6)).x = true;
                        mr5Var = iuaVar2;
                        break;
                    case 2:
                        mr5Var = new ond(context, bqdVar6);
                        break;
                    case 3:
                        mr5Var = new ymd(context, bqdVar6);
                        break;
                    case 4:
                    case 11:
                        ha2 ha2Var = new ha2(this, (Context) obj2, na2Var.a0 ? 1 : 0, na2Var.c, i);
                        if (i == 11 && !z) {
                            ha2Var.setTextRight(98);
                            uw8 b6 = ha2Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b6.setOnClickListener(new View.OnClickListener(this) { // from class: ga2
                                public final /* synthetic */ la2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b7 = z2;
                                    la2 la2Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((na2) la2Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((na2) la2Var.e).t0(-3);
                                            break;
                                        default:
                                            ((na2) la2Var.e).m0(view3, (vx8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        ha2Var.e();
                        ha2Var.setIconsColor(fqd.i7);
                        ha2Var.d(new ia2(this, ha2Var, i));
                        mr5Var = ha2Var;
                        break;
                    case 5:
                    default:
                        ka2 ka2Var = new ka2(this, (Context) obj2, na2Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: ga2
                            public final /* synthetic */ la2 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b7 = b4;
                                la2 la2Var = this.b;
                                switch (b7) {
                                    case 0:
                                        ((na2) la2Var.e).t0(-2);
                                        break;
                                    case 1:
                                        ((na2) la2Var.e).t0(-3);
                                        break;
                                    default:
                                        ((na2) la2Var.e).m0(view3, (vx8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, na2Var.c);
                        if (!z) {
                            ka2Var.setTextRight(q28.V1);
                            ka2Var.b().setOnClickListener(new oe1((Object) this, (Object) ka2Var, (byte) 12));
                        }
                        int i2 = fqd.i7;
                        ka2Var.setIconsColor(i2);
                        vk2 vk2Var = ka2Var.r;
                        if (vk2Var != null) {
                            vk2Var.getCheckBoxBase().i(an.M(6.0f));
                            CheckBoxBase checkBoxBase = vk2Var.getCheckBoxBase();
                            float f = ka2Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        ka2Var.getCheckBox().b(-1, i2, fqd.e7);
                        ka2Var.d(new f10(this, ka2Var, b4));
                        ka2Var.setShowNextButton(true);
                        EditTextBoldCursor textView = ka2Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new ch(this, ka2Var, b4));
                        textView.setOnKeyListener(new y6(ka2Var, b4));
                        mr5Var = ka2Var;
                        break;
                    case 6:
                        mr5Var = new cnd(context, bqdVar6);
                        break;
                    case 7:
                        ja2 ja2Var = new ja2(this, context, na2Var.a0 ? 1 : 0);
                        ja2Var.e();
                        if (!z) {
                            ja2Var.setTextRight(98);
                            ja2Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: ga2
                                public final /* synthetic */ la2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b7 = b5;
                                    la2 la2Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((na2) la2Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((na2) la2Var.e).t0(-3);
                                            break;
                                        default:
                                            ((na2) la2Var.e).m0(view3, (vx8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        ja2Var.setIconsColor(fqd.i7);
                        ja2Var.d(new f10(this, ja2Var, b5));
                        mr5Var = ja2Var;
                        break;
                    case 8:
                        View fa2Var = new fa2(context, false ? 1 : 0);
                        fa2Var.setTag(-33024);
                        mr5Var = fa2Var;
                        break;
                    case 9:
                        View wbVar = new wb(b2, context, this);
                        wbVar.setTag(-33024);
                        mr5Var = wbVar;
                        break;
                    case 10:
                        tx8 tx8Var = new tx8(context, bqdVar6);
                        tx8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        mr5Var = tx8Var;
                        break;
                }
                return cz6.h(mr5Var, mr5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    cnd cndVar2 = new cnd(context2);
                    cndVar2.d(fqd.a6, fqd.I6, fqd.J6, fqd.K6, fqd.L6);
                    cndVar2.setTypeface(an.o());
                    cndVar2.setHeight(56);
                    view = cndVar2;
                } else if (i == 1) {
                    view = new iua(context2, (dd9) null);
                } else if (i == 2) {
                    view = new mr5(context2);
                } else if (i != 3) {
                    view = i != 4 ? new ond(context2) : new b48(context2);
                } else {
                    f5b f5bVar = new f5b(context2, null);
                    f5bVar.setCallback(new nq2(this, (byte) 15));
                    view = f5bVar;
                }
                return cz6.h(view, view, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View ymdVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new ymd(context3) : new b48(context3) : new ond(context3) : new cnd(context3) : new mr5(context3, 22) : new wod(context3) : new iua(context3, (dd9) null);
                return cz6.h(ymdVar, ymdVar, -1, -2);
            case 3:
                return new zm9(new po4((ro4) obj, (Context) obj2));
            case 4:
                xz0 xz0Var = new xz0(0, null, (Activity) obj2);
                xz0Var.setBackground(null);
                xz0Var.setLayoutParams(new co9(-1, -2));
                return new zm9(xz0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = g09.F(g09.G(3)[i]);
                if (F == 1) {
                    frameLayout = new mr5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new oe(launchActivity, null);
                } else {
                    yt4 yt4Var = new yt4(launchActivity);
                    yt4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    yt4Var.h = textPaint;
                    textPaint.setTextSize(an.M(16.0f));
                    wfa wfaVar = new wfa(launchActivity);
                    yt4Var.a = wfaVar;
                    wfaVar.setReportChanges(true);
                    wfaVar.setDelegate(new al3(yt4Var, b3));
                    wfaVar.setImportantForAccessibility(2);
                    yt4Var.addView(wfaVar, hyg.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = yt4Var;
                }
                frameLayout.setLayoutParams(new co9(-1, -2));
                return new zm9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View mr5Var3 = new mr5(context4);
                    hrd.h(fqd.X5, null, mr5Var3);
                    view2 = mr5Var3;
                } else if (i == 1) {
                    jnd jndVar = new jnd(context4);
                    jndVar.setMultilineDetail(true);
                    hrd.h(fqd.X5, null, jndVar);
                    view2 = jndVar;
                } else if (i == 2) {
                    view2 = new iua(context4, (dd9) null);
                } else if (i != 3) {
                    view2 = new ond(context4);
                } else {
                    View wodVar = new wod(context4);
                    hrd.h(fqd.X5, null, wodVar);
                    view2 = wodVar;
                }
                return cz6.h(view2, view2, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    bqdVar = ((e) notificationsSettingsActivity).resourceProvider;
                    mr5Var2 = new mr5(context5, bqdVar);
                } else if (i == 1) {
                    bqdVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    mr5Var2 = new cnd(context5, bqdVar2);
                } else if (i == 2) {
                    mr5Var2 = new jnd(context5);
                } else if (i == 3) {
                    bqdVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    mr5Var2 = new b48(21, 64, bqdVar3, (Context) obj2, true);
                } else if (i == 4) {
                    mr5Var2 = new iua(context5, (dd9) null);
                } else if (i != 5) {
                    bqdVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    mr5Var2 = new ond(context5, bqdVar5);
                } else {
                    bqdVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    mr5Var2 = new wod(0, bqdVar4, context5);
                }
                return new zm9(mr5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    cndVar = new cnd(context6);
                } else if (i == 1) {
                    cndVar = new wod(context6);
                } else if (i == 3) {
                    cndVar = new mr5(context6);
                } else if (i != 4) {
                    cndVar = new ond(context6);
                } else {
                    cndVar = new he8(context6);
                    cndVar.setTag(-33024);
                }
                return new zm9(cndVar);
            case 9:
                Context context7 = (Context) obj2;
                ep8 ep8Var = new ep8(context7);
                ep8Var.e = new Paint();
                ep8Var.b = new v07[4];
                ep8Var.a = new cp8[4];
                for (int i3 = 0; i3 < 4; i3++) {
                    ep8Var.a[i3] = new cp8(ep8Var, context7);
                    ep8Var.addView(ep8Var.a[i3]);
                    ep8Var.a[i3].setVisibility(4);
                    ep8Var.a[i3].setTag(Integer.valueOf(i3));
                    ep8Var.a[i3].setOnClickListener(new nw6(ep8Var, (byte) 21));
                }
                ep8Var.setDelegate(new yb8(this, (byte) 7));
                return new zm9(ep8Var);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    bqd bqdVar7 = ((so8) obj).M0;
                    do8 do8Var = new do8(context8);
                    do8Var.e = new mj7(do8Var, r12);
                    TextView textView2 = new TextView(context8);
                    do8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    do8Var.addView(textView2, hyg.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    do8Var.b = textView3;
                    hrd.X(textView3, fqd.ig, bqdVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    do8Var.addView(textView3, hyg.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    fo8 fo8Var = new fo8(context8);
                    Paint paint = new Paint();
                    fo8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    fo8Var.b = paint2;
                    fo8Var.c = an.M(16.0f);
                    fo8Var.d = 0;
                    fo8Var.e = 0.0f;
                    fo8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    do8Var.c = fo8Var;
                    do8Var.addView(fo8Var, hyg.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    do8Var.setSeekBarDelegate(new yb8(this, r12));
                    co8Var = do8Var;
                } else {
                    co8 co8Var2 = new co8(context8);
                    co8Var2.setOnClickListener(new nw6(this, (byte) 19));
                    co8Var = co8Var2;
                }
                return new zm9(co8Var);
            case 11:
                bp8 bp8Var = (bp8) obj;
                boolean z3 = bp8Var.v0;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    un8 un8Var = new un8(context9, null);
                    un8Var.setDelegate(new yo8(this));
                    un8Var.getCheckFrame().setVisibility(bp8Var.X == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = un8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context9);
                    frameLayout3.setLayoutParams(new co9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, hyg.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new rwa(1, null, context9);
                } else if (i != 3) {
                    wv3 wv3Var = new wv3(context9, null);
                    wv3Var.setForceDarkTheme(z3);
                    viewGroup2 = wv3Var;
                } else {
                    ymd ymdVar2 = new ymd(23, context9, true);
                    ymdVar2.setLayoutParams(new co9(-1, -2));
                    viewGroup2 = ymdVar2;
                    if (z3) {
                        hrd.W(ymdVar2.a, bp8Var.z0, null);
                        hrd.s(ymdVar2.e, fqd.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = ymdVar2;
                    }
                }
                return new zm9(viewGroup2);
            case 12:
                Context context10 = (Context) obj2;
                gp8 gp8Var = new gp8(context10);
                gp8Var.setWillNotDraw(false);
                vg0 vg0Var = new vg0(context10);
                gp8Var.a = vg0Var;
                vg0Var.setRoundRadius(an.M(4.0f));
                gp8Var.addView(vg0Var, hyg.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context10);
                gp8Var.b = frameLayout4;
                gp8Var.addView(frameLayout4, hyg.e(42, 42, 53));
                fp8 fp8Var = new fp8(context10);
                gp8Var.e = fp8Var;
                fp8Var.setWillNotDraw(false);
                fp8Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
                gp8Var.addView(fp8Var, hyg.e(-1, 16, 83));
                fp8Var.addView(jl4.l(context10, R.drawable.ic_video), hyg.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                gp8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                fp8Var.addView(textView4, hyg.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                vk2 vk2Var2 = new vk2(24, null, context10);
                gp8Var.c = vk2Var2;
                vk2Var2.setDrawBackgroundAsArc(11);
                vk2Var2.b(fqd.Q9, fqd.R9, fqd.P9);
                gp8Var.addView(vk2Var2, hyg.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                vk2Var2.setVisibility(0);
                gp8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new nw6(this, (byte) 23));
                return new zm9(gp8Var);
            case 13:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    iuaVar = new iua(context11, (dd9) null);
                } else if (i == 1) {
                    iuaVar = new wod(context11);
                    hrd.h(fqd.X5, null, iuaVar);
                } else if (i == 2) {
                    iuaVar = new mr5(context11);
                    hrd.h(fqd.X5, null, iuaVar);
                } else if (i == 3) {
                    iuaVar = new cnd(context11);
                    hrd.h(fqd.X5, null, iuaVar);
                } else if (i == 4) {
                    iuaVar = new ond(context11);
                } else if (i != 6) {
                    iuaVar = new wd9((ProxyListActivity) obj, context11);
                    hrd.h(fqd.X5, null, iuaVar);
                } else {
                    iuaVar = new f5b(context11, null);
                    hrd.h(fqd.X5, null, iuaVar);
                }
                return cz6.h(iuaVar, iuaVar, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                q1b q1bVar = (q1b) obj;
                if (i != 0) {
                    FrameLayout l69Var = new l69(context12, (byte) 8);
                    l69Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    q1bVar.n1 = textView5;
                    hrd.X(textView5, fqd.D5, q1bVar.K0);
                    q1bVar.n1.setTextSize(1, 14.0f);
                    q1bVar.n1.setGravity(17);
                    q1bVar.n1.setPadding(0, 0, 0, an.M(8.0f));
                    l69Var.addView(q1bVar.n1, hyg.c(40.0f, -1));
                    frameLayout2 = l69Var;
                } else {
                    frameLayout2 = new n1b(54, q1bVar.K0, context12, false);
                }
                return new zm9(frameLayout2);
            case 15:
                return new zm9(new uxb((vxb) obj, ((vxb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                View ul3Var = i == 0 ? new ul3(context13, false) : new tn6(context13);
                ul3Var.setLayoutParams(new co9(-1, -2));
                return new zm9(ul3Var);
            default:
                return new zm9(new nne((pne) obj, (Context) obj2));
        }
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                na2 na2Var = (na2) obj;
                ex8 ex8Var = na2Var.C1;
                boolean z = na2Var.M;
                int i2 = qo9Var.f;
                View view = qo9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                vx8 vx8Var = (vx8) view;
                                vx8Var.setTag(1);
                                CharSequence charSequence = na2Var.h0;
                                vx8Var.o(charSequence != null ? charSequence : "", oo6.M0(2131754467, null), false);
                                vx8Var.setTag(null);
                                if (!z) {
                                    vx8Var.e.a(ex8Var.b(-3), false);
                                }
                                na2Var.x0(qo9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = qo9Var.b();
                            vx8 vx8Var2 = (vx8) view;
                            vx8Var2.setTag(1);
                            vx8Var2.a.a(na2Var.q0, false);
                            int i3 = b2 - na2Var.I0;
                            vx8Var2.o(na2Var.c0[i3], oo6.M0(z ? 2131743502 : 2131747339, null), true);
                            vx8Var2.setTag(null);
                            if (na2Var.z0 == b2) {
                                EditTextBoldCursor textView = vx8Var2.getTextView();
                                textView.requestFocus();
                                na2Var.d.v(textView);
                                na2Var.z0 = -1;
                            }
                            if (!z) {
                                vx8Var2.e.a(ex8Var.b(i3), false);
                            }
                            na2Var.x0(b2, view);
                            break;
                        }
                    } else {
                        vx8 vx8Var3 = (vx8) view;
                        vx8Var3.setTag(1);
                        CharSequence charSequence2 = na2Var.g0;
                        vx8Var3.o(charSequence2 != null ? charSequence2 : "", oo6.M0(2131746013, null), false);
                        vx8Var3.setTag(null);
                        vx8Var3.e.a(ex8Var.b(-2), false);
                        na2Var.x0(qo9Var.b(), view);
                        break;
                    }
                } else {
                    vx8 vx8Var4 = (vx8) view;
                    vx8Var4.setTag(1);
                    CharSequence charSequence3 = na2Var.f0;
                    vx8Var4.o(charSequence3 != null ? charSequence3 : "", oo6.M0(z ? 2131743500 : 2131746012, null), true);
                    vx8Var4.setTag(null);
                    na2Var.x0(qo9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (qo9Var.f == 3) {
                    cnd cndVar = (cnd) qo9Var.a;
                    int b3 = qo9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = pwa.a;
                                            cndVar.setChecked(gl6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = pwa.a;
                                        cndVar.setChecked(gl6.e(2048));
                                        break;
                                    }
                                } else {
                                    cndVar.setChecked(pwa.x0);
                                    break;
                                }
                            } else {
                                cndVar.setChecked(pwa.w0);
                                break;
                            }
                        } else {
                            cndVar.setChecked(pwa.v0);
                            break;
                        }
                    } else {
                        cndVar.setChecked(pwa.y0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (qo9Var.f == 3) {
                    cnd cndVar2 = (cnd) qo9Var.a;
                    int b4 = qo9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            cndVar2.setChecked(pwa.W0);
                            break;
                        }
                    } else {
                        cndVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // un9
    public final void z(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                na2 na2Var = (na2) this.e;
                int i = qo9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((vx8) qo9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (na2Var.a0) {
                            ea2 ea2Var = na2Var.R;
                            if (ea2Var != null) {
                                ea2Var.f();
                            }
                            na2Var.o0(true);
                        }
                        na2Var.v1 = null;
                        textView.clearFocus();
                        na2Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public la2(zt4 zt4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = zt4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ la2(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public la2(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
