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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a40 extends gf9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public a40(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        th3 th3Var = new th3();
        th3Var.a = kh6.M0(2131743757, null);
        th3Var.b = kh6.M0(2131743749, null);
        th3Var.c = (byte) 0;
        th3Var.d = (byte) 0;
        th3Var.e = true;
        th3Var.f = false;
        th3Var.g = (byte) 0;
        th3Var.h = currentTimeMillis;
        th3Var.i = false;
        th3Var.j = false;
        th3Var.k = 2;
        arrayList.add(th3Var);
        th3 th3Var2 = new th3();
        th3Var2.a = kh6.M0(2131743756, null);
        th3Var2.b = kh6.M0(2131743748, null);
        th3Var2.c = (byte) 1;
        th3Var2.d = (byte) 2;
        th3Var2.e = false;
        th3Var2.f = false;
        th3Var2.g = (byte) 0;
        th3Var2.h = currentTimeMillis - 3600;
        th3Var2.i = false;
        th3Var2.j = false;
        th3Var2.k = -1;
        arrayList.add(th3Var2);
        th3 th3Var3 = new th3();
        th3Var3.a = kh6.M0(2131743755, null);
        th3Var3.b = kh6.M0(2131743747, null);
        th3Var3.c = (byte) 2;
        th3Var3.d = (byte) 3;
        th3Var3.e = false;
        th3Var3.f = true;
        th3Var3.g = (byte) 0;
        th3Var3.h = currentTimeMillis - 7200;
        th3Var3.i = false;
        th3Var3.j = true;
        th3Var3.k = -1;
        arrayList.add(th3Var3);
        th3 th3Var4 = new th3();
        th3Var4.a = kh6.M0(2131743754, null);
        th3Var4.b = kh6.M0(2131743746, null);
        th3Var4.c = (byte) 3;
        th3Var4.d = (byte) 0;
        th3Var4.e = false;
        th3Var4.f = false;
        th3Var4.g = (byte) 2;
        th3Var4.h = currentTimeMillis - 10800;
        th3Var4.i = false;
        th3Var4.j = false;
        th3Var4.k = -1;
        arrayList.add(th3Var4);
        th3 th3Var5 = new th3();
        th3Var5.a = kh6.M0(2131743753, null);
        th3Var5.b = kh6.M0(2131743745, null);
        th3Var5.c = (byte) 4;
        th3Var5.d = (byte) 0;
        th3Var5.e = false;
        th3Var5.f = false;
        th3Var5.g = (byte) 1;
        th3Var5.h = currentTimeMillis - 14400;
        th3Var5.i = false;
        th3Var5.j = false;
        th3Var5.k = 2;
        arrayList.add(th3Var5);
        th3 th3Var6 = new th3();
        th3Var6.a = kh6.M0(2131743752, null);
        th3Var6.b = kh6.M0(2131743744, null);
        th3Var6.c = (byte) 5;
        th3Var6.d = (byte) 0;
        th3Var6.e = false;
        th3Var6.f = false;
        th3Var6.g = (byte) 0;
        th3Var6.h = currentTimeMillis - 18000;
        th3Var6.i = false;
        th3Var6.j = false;
        th3Var6.k = -1;
        arrayList.add(th3Var6);
        th3 th3Var7 = new th3();
        th3Var7.a = kh6.M0(2131743751, null);
        th3Var7.b = kh6.M0(2131743743, null);
        th3Var7.c = (byte) 6;
        th3Var7.d = (byte) 0;
        th3Var7.e = false;
        th3Var7.f = false;
        th3Var7.g = (byte) 0;
        th3Var7.h = currentTimeMillis - 21600;
        th3Var7.i = true;
        th3Var7.j = false;
        th3Var7.k = -1;
        arrayList.add(th3Var7);
        th3 th3Var8 = new th3();
        th3Var8.a = kh6.M0(2131743750, null);
        th3Var8.b = kh6.M0(2131743742, null);
        th3Var8.c = (byte) 0;
        th3Var8.d = (byte) 0;
        th3Var8.e = false;
        th3Var8.f = false;
        th3Var8.g = (byte) 0;
        th3Var8.h = currentTimeMillis - 25200;
        th3Var8.i = true;
        th3Var8.j = false;
        th3Var8.k = -1;
        arrayList.add(th3Var8);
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
    private final void G(ig9 ig9Var, int i) {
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
        int i31 = ig9Var.f;
        if (i31 == 0) {
            zk5 zk5Var = (zk5) ig9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                zk5Var.setText(kh6.M0(2131747575, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                zk5Var.setText(kh6.M0(2131748957, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                zk5Var.setText(kh6.M0(2131750843, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                zk5Var.setText(kh6.M0(2131747557, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                zk5Var.setText(kh6.M0(2131745781, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                zk5Var.setText(kh6.M0(2131742864, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                zk5Var.setText(kh6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    zk5Var.setText(kh6.M0(2131745000, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            ktb ktbVar = (ktb) ig9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = xi7.s1(i2).Z3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                ktbVar.f(kh6.M0(2131748953, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                ktbVar.f(kh6.M0(2131748952, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                ktbVar.f(kh6.M0(2131748954, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                ktbVar.g(kh6.M0(2131748956, null), kh6.M0(2131748955, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                ktbVar.f(kh6.M0(2131751748, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                ktbVar.f(kh6.M0(2131746894, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                ktbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                ktbVar.g(kh6.M0(2131747542, "NotificationsService"), kh6.M0(2131747539, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.J3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                ktbVar.g(kh6.M0(2131747541, "NotificationsServiceConnection"), kh6.M0(2131747540, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.K3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                ktbVar.f(kh6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                ktbVar.f(kh6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                ktbVar.f(kh6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                ktbVar.f(kh6.M0(2131748951, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                ktbVar.f(kh6.M0(2131743202, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                ktbVar.f(kh6.M0(2131754287, "AllAccounts"), xi7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            rtb rtbVar = (rtb) ig9Var.a;
            rtbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                rtbVar.a(kh6.M0(2131745775, "ResetAllNotifications"), kh6.M0(2131743474, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    wtb wtbVar = (wtb) ig9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        wtbVar.setText(kh6.M0(2131744999, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            evb evbVar = (evb) ig9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = xi7.s1(i30).Z3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", kh6.M0(2131751557, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = kh6.M0(2131747821, "NoSound");
                }
                evbVar.c(kh6.M0(2131742826, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    evbVar.c(kh6.M0(2131745939, "RepeatNotifications"), i32 == 0 ? kh6.M0(2131745938, "RepeatNotificationsNever") : i32 < 60 ? kh6.G(i32, "Minutes", new Object[0]) : kh6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                evbVar.c(kh6.M0(2131743202, "Vibrate"), kh6.M0(2131743201, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                evbVar.c(kh6.M0(2131743202, "Vibrate"), kh6.M0(2131745030, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                evbVar.c(kh6.M0(2131743202, "Vibrate"), kh6.M0(2131743200, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                evbVar.c(kh6.M0(2131743202, "Vibrate"), kh6.M0(2131748458, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                evbVar.c(kh6.M0(2131743202, "Vibrate"), kh6.M0(2131747487, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        ow7 ow7Var = (ow7) ig9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = xi7.s1(i15).Z3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = kh6.M0(2131747544, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = kh6.M0(2131747598, null);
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
                        M0 = kh6.M0(2131747602, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = kh6.M0(2131747587, null);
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
                            sb.append(kh6.M0(2131747558, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(kh6.M0(2131747560, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = kh6.e1(i21);
                            sb.append(kh6.a0("NotificationsOffUntil", null, 2131747559, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(kh6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(kh6.M0(2131743847, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(kh6.M0(2131747560, "NotificationsOff"));
                        } else {
                            sb.append(kh6.M0(2131747558, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(kh6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(kh6.M0(2131747560, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(kh6.M0(2131747601, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(kh6.M0(2131747600, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                ow7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = kh6.M0(2131747573, null);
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
        ow7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(ig9 ig9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = ig9Var.f;
        View view = ig9Var.a;
        boolean z = true;
        if (i9 == 0) {
            ktb ktbVar = (ktb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                ktbVar.f(kh6.M0(2131743461, null), bna.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                ktbVar.f(kh6.M0(2131745505, null), bna.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = kh6.M0(2131742749, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    ktbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = kh6.M0(2131742750, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            ktbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            evb evbVar = (evb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                evbVar.b(kh6.M0(2131752518, null), true);
                if (bna.r.isEmpty()) {
                    int i10 = nwb.E6;
                    evbVar.setTag(Integer.valueOf(i10));
                    lxb.X(evbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = nwb.G6;
                    evbVar.setTag(Integer.valueOf(i11));
                    lxb.X(evbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = bna.x;
                evbVar.c(kh6.M0(2131753785, null), i12 == 0 ? kh6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? kh6.a0("AutoLockInTime", null, 2131753783, kh6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : kh6.a0("AutoLockInTime", null, 2131753783, kh6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = nwb.G6;
                evbVar.setTag(Integer.valueOf(i13));
                lxb.X(evbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                evbVar.b(kh6.M0(2131751391, null), false);
                int i14 = nwb.q7;
                evbVar.setTag(Integer.valueOf(i14));
                lxb.X(evbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    n68 n68Var = (n68) view;
                    n68Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    n68Var.a.d();
                    return;
                }
                return;
            }
            zk5 zk5Var = (zk5) view;
            zk5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                zk5Var.setText(kh6.M0(2131745507, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    zk5Var.setText(kh6.M0(2131742662, null));
                    return;
                }
                return;
            }
        }
        wtb wtbVar = (wtb) view;
        if (i == passcodeActivity.H) {
            wtbVar.setText(kh6.M0(2131747321, null));
            wtbVar.setBackground(null);
            wtbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            wtbVar.setText(kh6.M0(2131753782, null));
            wtbVar.getTextView().setGravity(kh6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            wtbVar.setText(kh6.M0(2131742661, null));
            wtbVar.getTextView().setGravity(kh6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            wtbVar.setText(kh6.M0(2131745506, null));
            wtbVar.getTextView().setGravity(kh6.a0 ? 5 : 3);
        }
    }

    private final void I(ig9 ig9Var, int i) {
        wg8 wg8Var = (wg8) this.e;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                fg8 fg8Var = (fg8) view;
                fg8Var.setTag(Integer.valueOf(i));
                if (i == wg8Var.E) {
                    fg8Var.a(wg8Var.O, kh6.M0(2131743700, null));
                    return;
                } else {
                    if (i == wg8Var.F) {
                        fg8Var.a(wg8Var.P, kh6.M0(2131743701, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        hg8 hg8Var = (hg8) view;
        hg8Var.setTag(Integer.valueOf(i));
        if (i == wg8Var.b) {
            hg8Var.a(kh6.M0(2131751084, null), 0, wg8Var.H);
            return;
        }
        if (i == wg8Var.r) {
            hg8Var.a(kh6.M0(2131749040, null), -100, wg8Var.Q);
            return;
        }
        if (i == wg8Var.d) {
            hg8Var.a(kh6.M0(2131751727, null), -100, wg8Var.J);
            return;
        }
        if (i == wg8Var.c) {
            hg8Var.a(kh6.M0(2131750815, null), -100, wg8Var.I);
            return;
        }
        if (i == wg8Var.f) {
            hg8Var.a(kh6.M0(2131742440, null), -100, wg8Var.K);
            return;
        }
        if (i == wg8Var.e) {
            hg8Var.a(kh6.M0(2131745611, null), -100, wg8Var.L);
            return;
        }
        if (i == wg8Var.w) {
            hg8Var.a(kh6.M0(2131743109, null), 0, wg8Var.S);
            return;
        }
        if (i == wg8Var.s) {
            hg8Var.a(kh6.M0(2131745129, null), -100, wg8Var.R);
            return;
        }
        if (i == wg8Var.x) {
            hg8Var.a(kh6.M0(2131749279, null), 0, wg8Var.T);
            return;
        }
        if (i == wg8Var.y) {
            hg8Var.a(kh6.M0(2131745031, null), 0, wg8Var.V);
        } else if (i == wg8Var.h) {
            hg8Var.a(kh6.M0(2131750804, null), 0, wg8Var.M);
        } else if (i == wg8Var.n) {
            hg8Var.a(kh6.M0(2131744957, null), 0, wg8Var.N);
        }
    }

    private final void J(ig9 ig9Var, int i) {
        boolean Q0;
        eh8 eh8Var = (eh8) this.e;
        xt6 xt6Var = eh8Var.K;
        ArrayList arrayList = eh8Var.n;
        ArrayList arrayList2 = eh8Var.c;
        HashMap hashMap = eh8Var.b;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            xf8 xf8Var = (xf8) view;
            xf8Var.setItemSize(eh8Var.S);
            lf0 imageView = xf8Var.getImageView();
            xf8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (xt6Var != null) {
                hu6 hu6Var = (hu6) xt6Var.e.get(i);
                xf8Var.e(hu6Var, arrayList2.size() > 1, true, false, false);
                int i3 = hu6Var.C;
                xf8Var.c(eh8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(hu6Var.I);
            } else {
                lu6 lu6Var = (lu6) eh8Var.f.get(i);
                xf8Var.f(lu6Var);
                xf8Var.getVideoInfoContainer().setVisibility(4);
                xf8Var.c(eh8Var.e ? arrayList2.indexOf(lu6Var.B) : -1, hashMap.containsKey(lu6Var.B), false);
                Q0 = PhotoViewer.Q0(lu6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            xf8Var.getCheckBox().setVisibility((eh8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = eh8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            hu6 hu6Var2 = (hu6) xt6Var.e.get(i);
            dna dnaVar = (dna) view;
            dnaVar.setPhotoEntry(hu6Var2);
            dnaVar.b(hashMap.containsKey(Integer.valueOf(hu6Var2.C)), false);
            dnaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            gtb gtbVar = (gtb) view;
            if (i < arrayList.size()) {
                gtbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                gtbVar.o(R.drawable.msg_clear_recent, kh6.M0(2131752025, null), false);
            }
        }
    }

    private final void K(ig9 ig9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        jh8 jh8Var = (jh8) ig9Var.a;
        int M = bm.M(85.0f);
        int M2 = i != 0 ? bm.M(6.0f) : 0;
        jh8Var.f = M;
        mi2 mi2Var = jh8Var.c;
        lf0 lf0Var = jh8Var.a;
        ih8 ih8Var = jh8Var.e;
        jh8Var.h = M2;
        ((FrameLayout.LayoutParams) jh8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) lf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) ih8Var.getLayoutParams()).rightMargin = M2;
        lf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof hu6)) {
            if (obj instanceof lu6) {
                lu6 lu6Var = (lu6) obj;
                jh8Var.setTag(lu6Var);
                jh8Var.setImage(lu6Var);
                ih8Var.setVisibility(4);
                mi2Var.a.f(-1, true, false);
                mi2Var.setVisibility(0);
                return;
            }
            return;
        }
        hu6 hu6Var = (hu6) obj;
        int i2 = hu6Var.C;
        jh8Var.setTag(hu6Var);
        ih8Var.setVisibility(4);
        String str = hu6Var.c;
        if (str != null) {
            lf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (hu6Var.I != null) {
            lf0Var.s(hu6Var.J, hu6Var.K, true);
            if (!hu6Var.b || hu6Var.d()) {
                StringBuilder m = op9.m(i2, "thumb://", ":");
                m.append(hu6Var.I);
                lf0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                ih8Var.setVisibility(0);
                jh8Var.d.setText(bm.h0(hu6Var.E, false, false));
                lf0Var.p("vthumb://" + i2 + ":" + hu6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            lf0Var.setImageResource(R.drawable.nophotos);
        }
        mi2Var.a.f(-1, true, false);
        mi2Var.setVisibility(0);
    }

    private final void L(ig9 ig9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        switch (i4) {
            case 1:
                evb evbVar = (evb) view;
                lxb.X(evbVar.getTextView(), nwb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    evbVar.b(kh6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    lxb.X(evbVar.getTextView(), nwb.p7, null);
                    evbVar.b(kh6.M0(2131751538, null), false);
                    break;
                }
                break;
            case 2:
                zk5 zk5Var = (zk5) view;
                if (i == proxyListActivity.h) {
                    zk5Var.setText(kh6.M0(2131746271, null));
                    break;
                }
                break;
            case 3:
                ktb ktbVar = (ktb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    ktbVar.f(kh6.M0(2131743371, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    ktbVar.f(kh6.M0(2131743373, null), bna.V0, true);
                    break;
                }
                break;
            case 4:
                wtb wtbVar = (wtb) view;
                if (i == proxyListActivity.y) {
                    wtbVar.setText(kh6.M0(2131746269, null));
                    break;
                }
                break;
            case 5:
                s59 s59Var = (s59) view;
                ana anaVar = (ana) arrayList2.get(i - proxyListActivity.n);
                s59Var.setProxy(anaVar);
                s59Var.setChecked(bna.w1 == anaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                s59Var.h = contains;
                s59Var.f.a(contains, false);
                s59Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    kva kvaVar = (kva) view;
                    ArrayList arrayList3 = new ArrayList(t59.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = kh6.a0(null, null, 2131746268, arrayList3.get(i5));
                    }
                    kvaVar.setCallback(new mc8((byte) 13));
                    kvaVar.b(bna.W0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(ig9 ig9Var, int i) {
        TextView textView;
        jsa jsaVar = (jsa) this.e;
        int i2 = ig9Var.f;
        if (i2 == 0) {
            ((gsa) ig9Var.a).setDialog(jsa.y0(i - 1));
        } else {
            if (i2 != 1 || (textView = jsaVar.k1) == null) {
                return;
            }
            textView.setText(kh6.a0("SharingLiveLocationTitle", null, 2131745056, kh6.G(ej6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(ig9 ig9Var, int i) {
        mnb mnbVar = (mnb) ig9Var.a;
        nnb nnbVar = (nnb) this.d;
        ArrayList arrayList = nnbVar.x;
        String str = arrayList == null ? null : ((zx6) arrayList.get(i)).a;
        int direction = nnbVar.getDirection();
        int i2 = mnb.h;
        mnbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            mnbVar.setImageDrawable(dy3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = mnbVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    mnbVar.setImageDrawable(qm.m(njc.t0, parseLong, null, mnbVar.f.d()));
                }
            } catch (Exception unused) {
                mnbVar.setImageDrawable(null);
            }
        }
        if (mnbVar.d != direction) {
            mnbVar.d = direction;
            mnbVar.requestLayout();
        }
    }

    private final void O(ig9 ig9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ig9Var.f == 0) {
            yh3 yh3Var = (yh3) ig9Var.a;
            yh3Var.s2 = i != arrayList.size() - 1;
            yh3Var.setDialog((th3) arrayList.get(i));
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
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
                int b2 = ig9Var.b();
                if (b2 != 1) {
                    i = ((e) ((ix9) obj)).currentAccount;
                    if (!MediaController.v0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = ig9Var.b();
                x82 x82Var = (x82) obj;
                if (b3 == x82Var.G0 || b3 == x82Var.S0 || b3 == x82Var.N0 || b3 == x82Var.R0 || b3 == x82Var.O0 || b3 == x82Var.T0 || b3 == x82Var.P0 || b3 == x82Var.Q0 || b3 == x82Var.U0 || b3 == x82Var.V0 || b3 == x82Var.Z0.b || b3 == x82Var.Y0.b || b3 == x82Var.X0) {
                    break;
                }
                break;
            case 2:
                int b4 = ig9Var.b();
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
                int b5 = ig9Var.b();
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
                if (js8.G(3)[ig9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = ig9Var.b();
                rn6 rn6Var = (rn6) obj;
                if (b6 == rn6Var.c || b6 == rn6Var.d || b6 == rn6Var.e || b6 == rn6Var.f || b6 == rn6Var.h || b6 == rn6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = ig9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = ig9Var.b();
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
                eh8 eh8Var = (eh8) obj;
                if (eh8Var.K == null) {
                    if (TextUtils.isEmpty(eh8Var.w)) {
                        if (ig9Var.f != 3) {
                        }
                    } else if (ig9Var.b() >= eh8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = ig9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (ig9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (ig9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        xta xtaVar;
        xta xtaVar2;
        xta xtaVar3;
        xta xtaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        xtaVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = xtaVar.M();
        if (size <= 0) {
            if (M) {
                xtaVar2 = ((e) proxyListActivity).simpleActionBar;
                xtaVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        xtaVar3 = ((e) proxyListActivity).simpleActionBar;
        xtaVar3.Z(size, M);
        if (M) {
            return;
        }
        xtaVar4 = ((e) proxyListActivity).simpleActionBar;
        xtaVar4.g0();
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
        ana anaVar = (ana) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(anaVar)) {
            arrayList.remove(anaVar);
        } else {
            arrayList.add(anaVar);
        }
        h(i, 1);
        E();
    }

    @Override // mf9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((x82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((rj4) obj).h.size();
            case 5:
                int size = ((mk4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((uo4) obj).F.size();
            case 7:
                return ((rn6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((qf8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((wg8) obj).G;
            case 12:
                eh8 eh8Var = (eh8) obj;
                ArrayList arrayList = eh8Var.n;
                ArrayList arrayList2 = eh8Var.f;
                xt6 xt6Var = eh8Var.K;
                if (xt6Var != null) {
                    return xt6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!eh8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(eh8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                dl8 dl8Var = photoViewer.d;
                if (dl8Var == null || dl8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return ej6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((nnb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((lrc) obj).h.size();
        }
    }

    @Override // mf9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((rj4) obj).m0.get(i);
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
                return ((ana) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((nnb) this.d).x == null) {
                    return 0L;
                }
                return ((zx6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((irc) ((lrc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // mf9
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
                x82 x82Var = (x82) obj;
                if (i == x82Var.N0 || i == x82Var.R0 || i == x82Var.S0 || i == x82Var.O0 || i == x82Var.P0 || i == x82Var.Q0 || i == x82Var.T0 || i == x82Var.Y0.b || i == x82Var.Z0.b) {
                    return 10;
                }
                if (i == x82Var.x0 || i == x82Var.E0 || i == x82Var.I0 || i == x82Var.A0) {
                    return 0;
                }
                if (i == x82Var.D0) {
                    return 1;
                }
                if (i == x82Var.H0 || i == x82Var.J0 || i == x82Var.C0 || i == x82Var.W0) {
                    return 2;
                }
                if (i == x82Var.G0 || i == x82Var.U0 || i == x82Var.X0) {
                    return 3;
                }
                if (i == x82Var.y0) {
                    return 4;
                }
                if (i == x82Var.z0) {
                    return 11;
                }
                if (i == x82Var.B0) {
                    return 7;
                }
                if (i == x82Var.K0 || i == x82Var.L0 || i == x82Var.V0) {
                    return 6;
                }
                if (i == x82Var.M0) {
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
                return js8.F(((lo4) ((uo4) obj).F.get(i)).b);
            case 7:
                rn6 rn6Var = (rn6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == rn6Var.c || i == rn6Var.d || i == rn6Var.e || i == rn6Var.f || i == rn6Var.h) {
                    return 1;
                }
                if (i == rn6Var.n) {
                    return 2;
                }
                return i == rn6Var.r ? 3 : 4;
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
                wg8 wg8Var = (wg8) obj;
                return (i == wg8Var.E || i == wg8Var.F) ? 1 : 0;
            case 12:
                eh8 eh8Var = (eh8) obj;
                ArrayList arrayList = eh8Var.f;
                if (eh8Var.Z) {
                    return 2;
                }
                if (eh8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != eh8Var.n.size() ? 3 : 4;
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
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
        vs3 o;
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
        vs3 o2;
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
        gtb gtbVar;
        int i33;
        krc krcVar;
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
                i2 = ((e) ((ix9) obj2)).currentAccount;
                boolean v0 = MediaController.v0(i2);
                int i36 = ig9Var.f;
                View view = ig9Var.a;
                if (i36 == 0) {
                    ((zk5) view).setText(kh6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((ktb) view).f(kh6.M0(2131753903, null), v0, false);
                    break;
                } else if (i36 == 2) {
                    evb evbVar = (evb) view;
                    evbVar.setEnabled(v0);
                    evbVar.c(kh6.M0(2131753907, null), kh6.M0(((m40) xqd.b.a()) == m40.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((wtb) view).setText(kh6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                x82 x82Var = (x82) obj2;
                boolean z8 = x82Var.q0;
                tlc tlcVar = x82Var.Y0;
                tlc tlcVar2 = x82Var.Z0;
                iwb iwbVar = x82Var.c;
                boolean z9 = x82Var.J;
                int i37 = ig9Var.f;
                View view2 = ig9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        yp8 yp8Var = (yp8) view2;
                                        yp8Var.setDivider(false);
                                        if (i == x82Var.N0) {
                                            yp8Var.a(kh6.M0(2131746790, null), kh6.M0(2131746789, null), cr5.c, R.drawable.filled_poll_view_24, !x82Var.m0);
                                        } else {
                                            if (i == x82Var.R0) {
                                                yp8Var.a(kh6.M0(2131746815, null), kh6.M0(2131746814, null), cr5.f, R.drawable.filled_poll_multiple_24, x82Var.n0);
                                            } else if (i == x82Var.P0) {
                                                yp8Var.a(kh6.M0(2131746813, null), kh6.M0(2131746812, null), cr5.w, R.drawable.filled_poll_revote_24, x82Var.g0);
                                            } else if (i == x82Var.O0) {
                                                yp8Var.a(kh6.M0(2131746817, null), kh6.M0(2131746816, null), cr5.s, R.drawable.filled_poll_add_24, x82Var.i0);
                                            } else if (i == x82Var.Q0) {
                                                yp8Var.a(kh6.M0(2131746788, null), kh6.M0(2131746787, null), cr5.h, R.drawable.filled_poll_shuffle_24, x82Var.h0);
                                            } else if (i == x82Var.S0) {
                                                yp8Var.a(kh6.M0(2131746792, null), kh6.M0(2131746791, null), cr5.n, R.drawable.filled_poll_correct_24, x82Var.o0);
                                            } else if (i == tlcVar2.b) {
                                                yp8Var.a(kh6.M0(2131746803, null), kh6.M0(2131746802, null), cr5.e, R.drawable.filled_location, tlcVar2.a);
                                            } else if (i == tlcVar.b) {
                                                yp8Var.a(kh6.M0(2131746795, null), kh6.M0(2131746794, null), cr5.d, R.drawable.msg_folders_groups, tlcVar.a);
                                            } else if (i == x82Var.T0) {
                                                yp8Var.a(kh6.M0(2131746801, null), kh6.M0(2131746800, null), cr5.r, R.drawable.filled_poll_deadline_24, (x82Var.j0 == 0 && x82Var.k0 == 0) ? false : true);
                                                yp8Var = yp8Var;
                                                yp8Var.setDivider((x82Var.j0 == 0 && x82Var.k0 == 0) ? false : true);
                                            }
                                            yp8Var = yp8Var;
                                        }
                                        if (i == x82Var.S0) {
                                            yp8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == x82Var.O0) {
                                            Switch checkBox = yp8Var.getCheckBox();
                                            if (!x82Var.o0 && !x82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            yp8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                gtb gtbVar2 = (gtb) view2;
                                if (i == x82Var.X0) {
                                    String M04 = kh6.M0(2131746811, null);
                                    ArrayList arrayList = x82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        G = kh6.M0(2131745475, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = kh6.i0(2131750474, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = kh6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    gtbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == x82Var.U0) {
                                    x82Var.i0(gtbVar2, false);
                                    break;
                                } else {
                                    gtbVar2.g(-1, nwb.Xl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int w0 = nwb.w0(nwb.N6, iwbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.k7, iwbVar), mode));
                                    x82Var.A1 = drawable;
                                    x82Var.B1 = drawable2;
                                    gtbVar2.p(kh6.M0(z9 ? 2131743654 : 2131754464, null), new zo2(drawable, drawable2), false);
                                    gtbVar2.x = 20;
                                    gtbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            wtb wtbVar = (wtb) view2;
                            wtbVar.setFixedSize(0);
                            new zo2(new ColorDrawable(nwb.w0(nwb.a7, iwbVar)), nwb.X0(context, R.drawable.greydivider_bottom, nwb.b7)).x = true;
                            if (i == x82Var.C0) {
                                wtbVar.setText(kh6.M0(2131754465, null));
                                break;
                            } else if (i == x82Var.J0) {
                                wtbVar.setFixedSize(12);
                                wtbVar.setText(null);
                                break;
                            } else {
                                int i38 = x82Var.V - x82Var.b0;
                                if (i38 <= 0) {
                                    wtbVar.setText(kh6.M0(z9 ? 2131743694 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    wtbVar.setText(kh6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == x82Var.W0) {
                                    wtbVar.setText(kh6.M0(2131746804, null));
                                    break;
                                } else {
                                    wtbVar.setText(kh6.a0(null, null, 2131754463, kh6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        ktb ktbVar = (ktb) view2;
                        if (i == x82Var.K0) {
                            ktbVar.f(kh6.M0(2131743679, null), x82Var.r0, x82Var.L0 != -1);
                            ktbVar.e(null, true);
                            break;
                        } else if (i == x82Var.L0) {
                            ktbVar.f(kh6.M0(2131743678, null), x82Var.s0, false);
                            ktbVar.e(null, true);
                            break;
                        } else if (i == x82Var.V0) {
                            ktbVar.f(kh6.M0(2131746805, null), x82Var.l0, false);
                            ktbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    zk5 zk5Var = (zk5) view2;
                    if (i == x82Var.x0) {
                        zk5Var.getTextView().setGravity(19);
                        zk5Var.setText(kh6.M0(z9 ? 2131743640 : 2131746831, null));
                        break;
                    } else if (i == x82Var.A0) {
                        zk5Var.getTextView().setGravity(19);
                        zk5Var.setText(kh6.M0(2131754466, null));
                        break;
                    } else {
                        zk5Var.getTextView().setGravity((kh6.a0 ? 5 : 3) | 16);
                        if (i == x82Var.E0) {
                            if (z8) {
                                zk5Var.setText(kh6.M0(2131746113, null));
                                break;
                            } else {
                                zk5Var.setText(kh6.M0(z9 ? 2131743658 : 2131754231, null));
                                break;
                            }
                        } else if (i == x82Var.I0) {
                            zk5Var.setText(kh6.M0(2131745159, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                vs3 vs3Var = dataAutoDownloadActivity.H;
                int i40 = ig9Var.f;
                View view3 = ig9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    wtb wtbVar2 = (wtb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        wtbVar2.setText(kh6.M0(2131753828, null));
                                        wtbVar2.setFixedSize(0);
                                        wtbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                wtbVar2.setText(kh6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                wtbVar2.setText(kh6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                wtbVar2.setText(kh6.M0(2131753806, null));
                                            }
                                            wtbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            wtbVar2.setText(null);
                                            wtbVar2.setFixedSize(12);
                                            wtbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                ow7 ow7Var = (ow7) view3;
                                ow7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = kh6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = kh6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = kh6.M0(2131753794, null);
                                            ow7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = kh6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ws3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ws3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ws3.q(i8).o();
                                }
                                long j = o.b[ws3.x(i7)];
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
                                                    sb.append(kh6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(kh6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(kh6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(kh6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(kh6.M0(2131753811, null));
                                            } else {
                                                sb.append(kh6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, bm.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(kh6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(kh6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(kh6.a0("AutoDownloadOnUpToFor", null, 2131753805, bm.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(kh6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(kh6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    ow7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                ow7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.r0((kva) view3);
                            break;
                        }
                    } else {
                        zk5 zk5Var2 = (zk5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            zk5Var2.setText(kh6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            zk5Var2.setText(kh6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    ktb ktbVar2 = (ktb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        ktbVar2.setDrawCheckRipple(true);
                        ktbVar2.f(kh6.M0(2131753815, null), vs3Var.g, false);
                        ktbVar2.setTag(Integer.valueOf(vs3Var.g ? nwb.f6 : nwb.e6));
                        lxb.h(vs3Var.g ? nwb.f6 : nwb.e6, null, ktbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = ig9Var.f;
                View view4 = ig9Var.a;
                switch (i42) {
                    case 1:
                        evb evbVar2 = (evb) view4;
                        evbVar2.setCanDisable(false);
                        lxb.X(evbVar2.getTextView(), nwb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            evbVar2.setIcon(0);
                            int i43 = xi7.e1().getInt("VoipDataSaving", ptc.c());
                            evbVar2.c(kh6.M0(2131742814, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : kh6.M0(2131743381, null) : kh6.M0(2131743384, null) : kh6.M0(2131743382, null) : kh6.M0(2131743383, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                evbVar2.setIcon(0);
                                evbVar2.b(kh6.M0(2131746267, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    evbVar2.setIcon(0);
                                    evbVar2.setCanDisable(true);
                                    lxb.X(evbVar2.getTextView(), nwb.p7, null);
                                    evbVar2.b(kh6.M0(2131745774, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        evbVar2.setIcon(0);
                                        evbVar2.b(kh6.M0(2131746509, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        zk5 zk5Var3 = (zk5) view4;
                        if (i == dataSettingsActivity.d) {
                            zk5Var3.setText(kh6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            zk5Var3.setText(kh6.M0(2131751634, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            zk5Var3.setText(kh6.M0(2131752570, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            zk5Var3.setText(kh6.M0(2131746277, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            zk5Var3.setText(kh6.M0(2131744024, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            zk5Var3.setText(kh6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            zk5Var3.setText(kh6.M0(2131745582, null));
                            break;
                        }
                        break;
                    case 3:
                        ktb ktbVar3 = (ktb) view4;
                        if (i == dataSettingsActivity.E) {
                            ktbVar3.f(kh6.M0(2131751102, null), bna.w0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                ktbVar3.f("(beta only) Show MKV as Video", bna.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                ktbVar3.f("(beta only) Stream All Videos", bna.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = kh6.M0(2131753750, null);
                                boolean z11 = bna.a;
                                ktbVar3.f(M05, be6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = kh6.M0(2131753748, null);
                                boolean z12 = bna.a;
                                ktbVar3.f(M06, be6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        wtb wtbVar3 = (wtb) view4;
                        if (i == dataSettingsActivity.I) {
                            wtbVar3.setText(kh6.M0(2131751116, null));
                            break;
                        }
                        break;
                    case 5:
                        ow7 ow7Var2 = (ow7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = kh6.M0(2131745583, null);
                            h1a h1aVar = t7f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = h1aVar.c(i32);
                            a = t7f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = kh6.M0(2131745590, null);
                                h1a h1aVar2 = t7f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = h1aVar2.c(i31);
                                a = t7f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = kh6.M0(2131745592, null);
                                    h1a h1aVar3 = t7f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = h1aVar3.c(i30);
                                    z3 = t7f.c.a();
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
                                                    sb2.append(kh6.M0(2131747867, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(kh6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(kh6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", bm.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(kh6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", bm.j0(jArr[ws3.x(8)], true, false)));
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
                                    ow7Var2.setAnimationsEnabled(true);
                                    ow7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = kh6.M0(2131742375, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ws3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ws3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = kh6.M0(2131742377, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ws3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ws3.q(i27).p();
                                    } else {
                                        M02 = kh6.M0(2131742376, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = ws3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ws3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        ow7Var2.setAnimationsEnabled(true);
                                        ow7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    ow7Var2.setAnimationsEnabled(true);
                                    ow7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        ow7Var2.setAnimationsEnabled(true);
                        ow7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        gtb gtbVar3 = (gtb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                gtbVar3.r(kh6.M0(2131744406, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                gtbVar = gtbVar3;
                                gtbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                gtbVar = gtbVar3;
                                String M07 = kh6.M0(2131744406, null);
                                long j2 = dataSettingsActivity.Y;
                                gtbVar.r(M07, j2 <= 0 ? "" : bm.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                gtbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            gtbVar = gtbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                lab c4 = lab.c(i33);
                                gtbVar.r(kh6.M0(2131748033, null), bm.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(bna.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(bna.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    gtbVar.r(kh6.M0(2131744410, null), kh6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748926 : 2131745504, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                gtbVar = gtbVar;
                            }
                        }
                        gtbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                pj4 pj4Var = (pj4) ig9Var.a;
                int id = pj4Var.b != null ? pj4Var.getId() : -1;
                nj4 nj4Var = (nj4) ((rj4) obj2).h.get(i);
                pj4Var.b = nj4Var;
                pj4Var.e = i;
                pj4Var.setContentDescription(nj4Var.b);
                pj4Var.requestLayout();
                boolean z18 = pj4Var.n;
                nj4 nj4Var2 = pj4Var.b;
                if (z18 != (nj4Var2 != null && nj4Var2.g)) {
                    bn.release(pj4Var, pj4Var.r);
                    bn.release(pj4Var, pj4Var.P);
                    bn.release(pj4Var, pj4Var.R);
                    bn.release(pj4Var, pj4Var.T);
                    if (pj4Var.m0) {
                        pj4Var.r = bn.update(pj4Var.b.g ? 26 : 0, pj4Var, pj4Var.r, pj4Var.s);
                        pj4Var.P = bn.update(pj4Var.b.g ? 26 : 0, pj4Var, pj4Var.P, pj4Var.Q);
                        pj4Var.R = bn.update(pj4Var.b.g ? 26 : 0, pj4Var, pj4Var.R, pj4Var.S);
                        pj4Var.T = bn.update(pj4Var.b.g ? 26 : 0, pj4Var, pj4Var.T, pj4Var.U);
                    }
                    pj4Var.n = pj4Var.b.g;
                }
                if (id != pj4Var.getId()) {
                    pj4Var.l0 = pj4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                py0 py0Var = (py0) ig9Var.a;
                mk4 mk4Var = (mk4) obj2;
                ArrayList arrayList2 = mk4Var.r1;
                ArrayList arrayList3 = mk4Var.q1;
                if (i < arrayList3.size()) {
                    lxb.s(py0Var.getImageView(), nwb.J5, null, PorterDuff.Mode.MULTIPLY);
                    di7 di7Var = (di7) arrayList3.get(i);
                    lxb.X(py0Var.getTextView(), nwb.j5, null);
                    int i46 = di7Var.g;
                    int i47 = xi7.x5;
                    int i48 = i46 & 31;
                    py0Var.a(pa7.C5(dy3.m(di7Var.b, py0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), di7Var.c, py0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new ar4(mk4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, di7Var.m), false);
                    py0Var.getTextView().setEmojiColor(nwb.w0(nwb.Di, mk4Var.H0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!di7Var.a(k5.a(mk4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    py0Var.setChecked(z7);
                    break;
                } else {
                    py0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = py0Var.getImageView();
                    int i50 = nwb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    lxb.x(imageView, drawable3, i50, null, mode2);
                    lxb.x(py0Var.getImageView(), drawable4, nwb.k7, null, mode2);
                    zo2 zo2Var = new zo2(drawable3, drawable4);
                    lxb.X(py0Var.getTextView(), nwb.q6, null);
                    py0Var.a(kh6.M0(2131751674, null), 0, zo2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = ig9Var.a;
                lo4 lo4Var = (lo4) ((uo4) obj2).F.get(i);
                int i51 = lo4Var.b;
                ro roVar = lo4Var.f;
                String str2 = lo4Var.a;
                int F = js8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            to4 to4Var = (to4) view5;
                            to4Var.f = str2.toString();
                            to4Var.d = ((Float) roVar.get(null)).floatValue();
                            to4Var.b = lo4Var.d;
                            to4Var.c = lo4Var.e;
                            to4Var.e = roVar;
                            to4Var.invalidate();
                            break;
                        }
                    } else {
                        zk5 zk5Var4 = (zk5) view5;
                        zk5Var4.setTextColor(nwb.x0(null, nwb.L6, false));
                        zk5Var4.setText(str2);
                        break;
                    }
                } else {
                    md mdVar = (md) view5;
                    mdVar.setTextColor(nwb.x0(null, nwb.j5, false));
                    mdVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                rn6 rn6Var = (rn6) obj2;
                int i52 = ig9Var.f;
                View view6 = ig9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                wtb wtbVar4 = (wtb) view6;
                                if (i == rn6Var.s) {
                                    wtbVar4.setText(kh6.M0(2131748477, null));
                                    break;
                                }
                            }
                        } else {
                            evb evbVar3 = (evb) view6;
                            if (i == rn6Var.r) {
                                lxb.X(evbVar3.getTextView(), nwb.p7, null);
                                evbVar3.b(kh6.M0(2131748476, null), false);
                                break;
                            }
                        }
                    } else {
                        rtb rtbVar = (rtb) view6;
                        if (i == rn6Var.c) {
                            rtbVar.b(R.drawable.msg_contact_add, kh6.M0(2131754461, null), kh6.M0(2131754460, null), true);
                            break;
                        } else if (i == rn6Var.d) {
                            rtbVar.b(R.drawable.msg_permissions, kh6.M0(2131745185, null), kh6.M0(2131745184, null), true);
                            break;
                        } else if (i == rn6Var.e) {
                            rtbVar.b(R.drawable.msg_clearcache, kh6.M0(2131752056, null), kh6.M0(2131752052, null), true);
                            break;
                        } else if (i == rn6Var.f) {
                            rtbVar.b(R.drawable.msg_newphone, kh6.M0(2131752511, null), kh6.M0(2131752510, null), true);
                            break;
                        } else if (i == rn6Var.h) {
                            rtbVar.b(R.drawable.msg_help, kh6.M0(2131751741, null), kh6.M0(2131751740, null), false);
                            break;
                        }
                    }
                } else {
                    zk5 zk5Var5 = (zk5) view6;
                    if (i == 0) {
                        zk5Var5.setText(kh6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(ig9Var, i);
                break;
            case 9:
                H(ig9Var, i);
                break;
            case 10:
                hh8 hh8Var = (hh8) ig9Var.a;
                qf8 qf8Var = (qf8) obj2;
                hh8Var.setAlbumsCount(qf8Var.n);
                while (true) {
                    byte b2 = qf8Var.n;
                    if (i34 >= b2) {
                        hh8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < qf8Var.d.size()) {
                            hh8Var.a(i34, (xt6) qf8Var.d.get(i53));
                        } else {
                            hh8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(ig9Var, i);
                break;
            case 12:
                J(ig9Var, i);
                break;
            case 13:
                K(ig9Var, i);
                break;
            case 14:
                L(ig9Var, i);
                break;
            case 15:
                M(ig9Var, i);
                break;
            case 16:
                N(ig9Var, i);
                break;
            case 17:
                O(ig9Var, i);
                break;
            default:
                jrc jrcVar = (jrc) ig9Var.a;
                lrc lrcVar = (lrc) obj2;
                irc ircVar = (irc) lrcVar.h.get(i);
                jrcVar.a = ircVar;
                jrcVar.setContentDescription(ircVar.b);
                jrcVar.setAlpha(1.0f);
                jrcVar.requestLayout();
                if (lrcVar.n0 && (krcVar = lrcVar.E) != null && krcVar.z(i)) {
                    z5 = true;
                }
                jrcVar.setReordering(z5);
                break;
        }
    }

    @Override // mf9
    public final void u(ig9 ig9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = ig9Var.f;
                View view = ig9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    s59 s59Var = (s59) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != s59Var.h) {
                        s59Var.h = contains;
                        s59Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        s59Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (ig9Var.f != 3 || !list.contains(0)) {
                    t(ig9Var, i);
                    break;
                } else {
                    ktb ktbVar = (ktb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            ktbVar.setChecked(bna.V0);
                            break;
                        }
                    } else {
                        ktbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.u(ig9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [r82] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        View zk5Var;
        View view;
        FrameLayout frameLayout2;
        View view2;
        View zk5Var2;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        iwb iwbVar4;
        iwb iwbVar5;
        View ktbVar;
        fg8 fg8Var;
        ViewGroup viewGroup2;
        View skaVar;
        FrameLayout frameLayout3;
        byte b = this.c;
        byte b2 = 6;
        byte b3 = 17;
        byte b4 = 4;
        Object obj = this.e;
        final byte b5 = 2;
        final byte b6 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    frameLayout = new zk5(context);
                } else if (i == 1) {
                    frameLayout = new ktb(context);
                } else if (i == 2) {
                    evb evbVar = new evb(context);
                    evbVar.setCanDisable(true);
                    frameLayout = evbVar;
                } else {
                    frameLayout = new wtb(context);
                }
                frameLayout.setLayoutParams(new uf9(-1, -2));
                return new re9(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                x82 x82Var = (x82) obj;
                boolean z = x82Var.J;
                iwb iwbVar6 = x82Var.c;
                switch (i) {
                    case 0:
                        zk5Var = new zk5((Context) obj2, nwb.L6, 21, 15, false, x82Var.c);
                        break;
                    case 1:
                        View skaVar2 = new ska(context2, (op9) null);
                        new zo2(new ColorDrawable(nwb.w0(nwb.a7, iwbVar6)), nwb.X0(context2, R.drawable.greydivider, nwb.b7)).x = true;
                        zk5Var = skaVar2;
                        break;
                    case 2:
                        zk5Var = new wtb(context2, iwbVar6);
                        break;
                    case 3:
                        zk5Var = new gtb(context2, iwbVar6);
                        break;
                    case 4:
                    case 11:
                        s82 s82Var = new s82(this, (Context) obj2, x82Var.U ? 1 : 0, x82Var.c, i);
                        if (i == 11 && !z) {
                            s82Var.setTextRight(98);
                            zo8 b7 = s82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b7.setOnClickListener(new View.OnClickListener(this) { // from class: r82
                                public final /* synthetic */ a40 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b8 = z2;
                                    a40 a40Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((x82) a40Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((x82) a40Var.e).s0(-3);
                                            break;
                                        default:
                                            ((x82) a40Var.e).l0(view3, (aq8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        s82Var.e();
                        s82Var.setIconsColor(nwb.o7);
                        s82Var.c(new t82(this, s82Var, i));
                        zk5Var = s82Var;
                        break;
                    case 5:
                    default:
                        v82 v82Var = new v82(this, (Context) obj2, x82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: r82
                            public final /* synthetic */ a40 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b8 = b5;
                                a40 a40Var = this.b;
                                switch (b8) {
                                    case 0:
                                        ((x82) a40Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((x82) a40Var.e).s0(-3);
                                        break;
                                    default:
                                        ((x82) a40Var.e).l0(view3, (aq8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, x82Var.c);
                        if (!z) {
                            v82Var.setTextRight(dv7.V1);
                            v82Var.b().setOnClickListener(new cd1((Object) this, (Object) v82Var, (byte) 12));
                        }
                        int i2 = nwb.o7;
                        v82Var.setIconsColor(i2);
                        mi2 mi2Var = v82Var.r;
                        if (mi2Var != null) {
                            mi2Var.getCheckBoxBase().i(bm.M(6.0f));
                            CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
                            float f = v82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        v82Var.getCheckBox().b(-1, i2, nwb.k7);
                        v82Var.c(new b00(this, v82Var, b5));
                        v82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = v82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, v82Var, b5));
                        textView.setOnKeyListener(new y6(v82Var, b5));
                        zk5Var = v82Var;
                        break;
                    case 6:
                        zk5Var = new ktb(context2, iwbVar6);
                        break;
                    case 7:
                        u82 u82Var = new u82(this, context2, x82Var.U ? 1 : 0);
                        u82Var.e();
                        if (!z) {
                            u82Var.setTextRight(98);
                            u82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: r82
                                public final /* synthetic */ a40 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b8 = b6;
                                    a40 a40Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((x82) a40Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((x82) a40Var.e).s0(-3);
                                            break;
                                        default:
                                            ((x82) a40Var.e).l0(view3, (aq8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        u82Var.setIconsColor(nwb.o7);
                        u82Var.c(new b00(this, u82Var, b6));
                        zk5Var = u82Var;
                        break;
                    case 8:
                        View q82Var = new q82(context2, false ? 1 : 0);
                        q82Var.setTag(-33024);
                        zk5Var = q82Var;
                        break;
                    case 9:
                        View wbVar = new wb(b2, context2, this);
                        wbVar.setTag(-33024);
                        zk5Var = wbVar;
                        break;
                    case 10:
                        yp8 yp8Var = new yp8(context2, iwbVar6);
                        yp8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        zk5Var = yp8Var;
                        break;
                }
                return j07.h(zk5Var, zk5Var, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    ktb ktbVar2 = new ktb(context3);
                    ktbVar2.d(nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
                    ktbVar2.setTypeface(bm.o());
                    ktbVar2.setHeight(56);
                    view = ktbVar2;
                } else if (i == 1) {
                    view = new ska(context3, (op9) null);
                } else if (i == 2) {
                    view = new zk5(context3);
                } else if (i != 3) {
                    view = i != 4 ? new wtb(context3) : new ow7(context3);
                } else {
                    kva kvaVar = new kva(context3, null);
                    kvaVar.setCallback(new nv2(this, (byte) 14));
                    view = kvaVar;
                }
                return j07.h(view, view, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View gtbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new gtb(context4) : new ow7(context4) : new wtb(context4) : new ktb(context4) : new zk5(context4, 22) : new evb(context4) : new ska(context4, (op9) null);
                return j07.h(gtbVar, gtbVar, -1, -2);
            case 4:
                return new re9(new pj4((rj4) obj, (Context) obj2));
            case 5:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new uf9(-1, -2));
                return new re9(py0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = js8.F(js8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new zk5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new md(launchActivity, null);
                } else {
                    to4 to4Var = new to4(launchActivity);
                    to4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    to4Var.h = textPaint;
                    textPaint.setTextSize(bm.M(16.0f));
                    r6a r6aVar = new r6a(launchActivity);
                    to4Var.a = r6aVar;
                    r6aVar.setReportChanges(true);
                    r6aVar.setDelegate(new so4((Object) to4Var, (byte) (false ? 1 : 0)));
                    r6aVar.setImportantForAccessibility(2);
                    to4Var.addView(r6aVar, k1f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = to4Var;
                }
                frameLayout2.setLayoutParams(new uf9(-1, -2));
                return new re9(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View zk5Var3 = new zk5(context5);
                    lxb.h(nwb.d6, null, zk5Var3);
                    view2 = zk5Var3;
                } else if (i == 1) {
                    rtb rtbVar = new rtb(context5);
                    rtbVar.setMultilineDetail(true);
                    lxb.h(nwb.d6, null, rtbVar);
                    view2 = rtbVar;
                } else if (i == 2) {
                    view2 = new ska(context5, (op9) null);
                } else if (i != 3) {
                    view2 = new wtb(context5);
                } else {
                    View evbVar2 = new evb(context5);
                    lxb.h(nwb.d6, null, evbVar2);
                    view2 = evbVar2;
                }
                return j07.h(view2, view2, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    iwbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    zk5Var2 = new zk5(context6, iwbVar);
                } else if (i == 1) {
                    iwbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    zk5Var2 = new ktb(context6, iwbVar2);
                } else if (i == 2) {
                    zk5Var2 = new rtb(context6);
                } else if (i == 3) {
                    iwbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    zk5Var2 = new ow7((Context) obj2, 21, 64, true, iwbVar3);
                } else if (i == 4) {
                    zk5Var2 = new ska(context6, (op9) null);
                } else if (i != 5) {
                    iwbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    zk5Var2 = new wtb(context6, iwbVar5);
                } else {
                    iwbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    zk5Var2 = new evb(0, iwbVar4, context6);
                }
                return new re9(zk5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    ktbVar = new ktb(context7);
                } else if (i == 1) {
                    ktbVar = new evb(context7);
                } else if (i == 3) {
                    ktbVar = new zk5(context7);
                } else if (i != 4) {
                    ktbVar = new wtb(context7);
                } else {
                    ktbVar = new n68(context7);
                    ktbVar.setTag(-33024);
                }
                return new re9(ktbVar);
            case 10:
                Context context8 = (Context) obj2;
                hh8 hh8Var = new hh8(context8);
                hh8Var.e = new Paint();
                hh8Var.b = new xt6[4];
                hh8Var.a = new fh8[4];
                for (int i3 = 0; i3 < 4; i3++) {
                    hh8Var.a[i3] = new fh8(hh8Var, context8);
                    hh8Var.addView(hh8Var.a[i3]);
                    hh8Var.a[i3].setVisibility(4);
                    hh8Var.a[i3].setTag(Integer.valueOf(i3));
                    hh8Var.a[i3].setOnClickListener(new sc7(hh8Var, b3));
                }
                hh8Var.setDelegate(new p68(this, b4));
                return new re9(hh8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    iwb iwbVar7 = ((wg8) obj).J0;
                    hg8 hg8Var = new hg8(context9);
                    hg8Var.e = new va7(hg8Var, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    hg8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    hg8Var.addView(textView2, k1f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    hg8Var.b = textView3;
                    lxb.X(textView3, nwb.og, iwbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    hg8Var.addView(textView3, k1f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    jg8 jg8Var = new jg8(context9);
                    Paint paint = new Paint();
                    jg8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    jg8Var.b = paint2;
                    jg8Var.c = bm.M(16.0f);
                    jg8Var.d = 0;
                    jg8Var.e = 0.0f;
                    jg8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    hg8Var.c = jg8Var;
                    hg8Var.addView(jg8Var, k1f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    hg8Var.setSeekBarDelegate(new p68((Object) this, (byte) 5));
                    fg8Var = hg8Var;
                } else {
                    fg8 fg8Var2 = new fg8(context9);
                    fg8Var2.setOnClickListener(new sc7(this, (byte) 15));
                    fg8Var = fg8Var2;
                }
                return new re9(fg8Var);
            case 12:
                eh8 eh8Var = (eh8) obj;
                boolean z3 = eh8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    xf8 xf8Var = new xf8(context10, null);
                    xf8Var.setDelegate(new bh8(this));
                    xf8Var.getCheckFrame().setVisibility(eh8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = xf8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new uf9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, k1f.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new dna(1, null, context10);
                } else if (i != 3) {
                    rr3 rr3Var = new rr3(context10, null);
                    rr3Var.setForceDarkTheme(z3);
                    viewGroup2 = rr3Var;
                } else {
                    gtb gtbVar2 = new gtb(23, context10, true);
                    gtbVar2.setLayoutParams(new uf9(-1, -2));
                    viewGroup2 = gtbVar2;
                    if (z3) {
                        lxb.W(gtbVar2.a, eh8Var.w0, null);
                        lxb.s(gtbVar2.e, nwb.gh, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = gtbVar2;
                    }
                }
                return new re9(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                jh8 jh8Var = new jh8(context11);
                jh8Var.setWillNotDraw(false);
                lf0 lf0Var = new lf0(context11);
                jh8Var.a = lf0Var;
                lf0Var.setRoundRadius(bm.M(4.0f));
                jh8Var.addView(lf0Var, k1f.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                jh8Var.b = frameLayout5;
                jh8Var.addView(frameLayout5, k1f.e(42, 42, 53));
                ih8 ih8Var = new ih8(context11);
                jh8Var.e = ih8Var;
                ih8Var.setWillNotDraw(false);
                ih8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                jh8Var.addView(ih8Var, k1f.e(-1, 16, 83));
                ih8Var.addView(bh4.k(context11, R.drawable.ic_video), k1f.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                jh8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                ih8Var.addView(textView4, k1f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                mi2 mi2Var2 = new mi2(24, null, context11);
                jh8Var.c = mi2Var2;
                mi2Var2.setDrawBackgroundAsArc(11);
                mi2Var2.b(nwb.W9, nwb.X9, nwb.V9);
                jh8Var.addView(mi2Var2, k1f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                mi2Var2.setVisibility(0);
                jh8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new sc7(this, (byte) 19));
                return new re9(jh8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    skaVar = new ska(context12, (op9) null);
                } else if (i == 1) {
                    skaVar = new evb(context12);
                    lxb.h(nwb.d6, null, skaVar);
                } else if (i == 2) {
                    skaVar = new zk5(context12);
                    lxb.h(nwb.d6, null, skaVar);
                } else if (i == 3) {
                    skaVar = new ktb(context12);
                    lxb.h(nwb.d6, null, skaVar);
                } else if (i == 4) {
                    skaVar = new wtb(context12);
                } else if (i != 6) {
                    skaVar = new s59((ProxyListActivity) obj, context12);
                    lxb.h(nwb.d6, null, skaVar);
                } else {
                    skaVar = new kva(context12, null);
                    lxb.h(nwb.d6, null, skaVar);
                }
                return j07.h(skaVar, skaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                jsa jsaVar = (jsa) obj;
                if (i != 0) {
                    FrameLayout mz8Var = new mz8(context13, r10);
                    mz8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    jsaVar.k1 = textView5;
                    lxb.X(textView5, nwb.J5, jsaVar.H0);
                    jsaVar.k1.setTextSize(1, 14.0f);
                    jsaVar.k1.setGravity(17);
                    jsaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    mz8Var.addView(jsaVar.k1, k1f.c(40.0f, -1));
                    frameLayout3 = mz8Var;
                } else {
                    frameLayout3 = new gsa(54, jsaVar.H0, context13, false);
                }
                return new re9(frameLayout3);
            case 16:
                return new re9(new mnb((nnb) obj, ((nnb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View yh3Var = i == 0 ? new yh3(context14, false) : new pg6(context14);
                yh3Var.setLayoutParams(new uf9(-1, -2));
                return new re9(yh3Var);
            default:
                return new re9(new jrc((lrc) obj, (Context) obj2));
        }
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                x82 x82Var = (x82) obj;
                jp8 jp8Var = x82Var.z1;
                boolean z = x82Var.J;
                int i2 = ig9Var.f;
                View view = ig9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                aq8 aq8Var = (aq8) view;
                                aq8Var.setTag(1);
                                CharSequence charSequence = x82Var.e0;
                                aq8Var.o(charSequence != null ? charSequence : "", kh6.M0(2131754467, null), false);
                                aq8Var.setTag(null);
                                if (!z) {
                                    aq8Var.e.a(jp8Var.b(-3), false);
                                }
                                x82Var.w0(ig9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = ig9Var.b();
                            aq8 aq8Var2 = (aq8) view;
                            aq8Var2.setTag(1);
                            aq8Var2.a.a(x82Var.n0, false);
                            int i3 = b2 - x82Var.F0;
                            aq8Var2.o(x82Var.W[i3], kh6.M0(z ? 2131743641 : 2131747440, null), true);
                            aq8Var2.setTag(null);
                            if (x82Var.w0 == b2) {
                                EditTextBoldCursor textView = aq8Var2.getTextView();
                                textView.requestFocus();
                                x82Var.d.w(textView);
                                x82Var.w0 = -1;
                            }
                            if (!z) {
                                aq8Var2.e.a(jp8Var.b(i3), false);
                            }
                            x82Var.w0(b2, view);
                            break;
                        }
                    } else {
                        aq8 aq8Var3 = (aq8) view;
                        aq8Var3.setTag(1);
                        CharSequence charSequence2 = x82Var.d0;
                        aq8Var3.o(charSequence2 != null ? charSequence2 : "", kh6.M0(2131746115, null), false);
                        aq8Var3.setTag(null);
                        aq8Var3.e.a(jp8Var.b(-2), false);
                        x82Var.w0(ig9Var.b(), view);
                        break;
                    }
                } else {
                    aq8 aq8Var4 = (aq8) view;
                    aq8Var4.setTag(1);
                    CharSequence charSequence3 = x82Var.c0;
                    aq8Var4.o(charSequence3 != null ? charSequence3 : "", kh6.M0(z ? 2131743639 : 2131746114, null), true);
                    aq8Var4.setTag(null);
                    x82Var.w0(ig9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (ig9Var.f == 3) {
                    ktb ktbVar = (ktb) ig9Var.a;
                    int b3 = ig9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = bna.a;
                                            ktbVar.setChecked(be6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = bna.a;
                                        ktbVar.setChecked(be6.e(2048));
                                        break;
                                    }
                                } else {
                                    ktbVar.setChecked(bna.y0);
                                    break;
                                }
                            } else {
                                ktbVar.setChecked(bna.x0);
                                break;
                            }
                        } else {
                            ktbVar.setChecked(bna.w0);
                            break;
                        }
                    } else {
                        ktbVar.setChecked(bna.z0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ig9Var.f == 3) {
                    ktb ktbVar2 = (ktb) ig9Var.a;
                    int b4 = ig9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            ktbVar2.setChecked(bna.V0);
                            break;
                        }
                    } else {
                        ktbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // mf9
    public final void z(ig9 ig9Var) {
        switch (this.c) {
            case 1:
                x82 x82Var = (x82) this.e;
                int i = ig9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((aq8) ig9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (x82Var.U) {
                            p82 p82Var = x82Var.O;
                            if (p82Var != null) {
                                p82Var.f();
                            }
                            x82Var.n0(true);
                        }
                        x82Var.s1 = null;
                        textView.clearFocus();
                        x82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public a40(uo4 uo4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = uo4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ a40(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public a40(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
