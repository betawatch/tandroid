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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class q30 extends lc9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public q30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ih3 ih3Var = new ih3();
        ih3Var.a = qf6.M0(2131743807, null);
        ih3Var.b = qf6.M0(2131743799, null);
        ih3Var.c = (byte) 0;
        ih3Var.d = (byte) 0;
        ih3Var.e = true;
        ih3Var.f = false;
        ih3Var.g = (byte) 0;
        ih3Var.h = currentTimeMillis;
        ih3Var.i = false;
        ih3Var.j = false;
        ih3Var.k = 2;
        arrayList.add(ih3Var);
        ih3 ih3Var2 = new ih3();
        ih3Var2.a = qf6.M0(2131743806, null);
        ih3Var2.b = qf6.M0(2131743798, null);
        ih3Var2.c = (byte) 1;
        ih3Var2.d = (byte) 2;
        ih3Var2.e = false;
        ih3Var2.f = false;
        ih3Var2.g = (byte) 0;
        ih3Var2.h = currentTimeMillis - 3600;
        ih3Var2.i = false;
        ih3Var2.j = false;
        ih3Var2.k = -1;
        arrayList.add(ih3Var2);
        ih3 ih3Var3 = new ih3();
        ih3Var3.a = qf6.M0(2131743805, null);
        ih3Var3.b = qf6.M0(2131743797, null);
        ih3Var3.c = (byte) 2;
        ih3Var3.d = (byte) 3;
        ih3Var3.e = false;
        ih3Var3.f = true;
        ih3Var3.g = (byte) 0;
        ih3Var3.h = currentTimeMillis - 7200;
        ih3Var3.i = false;
        ih3Var3.j = true;
        ih3Var3.k = -1;
        arrayList.add(ih3Var3);
        ih3 ih3Var4 = new ih3();
        ih3Var4.a = qf6.M0(2131743804, null);
        ih3Var4.b = qf6.M0(2131743796, null);
        ih3Var4.c = (byte) 3;
        ih3Var4.d = (byte) 0;
        ih3Var4.e = false;
        ih3Var4.f = false;
        ih3Var4.g = (byte) 2;
        ih3Var4.h = currentTimeMillis - 10800;
        ih3Var4.i = false;
        ih3Var4.j = false;
        ih3Var4.k = -1;
        arrayList.add(ih3Var4);
        ih3 ih3Var5 = new ih3();
        ih3Var5.a = qf6.M0(2131743803, null);
        ih3Var5.b = qf6.M0(2131743795, null);
        ih3Var5.c = (byte) 4;
        ih3Var5.d = (byte) 0;
        ih3Var5.e = false;
        ih3Var5.f = false;
        ih3Var5.g = (byte) 1;
        ih3Var5.h = currentTimeMillis - 14400;
        ih3Var5.i = false;
        ih3Var5.j = false;
        ih3Var5.k = 2;
        arrayList.add(ih3Var5);
        ih3 ih3Var6 = new ih3();
        ih3Var6.a = qf6.M0(2131743802, null);
        ih3Var6.b = qf6.M0(2131743794, null);
        ih3Var6.c = (byte) 5;
        ih3Var6.d = (byte) 0;
        ih3Var6.e = false;
        ih3Var6.f = false;
        ih3Var6.g = (byte) 0;
        ih3Var6.h = currentTimeMillis - 18000;
        ih3Var6.i = false;
        ih3Var6.j = false;
        ih3Var6.k = -1;
        arrayList.add(ih3Var6);
        ih3 ih3Var7 = new ih3();
        ih3Var7.a = qf6.M0(2131743801, null);
        ih3Var7.b = qf6.M0(2131743793, null);
        ih3Var7.c = (byte) 6;
        ih3Var7.d = (byte) 0;
        ih3Var7.e = false;
        ih3Var7.f = false;
        ih3Var7.g = (byte) 0;
        ih3Var7.h = currentTimeMillis - 21600;
        ih3Var7.i = true;
        ih3Var7.j = false;
        ih3Var7.k = -1;
        arrayList.add(ih3Var7);
        ih3 ih3Var8 = new ih3();
        ih3Var8.a = qf6.M0(2131743800, null);
        ih3Var8.b = qf6.M0(2131743792, null);
        ih3Var8.c = (byte) 0;
        ih3Var8.d = (byte) 0;
        ih3Var8.e = false;
        ih3Var8.f = false;
        ih3Var8.g = (byte) 0;
        ih3Var8.h = currentTimeMillis - 25200;
        ih3Var8.i = true;
        ih3Var8.j = false;
        ih3Var8.k = -1;
        arrayList.add(ih3Var8);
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
    private final void G(pd9 pd9Var, int i) {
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
        int i31 = pd9Var.f;
        if (i31 == 0) {
            hj5 hj5Var = (hj5) pd9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                hj5Var.setText(qf6.M0(2131747623, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                hj5Var.setText(qf6.M0(2131748965, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                hj5Var.setText(qf6.M0(2131750842, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                hj5Var.setText(qf6.M0(2131747605, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                hj5Var.setText(qf6.M0(2131745829, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                hj5Var.setText(qf6.M0(2131742914, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                hj5Var.setText(qf6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    hj5Var.setText(qf6.M0(2131745048, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            uqb uqbVar = (uqb) pd9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = ah7.s1(i2).Z3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                uqbVar.f(qf6.M0(2131748961, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                uqbVar.f(qf6.M0(2131748960, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                uqbVar.f(qf6.M0(2131748962, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                uqbVar.g(qf6.M0(2131748964, null), qf6.M0(2131748963, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                uqbVar.f(qf6.M0(2131751747, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                uqbVar.f(qf6.M0(2131746942, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                uqbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                uqbVar.g(qf6.M0(2131747590, "NotificationsService"), qf6.M0(2131747587, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.I3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                uqbVar.g(qf6.M0(2131747589, "NotificationsServiceConnection"), qf6.M0(2131747588, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.J3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                uqbVar.f(qf6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                uqbVar.f(qf6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                uqbVar.f(qf6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                uqbVar.f(qf6.M0(2131748959, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                uqbVar.f(qf6.M0(2131743252, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                uqbVar.f(qf6.M0(2131754287, "AllAccounts"), ah7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            brb brbVar = (brb) pd9Var.a;
            brbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                brbVar.a(qf6.M0(2131745823, "ResetAllNotifications"), qf6.M0(2131743524, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    grb grbVar = (grb) pd9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        grbVar.setText(qf6.M0(2131745047, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            osb osbVar = (osb) pd9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = ah7.s1(i30).Z3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", qf6.M0(2131751556, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = qf6.M0(2131747869, "NoSound");
                }
                osbVar.c(qf6.M0(2131742876, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    osbVar.c(qf6.M0(2131745987, "RepeatNotifications"), i32 == 0 ? qf6.M0(2131745986, "RepeatNotificationsNever") : i32 < 60 ? qf6.G(i32, "Minutes", new Object[0]) : qf6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                osbVar.c(qf6.M0(2131743252, "Vibrate"), qf6.M0(2131743251, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                osbVar.c(qf6.M0(2131743252, "Vibrate"), qf6.M0(2131745078, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                osbVar.c(qf6.M0(2131743252, "Vibrate"), qf6.M0(2131743250, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                osbVar.c(qf6.M0(2131743252, "Vibrate"), qf6.M0(2131748466, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                osbVar.c(qf6.M0(2131743252, "Vibrate"), qf6.M0(2131747535, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        qt7 qt7Var = (qt7) pd9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = ah7.s1(i15).Z3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = qf6.M0(2131747592, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = qf6.M0(2131747646, null);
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
                        M0 = qf6.M0(2131747650, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = qf6.M0(2131747635, null);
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
                            sb.append(qf6.M0(2131747606, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(qf6.M0(2131747608, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = qf6.e1(i21);
                            sb.append(qf6.a0("NotificationsOffUntil", null, 2131747607, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(qf6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(qf6.M0(2131743897, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(qf6.M0(2131747608, "NotificationsOff"));
                        } else {
                            sb.append(qf6.M0(2131747606, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(qf6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(qf6.M0(2131747608, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(qf6.M0(2131747649, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(qf6.M0(2131747648, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                qt7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = qf6.M0(2131747621, null);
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
        qt7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(pd9 pd9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = true;
        if (i9 == 0) {
            uqb uqbVar = (uqb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                uqbVar.f(qf6.M0(2131743511, null), mka.B, false);
                return;
            }
            if (i == passcodeActivity.O) {
                uqbVar.f(qf6.M0(2131745553, null), mka.y, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = qf6.M0(2131742799, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    uqbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = qf6.M0(2131742800, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            uqbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            osb osbVar = (osb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                osbVar.b(qf6.M0(2131752517, null), true);
                if (mka.q.isEmpty()) {
                    int i10 = wtb.E6;
                    osbVar.setTag(Integer.valueOf(i10));
                    uub.X(osbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = wtb.G6;
                    osbVar.setTag(Integer.valueOf(i11));
                    uub.X(osbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = mka.w;
                osbVar.c(qf6.M0(2131753785, null), i12 == 0 ? qf6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? qf6.a0("AutoLockInTime", null, 2131753783, qf6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? qf6.a0("AutoLockInTime", null, 2131753783, qf6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : qf6.a0("AutoLockInTime", null, 2131753783, qf6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = wtb.G6;
                osbVar.setTag(Integer.valueOf(i13));
                uub.X(osbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                osbVar.b(qf6.M0(2131751390, null), false);
                int i14 = wtb.q7;
                osbVar.setTag(Integer.valueOf(i14));
                uub.X(osbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    r38 r38Var = (r38) view;
                    r38Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    r38Var.a.d();
                    return;
                }
                return;
            }
            hj5 hj5Var = (hj5) view;
            hj5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                hj5Var.setText(qf6.M0(2131745555, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    hj5Var.setText(qf6.M0(2131742712, null));
                    return;
                }
                return;
            }
        }
        grb grbVar = (grb) view;
        if (i == passcodeActivity.H) {
            grbVar.setText(qf6.M0(2131747369, null));
            grbVar.setBackground(null);
            grbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            grbVar.setText(qf6.M0(2131753782, null));
            grbVar.getTextView().setGravity(qf6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            grbVar.setText(qf6.M0(2131742711, null));
            grbVar.getTextView().setGravity(qf6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            grbVar.setText(qf6.M0(2131745554, null));
            grbVar.getTextView().setGravity(qf6.a0 ? 5 : 3);
        }
    }

    private final void I(pd9 pd9Var, int i) {
        ce8 ce8Var = (ce8) this.e;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ld8 ld8Var = (ld8) view;
                ld8Var.setTag(Integer.valueOf(i));
                if (i == ce8Var.E) {
                    ld8Var.a(ce8Var.O, qf6.M0(2131743750, null));
                    return;
                } else {
                    if (i == ce8Var.F) {
                        ld8Var.a(ce8Var.P, qf6.M0(2131743751, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        nd8 nd8Var = (nd8) view;
        nd8Var.setTag(Integer.valueOf(i));
        if (i == ce8Var.b) {
            nd8Var.a(qf6.M0(2131751083, null), 0, ce8Var.H);
            return;
        }
        if (i == ce8Var.r) {
            nd8Var.a(qf6.M0(2131749048, null), -100, ce8Var.Q);
            return;
        }
        if (i == ce8Var.d) {
            nd8Var.a(qf6.M0(2131751726, null), -100, ce8Var.J);
            return;
        }
        if (i == ce8Var.c) {
            nd8Var.a(qf6.M0(2131750814, null), -100, ce8Var.I);
            return;
        }
        if (i == ce8Var.f) {
            nd8Var.a(qf6.M0(2131742490, null), -100, ce8Var.K);
            return;
        }
        if (i == ce8Var.e) {
            nd8Var.a(qf6.M0(2131745659, null), -100, ce8Var.L);
            return;
        }
        if (i == ce8Var.w) {
            nd8Var.a(qf6.M0(2131743159, null), 0, ce8Var.S);
            return;
        }
        if (i == ce8Var.s) {
            nd8Var.a(qf6.M0(2131745177, null), -100, ce8Var.R);
            return;
        }
        if (i == ce8Var.x) {
            nd8Var.a(qf6.M0(2131749287, null), 0, ce8Var.T);
            return;
        }
        if (i == ce8Var.y) {
            nd8Var.a(qf6.M0(2131745079, null), 0, ce8Var.V);
        } else if (i == ce8Var.h) {
            nd8Var.a(qf6.M0(2131750803, null), 0, ce8Var.M);
        } else if (i == ce8Var.n) {
            nd8Var.a(qf6.M0(2131745005, null), 0, ce8Var.N);
        }
    }

    private final void J(pd9 pd9Var, int i) {
        boolean Q0;
        ke8 ke8Var = (ke8) this.e;
        cs6 cs6Var = ke8Var.K;
        ArrayList arrayList = ke8Var.n;
        ArrayList arrayList2 = ke8Var.c;
        HashMap hashMap = ke8Var.b;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            dd8 dd8Var = (dd8) view;
            dd8Var.setItemSize(ke8Var.S);
            bf0 imageView = dd8Var.getImageView();
            dd8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (cs6Var != null) {
                ms6 ms6Var = (ms6) cs6Var.e.get(i);
                dd8Var.e(ms6Var, arrayList2.size() > 1, true, false, false);
                int i3 = ms6Var.C;
                dd8Var.c(ke8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(ms6Var.I);
            } else {
                qs6 qs6Var = (qs6) ke8Var.f.get(i);
                dd8Var.f(qs6Var);
                dd8Var.getVideoInfoContainer().setVisibility(4);
                dd8Var.c(ke8Var.e ? arrayList2.indexOf(qs6Var.B) : -1, hashMap.containsKey(qs6Var.B), false);
                Q0 = PhotoViewer.Q0(qs6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            dd8Var.getCheckBox().setVisibility((ke8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = ke8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            ms6 ms6Var2 = (ms6) cs6Var.e.get(i);
            oka okaVar = (oka) view;
            okaVar.setPhotoEntry(ms6Var2);
            okaVar.b(hashMap.containsKey(Integer.valueOf(ms6Var2.C)), false);
            okaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            qqb qqbVar = (qqb) view;
            if (i < arrayList.size()) {
                qqbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                qqbVar.o(R.drawable.msg_clear_recent, qf6.M0(2131752024, null), false);
            }
        }
    }

    private final void K(pd9 pd9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        pe8 pe8Var = (pe8) pd9Var.a;
        int M = pl.M(85.0f);
        int M2 = i != 0 ? pl.M(6.0f) : 0;
        pe8Var.f = M;
        ei2 ei2Var = pe8Var.c;
        bf0 bf0Var = pe8Var.a;
        oe8 oe8Var = pe8Var.e;
        pe8Var.h = M2;
        ((FrameLayout.LayoutParams) pe8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) bf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) oe8Var.getLayoutParams()).rightMargin = M2;
        bf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof ms6)) {
            if (obj instanceof qs6) {
                qs6 qs6Var = (qs6) obj;
                pe8Var.setTag(qs6Var);
                pe8Var.setImage(qs6Var);
                oe8Var.setVisibility(4);
                ei2Var.a.f(-1, true, false);
                ei2Var.setVisibility(0);
                return;
            }
            return;
        }
        ms6 ms6Var = (ms6) obj;
        int i2 = ms6Var.C;
        pe8Var.setTag(ms6Var);
        oe8Var.setVisibility(4);
        String str = ms6Var.c;
        if (str != null) {
            bf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (ms6Var.I != null) {
            bf0Var.s(ms6Var.J, ms6Var.K, true);
            if (!ms6Var.b || ms6Var.d()) {
                StringBuilder l = ep9.l(i2, "thumb://", ":");
                l.append(ms6Var.I);
                bf0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                oe8Var.setVisibility(0);
                pe8Var.d.setText(pl.h0(ms6Var.E, false, false));
                bf0Var.p("vthumb://" + i2 + ":" + ms6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            bf0Var.setImageResource(R.drawable.nophotos);
        }
        ei2Var.a.f(-1, true, false);
        ei2Var.setVisibility(0);
    }

    private final void L(pd9 pd9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        switch (i4) {
            case 1:
                osb osbVar = (osb) view;
                uub.X(osbVar.getTextView(), wtb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    osbVar.b(qf6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    uub.X(osbVar.getTextView(), wtb.p7, null);
                    osbVar.b(qf6.M0(2131751537, null), false);
                    break;
                }
                break;
            case 2:
                hj5 hj5Var = (hj5) view;
                if (i == proxyListActivity.h) {
                    hj5Var.setText(qf6.M0(2131746319, null));
                    break;
                }
                break;
            case 3:
                uqb uqbVar = (uqb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    uqbVar.f(qf6.M0(2131743421, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    uqbVar.f(qf6.M0(2131743423, null), mka.V0, true);
                    break;
                }
                break;
            case 4:
                grb grbVar = (grb) view;
                if (i == proxyListActivity.y) {
                    grbVar.setText(qf6.M0(2131746317, null));
                    break;
                }
                break;
            case 5:
                r29 r29Var = (r29) view;
                lka lkaVar = (lka) arrayList2.get(i - proxyListActivity.n);
                r29Var.setProxy(lkaVar);
                r29Var.setChecked(mka.w1 == lkaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                r29Var.h = contains;
                r29Var.f.a(contains, false);
                r29Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    ssa ssaVar = (ssa) view;
                    ArrayList arrayList3 = new ArrayList(s29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = qf6.a0(null, null, 2131746316, arrayList3.get(i5));
                    }
                    ssaVar.setCallback(new zf8((byte) 9));
                    ssaVar.b(mka.W0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(pd9 pd9Var, int i) {
        TextView textView;
        tpa tpaVar = (tpa) this.e;
        int i2 = pd9Var.f;
        if (i2 == 0) {
            ((qpa) pd9Var.a).setDialog(tpa.y0(i - 1));
        } else {
            if (i2 != 1 || (textView = tpaVar.k1) == null) {
                return;
            }
            textView.setText(qf6.a0("SharingLiveLocationTitle", null, 2131745104, qf6.G(kh6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(pd9 pd9Var, int i) {
        vkb vkbVar = (vkb) pd9Var.a;
        wkb wkbVar = (wkb) this.d;
        ArrayList arrayList = wkbVar.x;
        String str = arrayList == null ? null : ((ew6) arrayList.get(i)).a;
        int direction = wkbVar.getDirection();
        int i2 = vkb.h;
        vkbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            vkbVar.setImageDrawable(tx3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = vkbVar.b;
                if (!(drawable instanceof em) || ((em) drawable).h() != parseLong) {
                    vkbVar.setImageDrawable(em.m(ygc.t0, parseLong, null, vkbVar.f.d()));
                }
            } catch (Exception unused) {
                vkbVar.setImageDrawable(null);
            }
        }
        if (vkbVar.d != direction) {
            vkbVar.d = direction;
            vkbVar.requestLayout();
        }
    }

    private final void O(pd9 pd9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (pd9Var.f == 0) {
            nh3 nh3Var = (nh3) pd9Var.a;
            nh3Var.t2 = i != arrayList.size() - 1;
            nh3Var.setDialog((ih3) arrayList.get(i));
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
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
                int b2 = pd9Var.b();
                if (b2 != 1) {
                    i = ((e) ((uu9) obj)).currentAccount;
                    if (!MediaController.v0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = pd9Var.b();
                p82 p82Var = (p82) obj;
                if (b3 == p82Var.G0 || b3 == p82Var.S0 || b3 == p82Var.N0 || b3 == p82Var.R0 || b3 == p82Var.O0 || b3 == p82Var.T0 || b3 == p82Var.P0 || b3 == p82Var.Q0 || b3 == p82Var.U0 || b3 == p82Var.V0 || b3 == p82Var.Z0.b || b3 == p82Var.Y0.b || b3 == p82Var.X0) {
                    break;
                }
                break;
            case 2:
                int b4 = pd9Var.b();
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
                int b5 = pd9Var.b();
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
                if (op8.G(3)[pd9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = pd9Var.b();
                wl6 wl6Var = (wl6) obj;
                if (b6 == wl6Var.c || b6 == wl6Var.d || b6 == wl6Var.e || b6 == wl6Var.f || b6 == wl6Var.h || b6 == wl6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = pd9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = pd9Var.b();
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
                ke8 ke8Var = (ke8) obj;
                if (ke8Var.K == null) {
                    if (TextUtils.isEmpty(ke8Var.w)) {
                        if (pd9Var.f != 3) {
                        }
                    } else if (pd9Var.b() >= ke8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = pd9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (pd9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (pd9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        bra braVar;
        bra braVar2;
        bra braVar3;
        bra braVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        braVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = braVar.M();
        if (size <= 0) {
            if (M) {
                braVar2 = ((e) proxyListActivity).simpleActionBar;
                braVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        braVar3 = ((e) proxyListActivity).simpleActionBar;
        braVar3.Y(size, M);
        if (M) {
            return;
        }
        braVar4 = ((e) proxyListActivity).simpleActionBar;
        braVar4.f0();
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
        lka lkaVar = (lka) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(lkaVar)) {
            arrayList.remove(lkaVar);
        } else {
            arrayList.add(lkaVar);
        }
        h(i, 1);
        E();
    }

    @Override // sc9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((p82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((aj4) obj).h.size();
            case 5:
                int size = ((wj4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((fo4) obj).F.size();
            case 7:
                return ((wl6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((wc8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((ce8) obj).G;
            case 12:
                ke8 ke8Var = (ke8) obj;
                ArrayList arrayList = ke8Var.n;
                ArrayList arrayList2 = ke8Var.f;
                cs6 cs6Var = ke8Var.K;
                if (cs6Var != null) {
                    return cs6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!ke8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(ke8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                hi8 hi8Var = photoViewer.d;
                if (hi8Var == null || hi8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return kh6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((wkb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((voc) obj).h.size();
        }
    }

    @Override // sc9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((aj4) obj).m0.get(i);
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
                return ((lka) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((wkb) this.d).x == null) {
                    return 0L;
                }
                return ((ew6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((soc) ((voc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // sc9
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
                p82 p82Var = (p82) obj;
                if (i == p82Var.N0 || i == p82Var.R0 || i == p82Var.S0 || i == p82Var.O0 || i == p82Var.P0 || i == p82Var.Q0 || i == p82Var.T0 || i == p82Var.Y0.b || i == p82Var.Z0.b) {
                    return 10;
                }
                if (i == p82Var.x0 || i == p82Var.E0 || i == p82Var.I0 || i == p82Var.A0) {
                    return 0;
                }
                if (i == p82Var.D0) {
                    return 1;
                }
                if (i == p82Var.H0 || i == p82Var.J0 || i == p82Var.C0 || i == p82Var.W0) {
                    return 2;
                }
                if (i == p82Var.G0 || i == p82Var.U0 || i == p82Var.X0) {
                    return 3;
                }
                if (i == p82Var.y0) {
                    return 4;
                }
                if (i == p82Var.z0) {
                    return 11;
                }
                if (i == p82Var.B0) {
                    return 7;
                }
                if (i == p82Var.K0 || i == p82Var.L0 || i == p82Var.V0) {
                    return 6;
                }
                if (i == p82Var.M0) {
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
                return op8.F(((wn4) ((fo4) obj).F.get(i)).b);
            case 7:
                wl6 wl6Var = (wl6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == wl6Var.c || i == wl6Var.d || i == wl6Var.e || i == wl6Var.f || i == wl6Var.h) {
                    return 1;
                }
                if (i == wl6Var.n) {
                    return 2;
                }
                return i == wl6Var.r ? 3 : 4;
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
                ce8 ce8Var = (ce8) obj;
                return (i == ce8Var.E || i == ce8Var.F) ? 1 : 0;
            case 12:
                ke8 ke8Var = (ke8) obj;
                ArrayList arrayList = ke8Var.f;
                if (ke8Var.Z) {
                    return 2;
                }
                if (ke8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != ke8Var.n.size() ? 3 : 4;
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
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
        ms3 o;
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
        ms3 o2;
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
        qqb qqbVar;
        int i33;
        uoc uocVar;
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
                i2 = ((e) ((uu9) obj2)).currentAccount;
                boolean v0 = MediaController.v0(i2);
                int i36 = pd9Var.f;
                View view = pd9Var.a;
                if (i36 == 0) {
                    ((hj5) view).setText(qf6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((uqb) view).f(qf6.M0(2131753903, null), v0, false);
                    break;
                } else if (i36 == 2) {
                    osb osbVar = (osb) view;
                    osbVar.setEnabled(v0);
                    osbVar.c(qf6.M0(2131753907, null), qf6.M0(((c40) kod.c.a()) == c40.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((grb) view).setText(qf6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                p82 p82Var = (p82) obj2;
                boolean z8 = p82Var.q0;
                djc djcVar = p82Var.Y0;
                djc djcVar2 = p82Var.Z0;
                stb stbVar = p82Var.c;
                boolean z9 = p82Var.J;
                int i37 = pd9Var.f;
                View view2 = pd9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        dn8 dn8Var = (dn8) view2;
                                        dn8Var.setDivider(false);
                                        if (i == p82Var.N0) {
                                            dn8Var.a(qf6.M0(2131746838, null), qf6.M0(2131746837, null), kp5.c, R.drawable.filled_poll_view_24, !p82Var.m0);
                                        } else {
                                            if (i == p82Var.R0) {
                                                dn8Var.a(qf6.M0(2131746863, null), qf6.M0(2131746862, null), kp5.f, R.drawable.filled_poll_multiple_24, p82Var.n0);
                                            } else if (i == p82Var.P0) {
                                                dn8Var.a(qf6.M0(2131746861, null), qf6.M0(2131746860, null), kp5.w, R.drawable.filled_poll_revote_24, p82Var.g0);
                                            } else if (i == p82Var.O0) {
                                                dn8Var.a(qf6.M0(2131746865, null), qf6.M0(2131746864, null), kp5.s, R.drawable.filled_poll_add_24, p82Var.i0);
                                            } else if (i == p82Var.Q0) {
                                                dn8Var.a(qf6.M0(2131746836, null), qf6.M0(2131746835, null), kp5.h, R.drawable.filled_poll_shuffle_24, p82Var.h0);
                                            } else if (i == p82Var.S0) {
                                                dn8Var.a(qf6.M0(2131746840, null), qf6.M0(2131746839, null), kp5.n, R.drawable.filled_poll_correct_24, p82Var.o0);
                                            } else if (i == djcVar2.b) {
                                                dn8Var.a(qf6.M0(2131746851, null), qf6.M0(2131746850, null), kp5.e, R.drawable.filled_location, djcVar2.a);
                                            } else if (i == djcVar.b) {
                                                dn8Var.a(qf6.M0(2131746843, null), qf6.M0(2131746842, null), kp5.d, R.drawable.msg_folders_groups, djcVar.a);
                                            } else if (i == p82Var.T0) {
                                                dn8Var.a(qf6.M0(2131746849, null), qf6.M0(2131746848, null), kp5.r, R.drawable.filled_poll_deadline_24, (p82Var.j0 == 0 && p82Var.k0 == 0) ? false : true);
                                                dn8Var = dn8Var;
                                                dn8Var.setDivider((p82Var.j0 == 0 && p82Var.k0 == 0) ? false : true);
                                            }
                                            dn8Var = dn8Var;
                                        }
                                        if (i == p82Var.S0) {
                                            dn8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == p82Var.O0) {
                                            Switch checkBox = dn8Var.getCheckBox();
                                            if (!p82Var.o0 && !p82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            dn8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                qqb qqbVar2 = (qqb) view2;
                                if (i == p82Var.X0) {
                                    String M04 = qf6.M0(2131746859, null);
                                    ArrayList arrayList = p82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        G = qf6.M0(2131745523, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = qf6.i0(2131750473, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = qf6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    qqbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == p82Var.U0) {
                                    p82Var.i0(qqbVar2, false);
                                    break;
                                } else {
                                    qqbVar2.g(-1, wtb.Zl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int v02 = wtb.v0(wtb.N6, stbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(v02, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.k7, stbVar), mode));
                                    p82Var.A1 = drawable;
                                    p82Var.B1 = drawable2;
                                    qqbVar2.p(qf6.M0(z9 ? 2131743704 : 2131754464, null), new qo2(drawable, drawable2), false);
                                    qqbVar2.x = 20;
                                    qqbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            grb grbVar = (grb) view2;
                            grbVar.setFixedSize(0);
                            new qo2(new ColorDrawable(wtb.v0(wtb.a7, stbVar)), wtb.W0(context, R.drawable.greydivider_bottom, wtb.b7)).x = true;
                            if (i == p82Var.C0) {
                                grbVar.setText(qf6.M0(2131754465, null));
                                break;
                            } else if (i == p82Var.J0) {
                                grbVar.setFixedSize(12);
                                grbVar.setText(null);
                                break;
                            } else {
                                int i38 = p82Var.V - p82Var.b0;
                                if (i38 <= 0) {
                                    grbVar.setText(qf6.M0(z9 ? 2131743744 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    grbVar.setText(qf6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == p82Var.W0) {
                                    grbVar.setText(qf6.M0(2131746852, null));
                                    break;
                                } else {
                                    grbVar.setText(qf6.a0(null, null, 2131754463, qf6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        uqb uqbVar = (uqb) view2;
                        if (i == p82Var.K0) {
                            uqbVar.f(qf6.M0(2131743729, null), p82Var.r0, p82Var.L0 != -1);
                            uqbVar.e(null, true);
                            break;
                        } else if (i == p82Var.L0) {
                            uqbVar.f(qf6.M0(2131743728, null), p82Var.s0, false);
                            uqbVar.e(null, true);
                            break;
                        } else if (i == p82Var.V0) {
                            uqbVar.f(qf6.M0(2131746853, null), p82Var.l0, false);
                            uqbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    hj5 hj5Var = (hj5) view2;
                    if (i == p82Var.x0) {
                        hj5Var.getTextView().setGravity(19);
                        hj5Var.setText(qf6.M0(z9 ? 2131743690 : 2131746879, null));
                        break;
                    } else if (i == p82Var.A0) {
                        hj5Var.getTextView().setGravity(19);
                        hj5Var.setText(qf6.M0(2131754466, null));
                        break;
                    } else {
                        hj5Var.getTextView().setGravity((qf6.a0 ? 5 : 3) | 16);
                        if (i == p82Var.E0) {
                            if (z8) {
                                hj5Var.setText(qf6.M0(2131746161, null));
                                break;
                            } else {
                                hj5Var.setText(qf6.M0(z9 ? 2131743708 : 2131754231, null));
                                break;
                            }
                        } else if (i == p82Var.I0) {
                            hj5Var.setText(qf6.M0(2131745207, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                ms3 ms3Var = dataAutoDownloadActivity.H;
                int i40 = pd9Var.f;
                View view3 = pd9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    grb grbVar2 = (grb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        grbVar2.setText(qf6.M0(2131753828, null));
                                        grbVar2.setFixedSize(0);
                                        grbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                grbVar2.setText(qf6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                grbVar2.setText(qf6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                grbVar2.setText(qf6.M0(2131753806, null));
                                            }
                                            grbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            grbVar2.setText(null);
                                            grbVar2.setFixedSize(12);
                                            grbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                qt7 qt7Var = (qt7) view3;
                                qt7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = qf6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = qf6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = qf6.M0(2131753794, null);
                                            qt7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = qf6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ns3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ns3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ns3.q(i8).o();
                                }
                                long j = o.b[ns3.x(i7)];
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
                                                    sb.append(qf6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(qf6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(qf6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(qf6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(qf6.M0(2131753811, null));
                                            } else {
                                                sb.append(qf6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, pl.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(qf6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(qf6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(qf6.a0("AutoDownloadOnUpToFor", null, 2131753805, pl.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(qf6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(qf6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    qt7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                qt7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.r0((ssa) view3);
                            break;
                        }
                    } else {
                        hj5 hj5Var2 = (hj5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            hj5Var2.setText(qf6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            hj5Var2.setText(qf6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    uqb uqbVar2 = (uqb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        uqbVar2.setDrawCheckRipple(true);
                        uqbVar2.f(qf6.M0(2131753815, null), ms3Var.g, false);
                        uqbVar2.setTag(Integer.valueOf(ms3Var.g ? wtb.f6 : wtb.e6));
                        uub.h(ms3Var.g ? wtb.f6 : wtb.e6, null, uqbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = pd9Var.f;
                View view4 = pd9Var.a;
                switch (i42) {
                    case 1:
                        osb osbVar2 = (osb) view4;
                        osbVar2.setCanDisable(false);
                        uub.X(osbVar2.getTextView(), wtb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            osbVar2.setIcon(0);
                            int i43 = ah7.e1().getInt("VoipDataSaving", brc.c());
                            osbVar2.c(qf6.M0(2131742864, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : qf6.M0(2131743431, null) : qf6.M0(2131743434, null) : qf6.M0(2131743432, null) : qf6.M0(2131743433, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                osbVar2.setIcon(0);
                                osbVar2.b(qf6.M0(2131746315, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    osbVar2.setIcon(0);
                                    osbVar2.setCanDisable(true);
                                    uub.X(osbVar2.getTextView(), wtb.p7, null);
                                    osbVar2.b(qf6.M0(2131745822, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        osbVar2.setIcon(0);
                                        osbVar2.b(qf6.M0(2131746557, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        hj5 hj5Var3 = (hj5) view4;
                        if (i == dataSettingsActivity.d) {
                            hj5Var3.setText(qf6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            hj5Var3.setText(qf6.M0(2131751633, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            hj5Var3.setText(qf6.M0(2131752569, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            hj5Var3.setText(qf6.M0(2131746325, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            hj5Var3.setText(qf6.M0(2131744074, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            hj5Var3.setText(qf6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            hj5Var3.setText(qf6.M0(2131745630, null));
                            break;
                        }
                        break;
                    case 3:
                        uqb uqbVar3 = (uqb) view4;
                        if (i == dataSettingsActivity.E) {
                            uqbVar3.f(qf6.M0(2131751101, null), mka.w0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                uqbVar3.f("(beta only) Show MKV as Video", mka.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                uqbVar3.f("(beta only) Stream All Videos", mka.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = qf6.M0(2131753750, null);
                                boolean z11 = mka.a;
                                uqbVar3.f(M05, hc6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = qf6.M0(2131753748, null);
                                boolean z12 = mka.a;
                                uqbVar3.f(M06, hc6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        grb grbVar3 = (grb) view4;
                        if (i == dataSettingsActivity.I) {
                            grbVar3.setText(qf6.M0(2131751115, null));
                            break;
                        }
                        break;
                    case 5:
                        qt7 qt7Var2 = (qt7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = qf6.M0(2131745631, null);
                            uy9 uy9Var = z4f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = uy9Var.c(i32);
                            a = z4f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = qf6.M0(2131745638, null);
                                uy9 uy9Var2 = z4f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = uy9Var2.c(i31);
                                a = z4f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = qf6.M0(2131745640, null);
                                    uy9 uy9Var3 = z4f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = uy9Var3.c(i30);
                                    z3 = z4f.c.a();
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
                                                    sb2.append(qf6.M0(2131747915, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(qf6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(qf6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", pl.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(qf6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", pl.j0(jArr[ns3.x(8)], true, false)));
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
                                    qt7Var2.setAnimationsEnabled(true);
                                    qt7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = qf6.M0(2131742425, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ns3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ns3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = qf6.M0(2131742427, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ns3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ns3.q(i27).p();
                                    } else {
                                        M02 = qf6.M0(2131742426, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = ns3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ns3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        qt7Var2.setAnimationsEnabled(true);
                                        qt7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    qt7Var2.setAnimationsEnabled(true);
                                    qt7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        qt7Var2.setAnimationsEnabled(true);
                        qt7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        qqb qqbVar3 = (qqb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                qqbVar3.r(qf6.M0(2131744456, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                qqbVar = qqbVar3;
                                qqbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                qqbVar = qqbVar3;
                                String M07 = qf6.M0(2131744456, null);
                                long j2 = dataSettingsActivity.Y;
                                qqbVar.r(M07, j2 <= 0 ? "" : pl.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                qqbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            qqbVar = qqbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                t7b c4 = t7b.c(i33);
                                qqbVar.r(qf6.M0(2131748041, null), pl.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(mka.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(mka.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    qqbVar.r(qf6.M0(2131744460, null), qf6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748934 : 2131745552, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                qqbVar = qqbVar;
                            }
                        }
                        qqbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                yi4 yi4Var = (yi4) pd9Var.a;
                int id = yi4Var.b != null ? yi4Var.getId() : -1;
                wi4 wi4Var = (wi4) ((aj4) obj2).h.get(i);
                yi4Var.b = wi4Var;
                yi4Var.e = i;
                yi4Var.setContentDescription(wi4Var.b);
                yi4Var.requestLayout();
                boolean z18 = yi4Var.n;
                wi4 wi4Var2 = yi4Var.b;
                if (z18 != (wi4Var2 != null && wi4Var2.g)) {
                    pm.release(yi4Var, yi4Var.r);
                    pm.release(yi4Var, yi4Var.P);
                    pm.release(yi4Var, yi4Var.R);
                    pm.release(yi4Var, yi4Var.T);
                    if (yi4Var.m0) {
                        yi4Var.r = pm.update(yi4Var.b.g ? 26 : 0, yi4Var, yi4Var.r, yi4Var.s);
                        yi4Var.P = pm.update(yi4Var.b.g ? 26 : 0, yi4Var, yi4Var.P, yi4Var.Q);
                        yi4Var.R = pm.update(yi4Var.b.g ? 26 : 0, yi4Var, yi4Var.R, yi4Var.S);
                        yi4Var.T = pm.update(yi4Var.b.g ? 26 : 0, yi4Var, yi4Var.T, yi4Var.U);
                    }
                    yi4Var.n = yi4Var.b.g;
                }
                if (id != yi4Var.getId()) {
                    yi4Var.l0 = yi4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                fy0 fy0Var = (fy0) pd9Var.a;
                wj4 wj4Var = (wj4) obj2;
                ArrayList arrayList2 = wj4Var.r1;
                ArrayList arrayList3 = wj4Var.q1;
                if (i < arrayList3.size()) {
                    uub.s(fy0Var.getImageView(), wtb.J5, null, PorterDuff.Mode.MULTIPLY);
                    gg7 gg7Var = (gg7) arrayList3.get(i);
                    uub.X(fy0Var.getTextView(), wtb.j5, null);
                    int i46 = gg7Var.g;
                    int i47 = ah7.v5;
                    int i48 = i46 & 31;
                    fy0Var.a(u87.C5(tx3.m(gg7Var.b, fy0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), gg7Var.c, fy0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new kq4(wj4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, gg7Var.m), false);
                    fy0Var.getTextView().setEmojiColor(wtb.v0(wtb.Fi, wj4Var.H0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!gg7Var.a(k5.a(wj4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    fy0Var.setChecked(z7);
                    break;
                } else {
                    fy0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = fy0Var.getImageView();
                    int i50 = wtb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    uub.x(imageView, drawable3, i50, null, mode2);
                    uub.x(fy0Var.getImageView(), drawable4, wtb.k7, null, mode2);
                    qo2 qo2Var = new qo2(drawable3, drawable4);
                    uub.X(fy0Var.getTextView(), wtb.q6, null);
                    fy0Var.a(qf6.M0(2131751673, null), 0, qo2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = pd9Var.a;
                wn4 wn4Var = (wn4) ((fo4) obj2).F.get(i);
                int i51 = wn4Var.b;
                fo foVar = wn4Var.f;
                String str2 = wn4Var.a;
                int F = op8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            eo4 eo4Var = (eo4) view5;
                            eo4Var.f = str2.toString();
                            eo4Var.d = ((Float) foVar.get(null)).floatValue();
                            eo4Var.b = wn4Var.d;
                            eo4Var.c = wn4Var.e;
                            eo4Var.e = foVar;
                            eo4Var.invalidate();
                            break;
                        }
                    } else {
                        hj5 hj5Var4 = (hj5) view5;
                        hj5Var4.setTextColor(wtb.w0(null, wtb.L6, false));
                        hj5Var4.setText(str2);
                        break;
                    }
                } else {
                    jd jdVar = (jd) view5;
                    jdVar.setTextColor(wtb.w0(null, wtb.j5, false));
                    jdVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                wl6 wl6Var = (wl6) obj2;
                int i52 = pd9Var.f;
                View view6 = pd9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                grb grbVar4 = (grb) view6;
                                if (i == wl6Var.s) {
                                    grbVar4.setText(qf6.M0(2131748485, null));
                                    break;
                                }
                            }
                        } else {
                            osb osbVar3 = (osb) view6;
                            if (i == wl6Var.r) {
                                uub.X(osbVar3.getTextView(), wtb.p7, null);
                                osbVar3.b(qf6.M0(2131748484, null), false);
                                break;
                            }
                        }
                    } else {
                        brb brbVar = (brb) view6;
                        if (i == wl6Var.c) {
                            brbVar.b(R.drawable.msg_contact_add, qf6.M0(2131754461, null), qf6.M0(2131754460, null), true);
                            break;
                        } else if (i == wl6Var.d) {
                            brbVar.b(R.drawable.msg_permissions, qf6.M0(2131745233, null), qf6.M0(2131745232, null), true);
                            break;
                        } else if (i == wl6Var.e) {
                            brbVar.b(R.drawable.msg_clearcache, qf6.M0(2131752055, null), qf6.M0(2131752051, null), true);
                            break;
                        } else if (i == wl6Var.f) {
                            brbVar.b(R.drawable.msg_newphone, qf6.M0(2131752510, null), qf6.M0(2131752509, null), true);
                            break;
                        } else if (i == wl6Var.h) {
                            brbVar.b(R.drawable.msg_help, qf6.M0(2131751740, null), qf6.M0(2131751739, null), false);
                            break;
                        }
                    }
                } else {
                    hj5 hj5Var5 = (hj5) view6;
                    if (i == 0) {
                        hj5Var5.setText(qf6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(pd9Var, i);
                break;
            case 9:
                H(pd9Var, i);
                break;
            case 10:
                ne8 ne8Var = (ne8) pd9Var.a;
                wc8 wc8Var = (wc8) obj2;
                ne8Var.setAlbumsCount(wc8Var.n);
                while (true) {
                    byte b2 = wc8Var.n;
                    if (i34 >= b2) {
                        ne8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < wc8Var.d.size()) {
                            ne8Var.a(i34, (cs6) wc8Var.d.get(i53));
                        } else {
                            ne8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(pd9Var, i);
                break;
            case 12:
                J(pd9Var, i);
                break;
            case 13:
                K(pd9Var, i);
                break;
            case 14:
                L(pd9Var, i);
                break;
            case 15:
                M(pd9Var, i);
                break;
            case 16:
                N(pd9Var, i);
                break;
            case 17:
                O(pd9Var, i);
                break;
            default:
                toc tocVar = (toc) pd9Var.a;
                voc vocVar = (voc) obj2;
                soc socVar = (soc) vocVar.h.get(i);
                tocVar.a = socVar;
                tocVar.setContentDescription(socVar.b);
                tocVar.setAlpha(1.0f);
                tocVar.requestLayout();
                if (vocVar.n0 && (uocVar = vocVar.E) != null && uocVar.B(i)) {
                    z5 = true;
                }
                tocVar.setReordering(z5);
                break;
        }
    }

    @Override // sc9
    public final void w(pd9 pd9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = pd9Var.f;
                View view = pd9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    r29 r29Var = (r29) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != r29Var.h) {
                        r29Var.h = contains;
                        r29Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        r29Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (pd9Var.f != 3 || !list.contains(0)) {
                    t(pd9Var, i);
                    break;
                } else {
                    uqb uqbVar = (uqb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            uqbVar.setChecked(mka.V0);
                            break;
                        }
                    } else {
                        uqbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(pd9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [j82] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        View hj5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        View hj5Var2;
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        stb stbVar4;
        stb stbVar5;
        View uqbVar;
        ld8 ld8Var;
        ViewGroup viewGroup2;
        View fiaVar;
        FrameLayout frameLayout3;
        byte b = this.c;
        byte b2 = 6;
        byte b3 = 4;
        byte b4 = 3;
        Object obj = this.e;
        final byte b5 = 2;
        final byte b6 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    frameLayout = new hj5(context);
                } else if (i == 1) {
                    frameLayout = new uqb(context);
                } else if (i == 2) {
                    osb osbVar = new osb(context);
                    osbVar.setCanDisable(true);
                    frameLayout = osbVar;
                } else {
                    frameLayout = new grb(context);
                }
                frameLayout.setLayoutParams(new bd9(-1, -2));
                return new wb9(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                p82 p82Var = (p82) obj;
                boolean z = p82Var.J;
                stb stbVar6 = p82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        hj5Var = new hj5((Context) obj2, wtb.L6, 21, 15, false, p82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View fiaVar2 = new fia(context2, (ep9) null);
                        new qo2(new ColorDrawable(wtb.v0(wtb.a7, stbVar6)), wtb.W0(context2, R.drawable.greydivider, wtb.b7)).x = true;
                        hj5Var = fiaVar2;
                        break;
                    case 2:
                        i2 = -2;
                        hj5Var = new grb(context2, stbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        hj5Var = new qqb(context2, stbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        k82 k82Var = new k82(this, (Context) obj2, p82Var.U ? 1 : 0, p82Var.c, i);
                        if (i == 11 && !z) {
                            k82Var.setTextRight(98);
                            em8 b7 = k82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b7.setOnClickListener(new View.OnClickListener(this) { // from class: j82
                                public final /* synthetic */ q30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b8 = z2;
                                    q30 q30Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((p82) q30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((p82) q30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((p82) q30Var.e).l0(view4, (fn8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        k82Var.e();
                        k82Var.setIconsColor(wtb.o7);
                        k82Var.c(new l82(this, k82Var, i));
                        hj5Var = k82Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        n82 n82Var = new n82(this, (Context) obj2, p82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: j82
                            public final /* synthetic */ q30 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b8 = b5;
                                q30 q30Var = this.b;
                                switch (b8) {
                                    case 0:
                                        ((p82) q30Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((p82) q30Var.e).s0(-3);
                                        break;
                                    default:
                                        ((p82) q30Var.e).l0(view4, (fn8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, p82Var.c);
                        if (!z) {
                            n82Var.setTextRight(es7.V1);
                            n82Var.b().setOnClickListener(new sc1((Object) this, (Object) n82Var, (byte) 12));
                        }
                        int i4 = wtb.o7;
                        n82Var.setIconsColor(i4);
                        ei2 ei2Var = n82Var.r;
                        if (ei2Var != null) {
                            ei2Var.getCheckBoxBase().i(pl.M(6.0f));
                            CheckBoxBase checkBoxBase = ei2Var.getCheckBoxBase();
                            float f = n82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        n82Var.getCheckBox().b(-1, i4, wtb.k7);
                        n82Var.c(new qz(this, n82Var, b5));
                        n82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = n82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new qf(this, n82Var, b5));
                        textView.setOnKeyListener(new w6(n82Var, b5));
                        view = n82Var;
                        i2 = i3;
                        hj5Var = view;
                        break;
                    case 6:
                        i2 = -2;
                        hj5Var = new uqb(context2, stbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        m82 m82Var = new m82(this, context2, p82Var.U ? 1 : 0);
                        m82Var.e();
                        if (!z) {
                            m82Var.setTextRight(98);
                            m82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: j82
                                public final /* synthetic */ q30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b8 = b6;
                                    q30 q30Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((p82) q30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((p82) q30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((p82) q30Var.e).l0(view4, (fn8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        m82Var.setIconsColor(wtb.o7);
                        m82Var.c(new qz(this, m82Var, b6));
                        hj5Var = m82Var;
                        break;
                    case 8:
                        i3 = -2;
                        View i82Var = new i82(context2, false ? 1 : 0);
                        i82Var.setTag(-33024);
                        view = i82Var;
                        i2 = i3;
                        hj5Var = view;
                        break;
                    case 9:
                        i3 = -2;
                        View tbVar = new tb(b2, context2, this);
                        tbVar.setTag(-33024);
                        view = tbVar;
                        i2 = i3;
                        hj5Var = view;
                        break;
                    case 10:
                        i3 = -2;
                        dn8 dn8Var = new dn8(context2, stbVar6);
                        dn8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = dn8Var;
                        i2 = i3;
                        hj5Var = view;
                        break;
                }
                return x07.h(hj5Var, hj5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    uqb uqbVar2 = new uqb(context3);
                    uqbVar2.d(wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
                    uqbVar2.setTypeface(pl.o());
                    uqbVar2.setHeight(56);
                    view2 = uqbVar2;
                } else if (i == 1) {
                    view2 = new fia(context3, (ep9) null);
                } else if (i == 2) {
                    view2 = new hj5(context3);
                } else if (i != 3) {
                    view2 = i != 4 ? new grb(context3) : new qt7(context3);
                } else {
                    ssa ssaVar = new ssa(context3, null);
                    ssaVar.setCallback(new ev2(this, (byte) 14));
                    view2 = ssaVar;
                }
                return x07.h(view2, view2, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View qqbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new qqb(context4) : new qt7(context4) : new grb(context4) : new uqb(context4) : new hj5(context4, 22) : new osb(context4) : new fia(context4, (ep9) null);
                return x07.h(qqbVar, qqbVar, -1, -2);
            case 4:
                return new wb9(new yi4((aj4) obj, (Context) obj2));
            case 5:
                fy0 fy0Var = new fy0(0, null, (Activity) obj2);
                fy0Var.setBackground(null);
                fy0Var.setLayoutParams(new bd9(-1, -2));
                return new wb9(fy0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = op8.F(op8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new hj5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new jd(launchActivity, null);
                } else {
                    eo4 eo4Var = new eo4(launchActivity);
                    eo4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    eo4Var.h = textPaint;
                    textPaint.setTextSize(pl.M(16.0f));
                    f4a f4aVar = new f4a(launchActivity);
                    eo4Var.a = f4aVar;
                    f4aVar.setReportChanges(true);
                    f4aVar.setDelegate(new do4((Object) eo4Var, (byte) (false ? 1 : 0)));
                    f4aVar.setImportantForAccessibility(2);
                    eo4Var.addView(f4aVar, sye.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = eo4Var;
                }
                frameLayout2.setLayoutParams(new bd9(-1, -2));
                return new wb9(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View hj5Var3 = new hj5(context5);
                    uub.h(wtb.d6, null, hj5Var3);
                    view3 = hj5Var3;
                } else if (i == 1) {
                    brb brbVar = new brb(context5);
                    brbVar.setMultilineDetail(true);
                    uub.h(wtb.d6, null, brbVar);
                    view3 = brbVar;
                } else if (i == 2) {
                    view3 = new fia(context5, (ep9) null);
                } else if (i != 3) {
                    view3 = new grb(context5);
                } else {
                    View osbVar2 = new osb(context5);
                    uub.h(wtb.d6, null, osbVar2);
                    view3 = osbVar2;
                }
                return x07.h(view3, view3, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    stbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    hj5Var2 = new hj5(context6, stbVar);
                } else if (i == 1) {
                    stbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    hj5Var2 = new uqb(context6, stbVar2);
                } else if (i == 2) {
                    hj5Var2 = new brb(context6);
                } else if (i == 3) {
                    stbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    hj5Var2 = new qt7((Context) obj2, 21, 64, true, stbVar3);
                } else if (i == 4) {
                    hj5Var2 = new fia(context6, (ep9) null);
                } else if (i != 5) {
                    stbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    hj5Var2 = new grb(context6, stbVar5);
                } else {
                    stbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    hj5Var2 = new osb(0, stbVar4, context6);
                }
                return new wb9(hj5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    uqbVar = new uqb(context7);
                } else if (i == 1) {
                    uqbVar = new osb(context7);
                } else if (i == 3) {
                    uqbVar = new hj5(context7);
                } else if (i != 4) {
                    uqbVar = new grb(context7);
                } else {
                    uqbVar = new r38(context7);
                    uqbVar.setTag(-33024);
                }
                return new wb9(uqbVar);
            case 10:
                Context context8 = (Context) obj2;
                ne8 ne8Var = new ne8(context8);
                ne8Var.e = new Paint();
                ne8Var.b = new cs6[4];
                ne8Var.a = new le8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    ne8Var.a[i5] = new le8(ne8Var, context8);
                    ne8Var.addView(ne8Var.a[i5]);
                    ne8Var.a[i5].setVisibility(4);
                    ne8Var.a[i5].setTag(Integer.valueOf(i5));
                    ne8Var.a[i5].setOnClickListener(new ov7(ne8Var, (byte) 14));
                }
                ne8Var.setDelegate(new i48(this, b4));
                return new wb9(ne8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    stb stbVar7 = ((ce8) obj).J0;
                    nd8 nd8Var = new nd8(context9);
                    nd8Var.e = new a97(nd8Var, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    nd8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    nd8Var.addView(textView2, sye.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    nd8Var.b = textView3;
                    uub.X(textView3, wtb.qg, stbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    nd8Var.addView(textView3, sye.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    pd8 pd8Var = new pd8(context9);
                    Paint paint = new Paint();
                    pd8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    pd8Var.b = paint2;
                    pd8Var.c = pl.M(16.0f);
                    pd8Var.d = 0;
                    pd8Var.e = 0.0f;
                    pd8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    nd8Var.c = pd8Var;
                    nd8Var.addView(pd8Var, sye.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    nd8Var.setSeekBarDelegate(new i48(this, b3));
                    ld8Var = nd8Var;
                } else {
                    ld8 ld8Var2 = new ld8(context9);
                    ld8Var2.setOnClickListener(new ov7(this, (byte) 12));
                    ld8Var = ld8Var2;
                }
                return new wb9(ld8Var);
            case 12:
                ke8 ke8Var = (ke8) obj;
                boolean z3 = ke8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    dd8 dd8Var = new dd8(context10, null);
                    dd8Var.setDelegate(new he8(this));
                    dd8Var.getCheckFrame().setVisibility(ke8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = dd8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new bd9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, sye.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new oka(1, null, context10);
                } else if (i != 3) {
                    jr3 jr3Var = new jr3(context10, null);
                    jr3Var.setForceDarkTheme(z3);
                    viewGroup2 = jr3Var;
                } else {
                    qqb qqbVar2 = new qqb(23, context10, true);
                    qqbVar2.setLayoutParams(new bd9(-1, -2));
                    viewGroup2 = qqbVar2;
                    if (z3) {
                        uub.W(qqbVar2.a, ke8Var.w0, null);
                        uub.s(qqbVar2.e, wtb.ih, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = qqbVar2;
                    }
                }
                return new wb9(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                pe8 pe8Var = new pe8(context11);
                pe8Var.setWillNotDraw(false);
                bf0 bf0Var = new bf0(context11);
                pe8Var.a = bf0Var;
                bf0Var.setRoundRadius(pl.M(4.0f));
                pe8Var.addView(bf0Var, sye.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                pe8Var.b = frameLayout5;
                pe8Var.addView(frameLayout5, sye.e(42, 42, 53));
                oe8 oe8Var = new oe8(context11);
                pe8Var.e = oe8Var;
                oe8Var.setWillNotDraw(false);
                oe8Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
                pe8Var.addView(oe8Var, sye.e(-1, 16, 83));
                oe8Var.addView(en4.k(context11, R.drawable.ic_video), sye.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                pe8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                oe8Var.addView(textView4, sye.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ei2 ei2Var2 = new ei2(24, null, context11);
                pe8Var.c = ei2Var2;
                ei2Var2.setDrawBackgroundAsArc(11);
                ei2Var2.b(wtb.W9, wtb.X9, wtb.V9);
                pe8Var.addView(ei2Var2, sye.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ei2Var2.setVisibility(0);
                pe8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new ov7(this, (byte) 16));
                return new wb9(pe8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    fiaVar = new fia(context12, (ep9) null);
                } else if (i == 1) {
                    fiaVar = new osb(context12);
                    uub.h(wtb.d6, null, fiaVar);
                } else if (i == 2) {
                    fiaVar = new hj5(context12);
                    uub.h(wtb.d6, null, fiaVar);
                } else if (i == 3) {
                    fiaVar = new uqb(context12);
                    uub.h(wtb.d6, null, fiaVar);
                } else if (i == 4) {
                    fiaVar = new grb(context12);
                } else if (i != 6) {
                    fiaVar = new r29((ProxyListActivity) obj, context12);
                    uub.h(wtb.d6, null, fiaVar);
                } else {
                    fiaVar = new ssa(context12, null);
                    uub.h(wtb.d6, null, fiaVar);
                }
                return x07.h(fiaVar, fiaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                tpa tpaVar = (tpa) obj;
                if (i != 0) {
                    FrameLayout sw8Var = new sw8(context13, r11);
                    sw8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    tpaVar.k1 = textView5;
                    uub.X(textView5, wtb.J5, tpaVar.H0);
                    tpaVar.k1.setTextSize(1, 14.0f);
                    tpaVar.k1.setGravity(17);
                    tpaVar.k1.setPadding(0, 0, 0, pl.M(8.0f));
                    sw8Var.addView(tpaVar.k1, sye.c(40.0f, -1));
                    frameLayout3 = sw8Var;
                } else {
                    frameLayout3 = new qpa(54, tpaVar.H0, context13, false);
                }
                return new wb9(frameLayout3);
            case 16:
                return new wb9(new vkb((wkb) obj, ((wkb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View nh3Var = i == 0 ? new nh3(context14, false) : new ve6(context14);
                nh3Var.setLayoutParams(new bd9(-1, -2));
                return new wb9(nh3Var);
            default:
                return new wb9(new toc((voc) obj, (Context) obj2));
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                p82 p82Var = (p82) obj;
                om8 om8Var = p82Var.z1;
                boolean z = p82Var.J;
                int i2 = pd9Var.f;
                View view = pd9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                fn8 fn8Var = (fn8) view;
                                fn8Var.setTag(1);
                                CharSequence charSequence = p82Var.e0;
                                fn8Var.o(charSequence != null ? charSequence : "", qf6.M0(2131754467, null), false);
                                fn8Var.setTag(null);
                                if (!z) {
                                    fn8Var.e.a(om8Var.b(-3), false);
                                }
                                p82Var.w0(pd9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = pd9Var.b();
                            fn8 fn8Var2 = (fn8) view;
                            fn8Var2.setTag(1);
                            fn8Var2.a.a(p82Var.n0, false);
                            int i3 = b2 - p82Var.F0;
                            fn8Var2.o(p82Var.W[i3], qf6.M0(z ? 2131743691 : 2131747488, null), true);
                            fn8Var2.setTag(null);
                            if (p82Var.w0 == b2) {
                                EditTextBoldCursor textView = fn8Var2.getTextView();
                                textView.requestFocus();
                                p82Var.d.v(textView);
                                p82Var.w0 = -1;
                            }
                            if (!z) {
                                fn8Var2.e.a(om8Var.b(i3), false);
                            }
                            p82Var.w0(b2, view);
                            break;
                        }
                    } else {
                        fn8 fn8Var3 = (fn8) view;
                        fn8Var3.setTag(1);
                        CharSequence charSequence2 = p82Var.d0;
                        fn8Var3.o(charSequence2 != null ? charSequence2 : "", qf6.M0(2131746163, null), false);
                        fn8Var3.setTag(null);
                        fn8Var3.e.a(om8Var.b(-2), false);
                        p82Var.w0(pd9Var.b(), view);
                        break;
                    }
                } else {
                    fn8 fn8Var4 = (fn8) view;
                    fn8Var4.setTag(1);
                    CharSequence charSequence3 = p82Var.c0;
                    fn8Var4.o(charSequence3 != null ? charSequence3 : "", qf6.M0(z ? 2131743689 : 2131746162, null), true);
                    fn8Var4.setTag(null);
                    p82Var.w0(pd9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (pd9Var.f == 3) {
                    uqb uqbVar = (uqb) pd9Var.a;
                    int b3 = pd9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = mka.a;
                                            uqbVar.setChecked(hc6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = mka.a;
                                        uqbVar.setChecked(hc6.e(2048));
                                        break;
                                    }
                                } else {
                                    uqbVar.setChecked(mka.y0);
                                    break;
                                }
                            } else {
                                uqbVar.setChecked(mka.x0);
                                break;
                            }
                        } else {
                            uqbVar.setChecked(mka.w0);
                            break;
                        }
                    } else {
                        uqbVar.setChecked(mka.z0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (pd9Var.f == 3) {
                    uqb uqbVar2 = (uqb) pd9Var.a;
                    int b4 = pd9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            uqbVar2.setChecked(mka.V0);
                            break;
                        }
                    } else {
                        uqbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // sc9
    public final void z(pd9 pd9Var) {
        switch (this.c) {
            case 1:
                p82 p82Var = (p82) this.e;
                int i = pd9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((fn8) pd9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (p82Var.U) {
                            h82 h82Var = p82Var.O;
                            if (h82Var != null) {
                                h82Var.f();
                            }
                            p82Var.n0(true);
                        }
                        p82Var.s1 = null;
                        textView.clearFocus();
                        p82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public q30(fo4 fo4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = fo4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ q30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public q30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
