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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v30 extends be9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public v30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        nh3 nh3Var = new nh3();
        nh3Var.a = fg6.M0(2131743766, null);
        nh3Var.b = fg6.M0(2131743758, null);
        nh3Var.c = (byte) 0;
        nh3Var.d = (byte) 0;
        nh3Var.e = true;
        nh3Var.f = false;
        nh3Var.g = (byte) 0;
        nh3Var.h = currentTimeMillis;
        nh3Var.i = false;
        nh3Var.j = false;
        nh3Var.k = 2;
        arrayList.add(nh3Var);
        nh3 nh3Var2 = new nh3();
        nh3Var2.a = fg6.M0(2131743765, null);
        nh3Var2.b = fg6.M0(2131743757, null);
        nh3Var2.c = (byte) 1;
        nh3Var2.d = (byte) 2;
        nh3Var2.e = false;
        nh3Var2.f = false;
        nh3Var2.g = (byte) 0;
        nh3Var2.h = currentTimeMillis - 3600;
        nh3Var2.i = false;
        nh3Var2.j = false;
        nh3Var2.k = -1;
        arrayList.add(nh3Var2);
        nh3 nh3Var3 = new nh3();
        nh3Var3.a = fg6.M0(2131743764, null);
        nh3Var3.b = fg6.M0(2131743756, null);
        nh3Var3.c = (byte) 2;
        nh3Var3.d = (byte) 3;
        nh3Var3.e = false;
        nh3Var3.f = true;
        nh3Var3.g = (byte) 0;
        nh3Var3.h = currentTimeMillis - 7200;
        nh3Var3.i = false;
        nh3Var3.j = true;
        nh3Var3.k = -1;
        arrayList.add(nh3Var3);
        nh3 nh3Var4 = new nh3();
        nh3Var4.a = fg6.M0(2131743763, null);
        nh3Var4.b = fg6.M0(2131743755, null);
        nh3Var4.c = (byte) 3;
        nh3Var4.d = (byte) 0;
        nh3Var4.e = false;
        nh3Var4.f = false;
        nh3Var4.g = (byte) 2;
        nh3Var4.h = currentTimeMillis - 10800;
        nh3Var4.i = false;
        nh3Var4.j = false;
        nh3Var4.k = -1;
        arrayList.add(nh3Var4);
        nh3 nh3Var5 = new nh3();
        nh3Var5.a = fg6.M0(2131743762, null);
        nh3Var5.b = fg6.M0(2131743754, null);
        nh3Var5.c = (byte) 4;
        nh3Var5.d = (byte) 0;
        nh3Var5.e = false;
        nh3Var5.f = false;
        nh3Var5.g = (byte) 1;
        nh3Var5.h = currentTimeMillis - 14400;
        nh3Var5.i = false;
        nh3Var5.j = false;
        nh3Var5.k = 2;
        arrayList.add(nh3Var5);
        nh3 nh3Var6 = new nh3();
        nh3Var6.a = fg6.M0(2131743761, null);
        nh3Var6.b = fg6.M0(2131743753, null);
        nh3Var6.c = (byte) 5;
        nh3Var6.d = (byte) 0;
        nh3Var6.e = false;
        nh3Var6.f = false;
        nh3Var6.g = (byte) 0;
        nh3Var6.h = currentTimeMillis - 18000;
        nh3Var6.i = false;
        nh3Var6.j = false;
        nh3Var6.k = -1;
        arrayList.add(nh3Var6);
        nh3 nh3Var7 = new nh3();
        nh3Var7.a = fg6.M0(2131743760, null);
        nh3Var7.b = fg6.M0(2131743752, null);
        nh3Var7.c = (byte) 6;
        nh3Var7.d = (byte) 0;
        nh3Var7.e = false;
        nh3Var7.f = false;
        nh3Var7.g = (byte) 0;
        nh3Var7.h = currentTimeMillis - 21600;
        nh3Var7.i = true;
        nh3Var7.j = false;
        nh3Var7.k = -1;
        arrayList.add(nh3Var7);
        nh3 nh3Var8 = new nh3();
        nh3Var8.a = fg6.M0(2131743759, null);
        nh3Var8.b = fg6.M0(2131743751, null);
        nh3Var8.c = (byte) 0;
        nh3Var8.d = (byte) 0;
        nh3Var8.e = false;
        nh3Var8.f = false;
        nh3Var8.g = (byte) 0;
        nh3Var8.h = currentTimeMillis - 25200;
        nh3Var8.i = true;
        nh3Var8.j = false;
        nh3Var8.k = -1;
        arrayList.add(nh3Var8);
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
    private final void G(ef9 ef9Var, int i) {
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
        int i31 = ef9Var.f;
        if (i31 == 0) {
            vj5 vj5Var = (vj5) ef9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                vj5Var.setText(fg6.M0(2131747584, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                vj5Var.setText(fg6.M0(2131748966, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                vj5Var.setText(fg6.M0(2131750843, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                vj5Var.setText(fg6.M0(2131747566, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                vj5Var.setText(fg6.M0(2131745790, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                vj5Var.setText(fg6.M0(2131742873, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                vj5Var.setText(fg6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    vj5Var.setText(fg6.M0(2131745009, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            osb osbVar = (osb) ef9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = qh7.s1(i2).Z3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                osbVar.f(fg6.M0(2131748962, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                osbVar.f(fg6.M0(2131748961, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                osbVar.f(fg6.M0(2131748963, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                osbVar.g(fg6.M0(2131748965, null), fg6.M0(2131748964, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                osbVar.f(fg6.M0(2131751748, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                osbVar.f(fg6.M0(2131746903, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                osbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                osbVar.g(fg6.M0(2131747551, "NotificationsService"), fg6.M0(2131747548, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.J3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                osbVar.g(fg6.M0(2131747550, "NotificationsServiceConnection"), fg6.M0(2131747549, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.K3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                osbVar.f(fg6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                osbVar.f(fg6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                osbVar.f(fg6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                osbVar.f(fg6.M0(2131748960, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                osbVar.f(fg6.M0(2131743211, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                osbVar.f(fg6.M0(2131754287, "AllAccounts"), qh7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            vsb vsbVar = (vsb) ef9Var.a;
            vsbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                vsbVar.a(fg6.M0(2131745784, "ResetAllNotifications"), fg6.M0(2131743483, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    atb atbVar = (atb) ef9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        atbVar.setText(fg6.M0(2131745008, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            iub iubVar = (iub) ef9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = qh7.s1(i30).Z3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", fg6.M0(2131751557, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = fg6.M0(2131747830, "NoSound");
                }
                iubVar.c(fg6.M0(2131742835, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    iubVar.c(fg6.M0(2131745948, "RepeatNotifications"), i32 == 0 ? fg6.M0(2131745947, "RepeatNotificationsNever") : i32 < 60 ? fg6.G(i32, "Minutes", new Object[0]) : fg6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                iubVar.c(fg6.M0(2131743211, "Vibrate"), fg6.M0(2131743210, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                iubVar.c(fg6.M0(2131743211, "Vibrate"), fg6.M0(2131745039, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                iubVar.c(fg6.M0(2131743211, "Vibrate"), fg6.M0(2131743209, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                iubVar.c(fg6.M0(2131743211, "Vibrate"), fg6.M0(2131748467, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                iubVar.c(fg6.M0(2131743211, "Vibrate"), fg6.M0(2131747496, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        jv7 jv7Var = (jv7) ef9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = qh7.s1(i15).Z3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = fg6.M0(2131747553, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = fg6.M0(2131747607, null);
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
                        M0 = fg6.M0(2131747611, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = fg6.M0(2131747596, null);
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
                            sb.append(fg6.M0(2131747567, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(fg6.M0(2131747569, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = fg6.e1(i21);
                            sb.append(fg6.a0("NotificationsOffUntil", null, 2131747568, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(fg6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(fg6.M0(2131743856, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(fg6.M0(2131747569, "NotificationsOff"));
                        } else {
                            sb.append(fg6.M0(2131747567, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(fg6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(fg6.M0(2131747569, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(fg6.M0(2131747610, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(fg6.M0(2131747609, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                jv7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = fg6.M0(2131747582, null);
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
        jv7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(ef9 ef9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = true;
        if (i9 == 0) {
            osb osbVar = (osb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                osbVar.f(fg6.M0(2131743470, null), fma.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                osbVar.f(fg6.M0(2131745514, null), fma.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = fg6.M0(2131742758, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    osbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = fg6.M0(2131742759, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            osbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            iub iubVar = (iub) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                iubVar.b(fg6.M0(2131752518, null), true);
                if (fma.r.isEmpty()) {
                    int i10 = svb.E6;
                    iubVar.setTag(Integer.valueOf(i10));
                    qwb.X(iubVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = svb.G6;
                    iubVar.setTag(Integer.valueOf(i11));
                    qwb.X(iubVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = fma.x;
                iubVar.c(fg6.M0(2131753785, null), i12 == 0 ? fg6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? fg6.a0("AutoLockInTime", null, 2131753783, fg6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? fg6.a0("AutoLockInTime", null, 2131753783, fg6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : fg6.a0("AutoLockInTime", null, 2131753783, fg6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = svb.G6;
                iubVar.setTag(Integer.valueOf(i13));
                qwb.X(iubVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                iubVar.b(fg6.M0(2131751391, null), false);
                int i14 = svb.q7;
                iubVar.setTag(Integer.valueOf(i14));
                qwb.X(iubVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    g58 g58Var = (g58) view;
                    g58Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    g58Var.a.d();
                    return;
                }
                return;
            }
            vj5 vj5Var = (vj5) view;
            vj5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                vj5Var.setText(fg6.M0(2131745516, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    vj5Var.setText(fg6.M0(2131742671, null));
                    return;
                }
                return;
            }
        }
        atb atbVar = (atb) view;
        if (i == passcodeActivity.H) {
            atbVar.setText(fg6.M0(2131747330, null));
            atbVar.setBackground(null);
            atbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            atbVar.setText(fg6.M0(2131753782, null));
            atbVar.getTextView().setGravity(fg6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            atbVar.setText(fg6.M0(2131742670, null));
            atbVar.getTextView().setGravity(fg6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            atbVar.setText(fg6.M0(2131745515, null));
            atbVar.getTextView().setGravity(fg6.a0 ? 5 : 3);
        }
    }

    private final void I(ef9 ef9Var, int i) {
        rf8 rf8Var = (rf8) this.e;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                af8 af8Var = (af8) view;
                af8Var.setTag(Integer.valueOf(i));
                if (i == rf8Var.E) {
                    af8Var.a(rf8Var.O, fg6.M0(2131743709, null));
                    return;
                } else {
                    if (i == rf8Var.F) {
                        af8Var.a(rf8Var.P, fg6.M0(2131743710, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        cf8 cf8Var = (cf8) view;
        cf8Var.setTag(Integer.valueOf(i));
        if (i == rf8Var.b) {
            cf8Var.a(fg6.M0(2131751084, null), 0, rf8Var.H);
            return;
        }
        if (i == rf8Var.r) {
            cf8Var.a(fg6.M0(2131749049, null), -100, rf8Var.Q);
            return;
        }
        if (i == rf8Var.d) {
            cf8Var.a(fg6.M0(2131751727, null), -100, rf8Var.J);
            return;
        }
        if (i == rf8Var.c) {
            cf8Var.a(fg6.M0(2131750815, null), -100, rf8Var.I);
            return;
        }
        if (i == rf8Var.f) {
            cf8Var.a(fg6.M0(2131742449, null), -100, rf8Var.K);
            return;
        }
        if (i == rf8Var.e) {
            cf8Var.a(fg6.M0(2131745620, null), -100, rf8Var.L);
            return;
        }
        if (i == rf8Var.w) {
            cf8Var.a(fg6.M0(2131743118, null), 0, rf8Var.S);
            return;
        }
        if (i == rf8Var.s) {
            cf8Var.a(fg6.M0(2131745138, null), -100, rf8Var.R);
            return;
        }
        if (i == rf8Var.x) {
            cf8Var.a(fg6.M0(2131749288, null), 0, rf8Var.T);
            return;
        }
        if (i == rf8Var.y) {
            cf8Var.a(fg6.M0(2131745040, null), 0, rf8Var.V);
        } else if (i == rf8Var.h) {
            cf8Var.a(fg6.M0(2131750804, null), 0, rf8Var.M);
        } else if (i == rf8Var.n) {
            cf8Var.a(fg6.M0(2131744966, null), 0, rf8Var.N);
        }
    }

    private final void J(ef9 ef9Var, int i) {
        boolean Q0;
        zf8 zf8Var = (zf8) this.e;
        ss6 ss6Var = zf8Var.K;
        ArrayList arrayList = zf8Var.n;
        ArrayList arrayList2 = zf8Var.c;
        HashMap hashMap = zf8Var.b;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            se8 se8Var = (se8) view;
            se8Var.setItemSize(zf8Var.S);
            gf0 imageView = se8Var.getImageView();
            se8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (ss6Var != null) {
                ct6 ct6Var = (ct6) ss6Var.e.get(i);
                se8Var.e(ct6Var, arrayList2.size() > 1, true, false, false);
                int i3 = ct6Var.C;
                se8Var.c(zf8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(ct6Var.I);
            } else {
                gt6 gt6Var = (gt6) zf8Var.f.get(i);
                se8Var.f(gt6Var);
                se8Var.getVideoInfoContainer().setVisibility(4);
                se8Var.c(zf8Var.e ? arrayList2.indexOf(gt6Var.B) : -1, hashMap.containsKey(gt6Var.B), false);
                Q0 = PhotoViewer.Q0(gt6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            se8Var.getCheckBox().setVisibility((zf8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = zf8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            ct6 ct6Var2 = (ct6) ss6Var.e.get(i);
            hma hmaVar = (hma) view;
            hmaVar.setPhotoEntry(ct6Var2);
            hmaVar.b(hashMap.containsKey(Integer.valueOf(ct6Var2.C)), false);
            hmaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            ksb ksbVar = (ksb) view;
            if (i < arrayList.size()) {
                ksbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                ksbVar.o(R.drawable.msg_clear_recent, fg6.M0(2131752025, null), false);
            }
        }
    }

    private final void K(ef9 ef9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        eg8 eg8Var = (eg8) ef9Var.a;
        int M = ul.M(85.0f);
        int M2 = i != 0 ? ul.M(6.0f) : 0;
        eg8Var.f = M;
        ii2 ii2Var = eg8Var.c;
        gf0 gf0Var = eg8Var.a;
        dg8 dg8Var = eg8Var.e;
        eg8Var.h = M2;
        ((FrameLayout.LayoutParams) eg8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) gf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) dg8Var.getLayoutParams()).rightMargin = M2;
        gf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof ct6)) {
            if (obj instanceof gt6) {
                gt6 gt6Var = (gt6) obj;
                eg8Var.setTag(gt6Var);
                eg8Var.setImage(gt6Var);
                dg8Var.setVisibility(4);
                ii2Var.a.f(-1, true, false);
                ii2Var.setVisibility(0);
                return;
            }
            return;
        }
        ct6 ct6Var = (ct6) obj;
        int i2 = ct6Var.C;
        eg8Var.setTag(ct6Var);
        dg8Var.setVisibility(4);
        String str = ct6Var.c;
        if (str != null) {
            gf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (ct6Var.I != null) {
            gf0Var.s(ct6Var.J, ct6Var.K, true);
            if (!ct6Var.b || ct6Var.d()) {
                StringBuilder m = to9.m(i2, "thumb://", ":");
                m.append(ct6Var.I);
                gf0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                dg8Var.setVisibility(0);
                eg8Var.d.setText(ul.h0(ct6Var.E, false, false));
                gf0Var.p("vthumb://" + i2 + ":" + ct6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            gf0Var.setImageResource(R.drawable.nophotos);
        }
        ii2Var.a.f(-1, true, false);
        ii2Var.setVisibility(0);
    }

    private final void L(ef9 ef9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        switch (i4) {
            case 1:
                iub iubVar = (iub) view;
                qwb.X(iubVar.getTextView(), svb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    iubVar.b(fg6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    qwb.X(iubVar.getTextView(), svb.p7, null);
                    iubVar.b(fg6.M0(2131751538, null), false);
                    break;
                }
                break;
            case 2:
                vj5 vj5Var = (vj5) view;
                if (i == proxyListActivity.h) {
                    vj5Var.setText(fg6.M0(2131746280, null));
                    break;
                }
                break;
            case 3:
                osb osbVar = (osb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    osbVar.f(fg6.M0(2131743380, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    osbVar.f(fg6.M0(2131743382, null), fma.V0, true);
                    break;
                }
                break;
            case 4:
                atb atbVar = (atb) view;
                if (i == proxyListActivity.y) {
                    atbVar.setText(fg6.M0(2131746278, null));
                    break;
                }
                break;
            case 5:
                i49 i49Var = (i49) view;
                ema emaVar = (ema) arrayList2.get(i - proxyListActivity.n);
                i49Var.setProxy(emaVar);
                i49Var.setChecked(fma.w1 == emaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                i49Var.h = contains;
                i49Var.f.a(contains, false);
                i49Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    nua nuaVar = (nua) view;
                    ArrayList arrayList3 = new ArrayList(j49.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = fg6.a0(null, null, 2131746277, arrayList3.get(i5));
                    }
                    nuaVar.setCallback(new hb8((byte) 13));
                    nuaVar.b(fma.W0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(ef9 ef9Var, int i) {
        TextView textView;
        nra nraVar = (nra) this.e;
        int i2 = ef9Var.f;
        if (i2 == 0) {
            ((kra) ef9Var.a).setDialog(nra.y0(i - 1));
        } else {
            if (i2 != 1 || (textView = nraVar.k1) == null) {
                return;
            }
            textView.setText(fg6.a0("SharingLiveLocationTitle", null, 2131745065, fg6.G(zh6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(ef9 ef9Var, int i) {
        qmb qmbVar = (qmb) ef9Var.a;
        rmb rmbVar = (rmb) this.d;
        ArrayList arrayList = rmbVar.x;
        String str = arrayList == null ? null : ((uw6) arrayList.get(i)).a;
        int direction = rmbVar.getDirection();
        int i2 = qmb.h;
        qmbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            qmbVar.setImageDrawable(yx3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = qmbVar.b;
                if (!(drawable instanceof jm) || ((jm) drawable).h() != parseLong) {
                    qmbVar.setImageDrawable(jm.m(uic.t0, parseLong, null, qmbVar.f.d()));
                }
            } catch (Exception unused) {
                qmbVar.setImageDrawable(null);
            }
        }
        if (qmbVar.d != direction) {
            qmbVar.d = direction;
            qmbVar.requestLayout();
        }
    }

    private final void O(ef9 ef9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ef9Var.f == 0) {
            sh3 sh3Var = (sh3) ef9Var.a;
            sh3Var.s2 = i != arrayList.size() - 1;
            sh3Var.setDialog((nh3) arrayList.get(i));
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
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
                int b2 = ef9Var.b();
                if (b2 != 1) {
                    i = ((e) ((mw9) obj)).currentAccount;
                    if (!MediaController.v0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = ef9Var.b();
                t82 t82Var = (t82) obj;
                if (b3 == t82Var.G0 || b3 == t82Var.S0 || b3 == t82Var.N0 || b3 == t82Var.R0 || b3 == t82Var.O0 || b3 == t82Var.T0 || b3 == t82Var.P0 || b3 == t82Var.Q0 || b3 == t82Var.U0 || b3 == t82Var.V0 || b3 == t82Var.Z0.b || b3 == t82Var.Y0.b || b3 == t82Var.X0) {
                    break;
                }
                break;
            case 2:
                int b4 = ef9Var.b();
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
                int b5 = ef9Var.b();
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
                if (er8.G(3)[ef9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = ef9Var.b();
                lm6 lm6Var = (lm6) obj;
                if (b6 == lm6Var.c || b6 == lm6Var.d || b6 == lm6Var.e || b6 == lm6Var.f || b6 == lm6Var.h || b6 == lm6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = ef9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = ef9Var.b();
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
                zf8 zf8Var = (zf8) obj;
                if (zf8Var.K == null) {
                    if (TextUtils.isEmpty(zf8Var.w)) {
                        if (ef9Var.f != 3) {
                        }
                    } else if (ef9Var.b() >= zf8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = ef9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (ef9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (ef9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        ata ataVar;
        ata ataVar2;
        ata ataVar3;
        ata ataVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        ataVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = ataVar.M();
        if (size <= 0) {
            if (M) {
                ataVar2 = ((e) proxyListActivity).simpleActionBar;
                ataVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        ataVar3 = ((e) proxyListActivity).simpleActionBar;
        ataVar3.Z(size, M);
        if (M) {
            return;
        }
        ataVar4 = ((e) proxyListActivity).simpleActionBar;
        ataVar4.g0();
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
        ema emaVar = (ema) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(emaVar)) {
            arrayList.remove(emaVar);
        } else {
            arrayList.add(emaVar);
        }
        h(i, 1);
        E();
    }

    @Override // ie9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((t82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((nj4) obj).h.size();
            case 5:
                int size = ((ik4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((oo4) obj).F.size();
            case 7:
                return ((lm6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((le8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((rf8) obj).G;
            case 12:
                zf8 zf8Var = (zf8) obj;
                ArrayList arrayList = zf8Var.n;
                ArrayList arrayList2 = zf8Var.f;
                ss6 ss6Var = zf8Var.K;
                if (ss6Var != null) {
                    return ss6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!zf8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(zf8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                wj8 wj8Var = photoViewer.d;
                if (wj8Var == null || wj8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return zh6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((rmb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((sqc) obj).h.size();
        }
    }

    @Override // ie9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((nj4) obj).m0.get(i);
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
                return ((ema) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((rmb) this.d).x == null) {
                    return 0L;
                }
                return ((uw6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((pqc) ((sqc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // ie9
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
                t82 t82Var = (t82) obj;
                if (i == t82Var.N0 || i == t82Var.R0 || i == t82Var.S0 || i == t82Var.O0 || i == t82Var.P0 || i == t82Var.Q0 || i == t82Var.T0 || i == t82Var.Y0.b || i == t82Var.Z0.b) {
                    return 10;
                }
                if (i == t82Var.x0 || i == t82Var.E0 || i == t82Var.I0 || i == t82Var.A0) {
                    return 0;
                }
                if (i == t82Var.D0) {
                    return 1;
                }
                if (i == t82Var.H0 || i == t82Var.J0 || i == t82Var.C0 || i == t82Var.W0) {
                    return 2;
                }
                if (i == t82Var.G0 || i == t82Var.U0 || i == t82Var.X0) {
                    return 3;
                }
                if (i == t82Var.y0) {
                    return 4;
                }
                if (i == t82Var.z0) {
                    return 11;
                }
                if (i == t82Var.B0) {
                    return 7;
                }
                if (i == t82Var.K0 || i == t82Var.L0 || i == t82Var.V0) {
                    return 6;
                }
                if (i == t82Var.M0) {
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
                return er8.F(((go4) ((oo4) obj).F.get(i)).b);
            case 7:
                lm6 lm6Var = (lm6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == lm6Var.c || i == lm6Var.d || i == lm6Var.e || i == lm6Var.f || i == lm6Var.h) {
                    return 1;
                }
                if (i == lm6Var.n) {
                    return 2;
                }
                return i == lm6Var.r ? 3 : 4;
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
                rf8 rf8Var = (rf8) obj;
                return (i == rf8Var.E || i == rf8Var.F) ? 1 : 0;
            case 12:
                zf8 zf8Var = (zf8) obj;
                ArrayList arrayList = zf8Var.f;
                if (zf8Var.Z) {
                    return 2;
                }
                if (zf8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != zf8Var.n.size() ? 3 : 4;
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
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
        rs3 o;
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
        rs3 o2;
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
        ksb ksbVar;
        int i33;
        rqc rqcVar;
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
                i2 = ((e) ((mw9) obj2)).currentAccount;
                boolean v0 = MediaController.v0(i2);
                int i36 = ef9Var.f;
                View view = ef9Var.a;
                if (i36 == 0) {
                    ((vj5) view).setText(fg6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((osb) view).f(fg6.M0(2131753903, null), v0, false);
                    break;
                } else if (i36 == 2) {
                    iub iubVar = (iub) view;
                    iubVar.setEnabled(v0);
                    iubVar.c(fg6.M0(2131753907, null), fg6.M0(((h40) eqd.b.a()) == h40.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((atb) view).setText(fg6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                t82 t82Var = (t82) obj2;
                boolean z8 = t82Var.q0;
                zkc zkcVar = t82Var.Y0;
                zkc zkcVar2 = t82Var.Z0;
                nvb nvbVar = t82Var.c;
                boolean z9 = t82Var.J;
                int i37 = ef9Var.f;
                View view2 = ef9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        ro8 ro8Var = (ro8) view2;
                                        ro8Var.setDivider(false);
                                        if (i == t82Var.N0) {
                                            ro8Var.a(fg6.M0(2131746799, null), fg6.M0(2131746798, null), yp5.c, R.drawable.filled_poll_view_24, !t82Var.m0);
                                        } else {
                                            if (i == t82Var.R0) {
                                                ro8Var.a(fg6.M0(2131746824, null), fg6.M0(2131746823, null), yp5.f, R.drawable.filled_poll_multiple_24, t82Var.n0);
                                            } else if (i == t82Var.P0) {
                                                ro8Var.a(fg6.M0(2131746822, null), fg6.M0(2131746821, null), yp5.w, R.drawable.filled_poll_revote_24, t82Var.g0);
                                            } else if (i == t82Var.O0) {
                                                ro8Var.a(fg6.M0(2131746826, null), fg6.M0(2131746825, null), yp5.s, R.drawable.filled_poll_add_24, t82Var.i0);
                                            } else if (i == t82Var.Q0) {
                                                ro8Var.a(fg6.M0(2131746797, null), fg6.M0(2131746796, null), yp5.h, R.drawable.filled_poll_shuffle_24, t82Var.h0);
                                            } else if (i == t82Var.S0) {
                                                ro8Var.a(fg6.M0(2131746801, null), fg6.M0(2131746800, null), yp5.n, R.drawable.filled_poll_correct_24, t82Var.o0);
                                            } else if (i == zkcVar2.b) {
                                                ro8Var.a(fg6.M0(2131746812, null), fg6.M0(2131746811, null), yp5.e, R.drawable.filled_location, zkcVar2.a);
                                            } else if (i == zkcVar.b) {
                                                ro8Var.a(fg6.M0(2131746804, null), fg6.M0(2131746803, null), yp5.d, R.drawable.msg_folders_groups, zkcVar.a);
                                            } else if (i == t82Var.T0) {
                                                ro8Var.a(fg6.M0(2131746810, null), fg6.M0(2131746809, null), yp5.r, R.drawable.filled_poll_deadline_24, (t82Var.j0 == 0 && t82Var.k0 == 0) ? false : true);
                                                ro8Var = ro8Var;
                                                ro8Var.setDivider((t82Var.j0 == 0 && t82Var.k0 == 0) ? false : true);
                                            }
                                            ro8Var = ro8Var;
                                        }
                                        if (i == t82Var.S0) {
                                            ro8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == t82Var.O0) {
                                            Switch checkBox = ro8Var.getCheckBox();
                                            if (!t82Var.o0 && !t82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            ro8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                ksb ksbVar2 = (ksb) view2;
                                if (i == t82Var.X0) {
                                    String M04 = fg6.M0(2131746820, null);
                                    ArrayList arrayList = t82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        G = fg6.M0(2131745484, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = fg6.i0(2131750474, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = fg6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    ksbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == t82Var.U0) {
                                    t82Var.i0(ksbVar2, false);
                                    break;
                                } else {
                                    ksbVar2.g(-1, svb.Xl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int w0 = svb.w0(svb.N6, nvbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.k7, nvbVar), mode));
                                    t82Var.A1 = drawable;
                                    t82Var.B1 = drawable2;
                                    ksbVar2.p(fg6.M0(z9 ? 2131743663 : 2131754464, null), new uo2(drawable, drawable2), false);
                                    ksbVar2.x = 20;
                                    ksbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            atb atbVar = (atb) view2;
                            atbVar.setFixedSize(0);
                            new uo2(new ColorDrawable(svb.w0(svb.a7, nvbVar)), svb.X0(context, R.drawable.greydivider_bottom, svb.b7)).x = true;
                            if (i == t82Var.C0) {
                                atbVar.setText(fg6.M0(2131754465, null));
                                break;
                            } else if (i == t82Var.J0) {
                                atbVar.setFixedSize(12);
                                atbVar.setText(null);
                                break;
                            } else {
                                int i38 = t82Var.V - t82Var.b0;
                                if (i38 <= 0) {
                                    atbVar.setText(fg6.M0(z9 ? 2131743703 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    atbVar.setText(fg6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == t82Var.W0) {
                                    atbVar.setText(fg6.M0(2131746813, null));
                                    break;
                                } else {
                                    atbVar.setText(fg6.a0(null, null, 2131754463, fg6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        osb osbVar = (osb) view2;
                        if (i == t82Var.K0) {
                            osbVar.f(fg6.M0(2131743688, null), t82Var.r0, t82Var.L0 != -1);
                            osbVar.e(null, true);
                            break;
                        } else if (i == t82Var.L0) {
                            osbVar.f(fg6.M0(2131743687, null), t82Var.s0, false);
                            osbVar.e(null, true);
                            break;
                        } else if (i == t82Var.V0) {
                            osbVar.f(fg6.M0(2131746814, null), t82Var.l0, false);
                            osbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    vj5 vj5Var = (vj5) view2;
                    if (i == t82Var.x0) {
                        vj5Var.getTextView().setGravity(19);
                        vj5Var.setText(fg6.M0(z9 ? 2131743649 : 2131746840, null));
                        break;
                    } else if (i == t82Var.A0) {
                        vj5Var.getTextView().setGravity(19);
                        vj5Var.setText(fg6.M0(2131754466, null));
                        break;
                    } else {
                        vj5Var.getTextView().setGravity((fg6.a0 ? 5 : 3) | 16);
                        if (i == t82Var.E0) {
                            if (z8) {
                                vj5Var.setText(fg6.M0(2131746122, null));
                                break;
                            } else {
                                vj5Var.setText(fg6.M0(z9 ? 2131743667 : 2131754231, null));
                                break;
                            }
                        } else if (i == t82Var.I0) {
                            vj5Var.setText(fg6.M0(2131745168, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                rs3 rs3Var = dataAutoDownloadActivity.H;
                int i40 = ef9Var.f;
                View view3 = ef9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    atb atbVar2 = (atb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        atbVar2.setText(fg6.M0(2131753828, null));
                                        atbVar2.setFixedSize(0);
                                        atbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                atbVar2.setText(fg6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                atbVar2.setText(fg6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                atbVar2.setText(fg6.M0(2131753806, null));
                                            }
                                            atbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            atbVar2.setText(null);
                                            atbVar2.setFixedSize(12);
                                            atbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                jv7 jv7Var = (jv7) view3;
                                jv7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = fg6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = fg6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = fg6.M0(2131753794, null);
                                            jv7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = fg6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ss3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ss3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ss3.q(i8).o();
                                }
                                long j = o.b[ss3.x(i7)];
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
                                                    sb.append(fg6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(fg6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(fg6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(fg6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(fg6.M0(2131753811, null));
                                            } else {
                                                sb.append(fg6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, ul.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(fg6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(fg6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(fg6.a0("AutoDownloadOnUpToFor", null, 2131753805, ul.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(fg6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(fg6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    jv7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                jv7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.r0((nua) view3);
                            break;
                        }
                    } else {
                        vj5 vj5Var2 = (vj5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            vj5Var2.setText(fg6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            vj5Var2.setText(fg6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    osb osbVar2 = (osb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        osbVar2.setDrawCheckRipple(true);
                        osbVar2.f(fg6.M0(2131753815, null), rs3Var.g, false);
                        osbVar2.setTag(Integer.valueOf(rs3Var.g ? svb.f6 : svb.e6));
                        qwb.h(rs3Var.g ? svb.f6 : svb.e6, null, osbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = ef9Var.f;
                View view4 = ef9Var.a;
                switch (i42) {
                    case 1:
                        iub iubVar2 = (iub) view4;
                        iubVar2.setCanDisable(false);
                        qwb.X(iubVar2.getTextView(), svb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            iubVar2.setIcon(0);
                            int i43 = qh7.e1().getInt("VoipDataSaving", xsc.c());
                            iubVar2.c(fg6.M0(2131742823, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : fg6.M0(2131743390, null) : fg6.M0(2131743393, null) : fg6.M0(2131743391, null) : fg6.M0(2131743392, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                iubVar2.setIcon(0);
                                iubVar2.b(fg6.M0(2131746276, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    iubVar2.setIcon(0);
                                    iubVar2.setCanDisable(true);
                                    qwb.X(iubVar2.getTextView(), svb.p7, null);
                                    iubVar2.b(fg6.M0(2131745783, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        iubVar2.setIcon(0);
                                        iubVar2.b(fg6.M0(2131746518, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        vj5 vj5Var3 = (vj5) view4;
                        if (i == dataSettingsActivity.d) {
                            vj5Var3.setText(fg6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            vj5Var3.setText(fg6.M0(2131751634, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            vj5Var3.setText(fg6.M0(2131752570, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            vj5Var3.setText(fg6.M0(2131746286, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            vj5Var3.setText(fg6.M0(2131744033, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            vj5Var3.setText(fg6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            vj5Var3.setText(fg6.M0(2131745591, null));
                            break;
                        }
                        break;
                    case 3:
                        osb osbVar3 = (osb) view4;
                        if (i == dataSettingsActivity.E) {
                            osbVar3.f(fg6.M0(2131751102, null), fma.w0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                osbVar3.f("(beta only) Show MKV as Video", fma.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                osbVar3.f("(beta only) Stream All Videos", fma.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = fg6.M0(2131753750, null);
                                boolean z11 = fma.a;
                                osbVar3.f(M05, wc6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = fg6.M0(2131753748, null);
                                boolean z12 = fma.a;
                                osbVar3.f(M06, wc6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        atb atbVar3 = (atb) view4;
                        if (i == dataSettingsActivity.I) {
                            atbVar3.setText(fg6.M0(2131751116, null));
                            break;
                        }
                        break;
                    case 5:
                        jv7 jv7Var2 = (jv7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = fg6.M0(2131745592, null);
                            m0a m0aVar = y6f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = m0aVar.c(i32);
                            a = y6f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = fg6.M0(2131745599, null);
                                m0a m0aVar2 = y6f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = m0aVar2.c(i31);
                                a = y6f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = fg6.M0(2131745601, null);
                                    m0a m0aVar3 = y6f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = m0aVar3.c(i30);
                                    z3 = y6f.c.a();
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
                                                    sb2.append(fg6.M0(2131747876, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(fg6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(fg6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", ul.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(fg6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", ul.j0(jArr[ss3.x(8)], true, false)));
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
                                    jv7Var2.setAnimationsEnabled(true);
                                    jv7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = fg6.M0(2131742384, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ss3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ss3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = fg6.M0(2131742386, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ss3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ss3.q(i27).p();
                                    } else {
                                        M02 = fg6.M0(2131742385, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = ss3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ss3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        jv7Var2.setAnimationsEnabled(true);
                                        jv7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    jv7Var2.setAnimationsEnabled(true);
                                    jv7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        jv7Var2.setAnimationsEnabled(true);
                        jv7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        ksb ksbVar3 = (ksb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                ksbVar3.r(fg6.M0(2131744415, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                ksbVar = ksbVar3;
                                ksbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                ksbVar = ksbVar3;
                                String M07 = fg6.M0(2131744415, null);
                                long j2 = dataSettingsActivity.Y;
                                ksbVar.r(M07, j2 <= 0 ? "" : ul.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                ksbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            ksbVar = ksbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                p9b c4 = p9b.c(i33);
                                ksbVar.r(fg6.M0(2131748042, null), ul.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(fma.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(fma.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    ksbVar.r(fg6.M0(2131744419, null), fg6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748935 : 2131745513, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                ksbVar = ksbVar;
                            }
                        }
                        ksbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                lj4 lj4Var = (lj4) ef9Var.a;
                int id = lj4Var.b != null ? lj4Var.getId() : -1;
                jj4 jj4Var = (jj4) ((nj4) obj2).h.get(i);
                lj4Var.b = jj4Var;
                lj4Var.e = i;
                lj4Var.setContentDescription(jj4Var.b);
                lj4Var.requestLayout();
                boolean z18 = lj4Var.n;
                jj4 jj4Var2 = lj4Var.b;
                if (z18 != (jj4Var2 != null && jj4Var2.g)) {
                    um.release(lj4Var, lj4Var.r);
                    um.release(lj4Var, lj4Var.P);
                    um.release(lj4Var, lj4Var.R);
                    um.release(lj4Var, lj4Var.T);
                    if (lj4Var.m0) {
                        lj4Var.r = um.update(lj4Var.b.g ? 26 : 0, lj4Var, lj4Var.r, lj4Var.s);
                        lj4Var.P = um.update(lj4Var.b.g ? 26 : 0, lj4Var, lj4Var.P, lj4Var.Q);
                        lj4Var.R = um.update(lj4Var.b.g ? 26 : 0, lj4Var, lj4Var.R, lj4Var.S);
                        lj4Var.T = um.update(lj4Var.b.g ? 26 : 0, lj4Var, lj4Var.T, lj4Var.U);
                    }
                    lj4Var.n = lj4Var.b.g;
                }
                if (id != lj4Var.getId()) {
                    lj4Var.l0 = lj4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                ky0 ky0Var = (ky0) ef9Var.a;
                ik4 ik4Var = (ik4) obj2;
                ArrayList arrayList2 = ik4Var.r1;
                ArrayList arrayList3 = ik4Var.q1;
                if (i < arrayList3.size()) {
                    qwb.s(ky0Var.getImageView(), svb.J5, null, PorterDuff.Mode.MULTIPLY);
                    wg7 wg7Var = (wg7) arrayList3.get(i);
                    qwb.X(ky0Var.getTextView(), svb.j5, null);
                    int i46 = wg7Var.g;
                    int i47 = qh7.x5;
                    int i48 = i46 & 31;
                    ky0Var.a(k97.C5(yx3.m(wg7Var.b, ky0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), wg7Var.c, ky0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new uq4(ik4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, wg7Var.m), false);
                    ky0Var.getTextView().setEmojiColor(svb.w0(svb.Di, ik4Var.H0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!wg7Var.a(k5.a(ik4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    ky0Var.setChecked(z7);
                    break;
                } else {
                    ky0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = ky0Var.getImageView();
                    int i50 = svb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    qwb.x(imageView, drawable3, i50, null, mode2);
                    qwb.x(ky0Var.getImageView(), drawable4, svb.k7, null, mode2);
                    uo2 uo2Var = new uo2(drawable3, drawable4);
                    qwb.X(ky0Var.getTextView(), svb.q6, null);
                    ky0Var.a(fg6.M0(2131751674, null), 0, uo2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = ef9Var.a;
                go4 go4Var = (go4) ((oo4) obj2).F.get(i);
                int i51 = go4Var.b;
                ko koVar = go4Var.f;
                String str2 = go4Var.a;
                int F = er8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            no4 no4Var = (no4) view5;
                            no4Var.f = str2.toString();
                            no4Var.d = ((Float) koVar.get(null)).floatValue();
                            no4Var.b = go4Var.d;
                            no4Var.c = go4Var.e;
                            no4Var.e = koVar;
                            no4Var.invalidate();
                            break;
                        }
                    } else {
                        vj5 vj5Var4 = (vj5) view5;
                        vj5Var4.setTextColor(svb.x0(null, svb.L6, false));
                        vj5Var4.setText(str2);
                        break;
                    }
                } else {
                    nd ndVar = (nd) view5;
                    ndVar.setTextColor(svb.x0(null, svb.j5, false));
                    ndVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                lm6 lm6Var = (lm6) obj2;
                int i52 = ef9Var.f;
                View view6 = ef9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                atb atbVar4 = (atb) view6;
                                if (i == lm6Var.s) {
                                    atbVar4.setText(fg6.M0(2131748486, null));
                                    break;
                                }
                            }
                        } else {
                            iub iubVar3 = (iub) view6;
                            if (i == lm6Var.r) {
                                qwb.X(iubVar3.getTextView(), svb.p7, null);
                                iubVar3.b(fg6.M0(2131748485, null), false);
                                break;
                            }
                        }
                    } else {
                        vsb vsbVar = (vsb) view6;
                        if (i == lm6Var.c) {
                            vsbVar.b(R.drawable.msg_contact_add, fg6.M0(2131754461, null), fg6.M0(2131754460, null), true);
                            break;
                        } else if (i == lm6Var.d) {
                            vsbVar.b(R.drawable.msg_permissions, fg6.M0(2131745194, null), fg6.M0(2131745193, null), true);
                            break;
                        } else if (i == lm6Var.e) {
                            vsbVar.b(R.drawable.msg_clearcache, fg6.M0(2131752056, null), fg6.M0(2131752052, null), true);
                            break;
                        } else if (i == lm6Var.f) {
                            vsbVar.b(R.drawable.msg_newphone, fg6.M0(2131752511, null), fg6.M0(2131752510, null), true);
                            break;
                        } else if (i == lm6Var.h) {
                            vsbVar.b(R.drawable.msg_help, fg6.M0(2131751741, null), fg6.M0(2131751740, null), false);
                            break;
                        }
                    }
                } else {
                    vj5 vj5Var5 = (vj5) view6;
                    if (i == 0) {
                        vj5Var5.setText(fg6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(ef9Var, i);
                break;
            case 9:
                H(ef9Var, i);
                break;
            case 10:
                cg8 cg8Var = (cg8) ef9Var.a;
                le8 le8Var = (le8) obj2;
                cg8Var.setAlbumsCount(le8Var.n);
                while (true) {
                    byte b2 = le8Var.n;
                    if (i34 >= b2) {
                        cg8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < le8Var.d.size()) {
                            cg8Var.a(i34, (ss6) le8Var.d.get(i53));
                        } else {
                            cg8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(ef9Var, i);
                break;
            case 12:
                J(ef9Var, i);
                break;
            case 13:
                K(ef9Var, i);
                break;
            case 14:
                L(ef9Var, i);
                break;
            case 15:
                M(ef9Var, i);
                break;
            case 16:
                N(ef9Var, i);
                break;
            case 17:
                O(ef9Var, i);
                break;
            default:
                qqc qqcVar = (qqc) ef9Var.a;
                sqc sqcVar = (sqc) obj2;
                pqc pqcVar = (pqc) sqcVar.h.get(i);
                qqcVar.a = pqcVar;
                qqcVar.setContentDescription(pqcVar.b);
                qqcVar.setAlpha(1.0f);
                qqcVar.requestLayout();
                if (sqcVar.n0 && (rqcVar = sqcVar.E) != null && rqcVar.v(i)) {
                    z5 = true;
                }
                qqcVar.setReordering(z5);
                break;
        }
    }

    @Override // ie9
    public final void u(ef9 ef9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = ef9Var.f;
                View view = ef9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    i49 i49Var = (i49) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != i49Var.h) {
                        i49Var.h = contains;
                        i49Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        i49Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (ef9Var.f != 3 || !list.contains(0)) {
                    t(ef9Var, i);
                    break;
                } else {
                    osb osbVar = (osb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            osbVar.setChecked(fma.V0);
                            break;
                        }
                    } else {
                        osbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.u(ef9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [n82] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        View vj5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        View vj5Var2;
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        nvb nvbVar4;
        nvb nvbVar5;
        View osbVar;
        af8 af8Var;
        ViewGroup viewGroup2;
        View xjaVar;
        FrameLayout frameLayout3;
        byte b = this.c;
        byte b2 = 6;
        byte b3 = 17;
        byte b4 = 4;
        byte b5 = 3;
        Object obj = this.e;
        final byte b6 = 2;
        final byte b7 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    frameLayout = new vj5(context);
                } else if (i == 1) {
                    frameLayout = new osb(context);
                } else if (i == 2) {
                    iub iubVar = new iub(context);
                    iubVar.setCanDisable(true);
                    frameLayout = iubVar;
                } else {
                    frameLayout = new atb(context);
                }
                frameLayout.setLayoutParams(new qe9(-1, -2));
                return new md9(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                t82 t82Var = (t82) obj;
                boolean z = t82Var.J;
                nvb nvbVar6 = t82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        vj5Var = new vj5((Context) obj2, svb.L6, 21, 15, false, t82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View xjaVar2 = new xja(context2, (to9) null);
                        new uo2(new ColorDrawable(svb.w0(svb.a7, nvbVar6)), svb.X0(context2, R.drawable.greydivider, svb.b7)).x = true;
                        vj5Var = xjaVar2;
                        break;
                    case 2:
                        i2 = -2;
                        vj5Var = new atb(context2, nvbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        vj5Var = new ksb(context2, nvbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        o82 o82Var = new o82(this, (Context) obj2, t82Var.U ? 1 : 0, t82Var.c, i);
                        if (i == 11 && !z) {
                            o82Var.setTextRight(98);
                            sn8 b8 = o82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b8.setOnClickListener(new View.OnClickListener(this) { // from class: n82
                                public final /* synthetic */ v30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b9 = z2;
                                    v30 v30Var = this.b;
                                    switch (b9) {
                                        case 0:
                                            ((t82) v30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((t82) v30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((t82) v30Var.e).l0(view4, (to8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        o82Var.e();
                        o82Var.setIconsColor(svb.o7);
                        o82Var.c(new p82(this, o82Var, i));
                        vj5Var = o82Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        r82 r82Var = new r82(this, (Context) obj2, t82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: n82
                            public final /* synthetic */ v30 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b9 = b6;
                                v30 v30Var = this.b;
                                switch (b9) {
                                    case 0:
                                        ((t82) v30Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((t82) v30Var.e).s0(-3);
                                        break;
                                    default:
                                        ((t82) v30Var.e).l0(view4, (to8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, t82Var.c);
                        if (!z) {
                            r82Var.setTextRight(yt7.V1);
                            r82Var.b().setOnClickListener(new xc1((Object) this, (Object) r82Var, (byte) 12));
                        }
                        int i4 = svb.o7;
                        r82Var.setIconsColor(i4);
                        ii2 ii2Var = r82Var.r;
                        if (ii2Var != null) {
                            ii2Var.getCheckBoxBase().i(ul.M(6.0f));
                            CheckBoxBase checkBoxBase = ii2Var.getCheckBoxBase();
                            float f = r82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        r82Var.getCheckBox().b(-1, i4, svb.k7);
                        r82Var.c(new vz(this, r82Var, b6));
                        r82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = r82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new wf(this, r82Var, b6));
                        textView.setOnKeyListener(new y6(r82Var, b6));
                        view = r82Var;
                        i2 = i3;
                        vj5Var = view;
                        break;
                    case 6:
                        i2 = -2;
                        vj5Var = new osb(context2, nvbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        q82 q82Var = new q82(this, context2, t82Var.U ? 1 : 0);
                        q82Var.e();
                        if (!z) {
                            q82Var.setTextRight(98);
                            q82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: n82
                                public final /* synthetic */ v30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b9 = b7;
                                    v30 v30Var = this.b;
                                    switch (b9) {
                                        case 0:
                                            ((t82) v30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((t82) v30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((t82) v30Var.e).l0(view4, (to8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        q82Var.setIconsColor(svb.o7);
                        q82Var.c(new vz(this, q82Var, b7));
                        vj5Var = q82Var;
                        break;
                    case 8:
                        i3 = -2;
                        View m82Var = new m82(context2, false ? 1 : 0);
                        m82Var.setTag(-33024);
                        view = m82Var;
                        i2 = i3;
                        vj5Var = view;
                        break;
                    case 9:
                        i3 = -2;
                        View vbVar = new vb(b2, context2, this);
                        vbVar.setTag(-33024);
                        view = vbVar;
                        i2 = i3;
                        vj5Var = view;
                        break;
                    case 10:
                        i3 = -2;
                        ro8 ro8Var = new ro8(context2, nvbVar6);
                        ro8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = ro8Var;
                        i2 = i3;
                        vj5Var = view;
                        break;
                }
                return ez6.h(vj5Var, vj5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    osb osbVar2 = new osb(context3);
                    osbVar2.d(svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
                    osbVar2.setTypeface(ul.o());
                    osbVar2.setHeight(56);
                    view2 = osbVar2;
                } else if (i == 1) {
                    view2 = new xja(context3, (to9) null);
                } else if (i == 2) {
                    view2 = new vj5(context3);
                } else if (i != 3) {
                    view2 = i != 4 ? new atb(context3) : new jv7(context3);
                } else {
                    nua nuaVar = new nua(context3, null);
                    nuaVar.setCallback(new yv2(this, (byte) 13));
                    view2 = nuaVar;
                }
                return ez6.h(view2, view2, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View ksbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new ksb(context4) : new jv7(context4) : new atb(context4) : new osb(context4) : new vj5(context4, 22) : new iub(context4) : new xja(context4, (to9) null);
                return ez6.h(ksbVar, ksbVar, -1, -2);
            case 4:
                return new md9(new lj4((nj4) obj, (Context) obj2));
            case 5:
                ky0 ky0Var = new ky0(0, null, (Activity) obj2);
                ky0Var.setBackground(null);
                ky0Var.setLayoutParams(new qe9(-1, -2));
                return new md9(ky0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = er8.F(er8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new vj5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new nd(launchActivity, null);
                } else {
                    no4 no4Var = new no4(launchActivity);
                    no4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    no4Var.h = textPaint;
                    textPaint.setTextSize(ul.M(16.0f));
                    x5a x5aVar = new x5a(launchActivity);
                    no4Var.a = x5aVar;
                    x5aVar.setReportChanges(true);
                    x5aVar.setDelegate(new bu9((Object) no4Var, (byte) 28));
                    x5aVar.setImportantForAccessibility(2);
                    no4Var.addView(x5aVar, n0f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = no4Var;
                }
                frameLayout2.setLayoutParams(new qe9(-1, -2));
                return new md9(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View vj5Var3 = new vj5(context5);
                    qwb.h(svb.d6, null, vj5Var3);
                    view3 = vj5Var3;
                } else if (i == 1) {
                    vsb vsbVar = new vsb(context5);
                    vsbVar.setMultilineDetail(true);
                    qwb.h(svb.d6, null, vsbVar);
                    view3 = vsbVar;
                } else if (i == 2) {
                    view3 = new xja(context5, (to9) null);
                } else if (i != 3) {
                    view3 = new atb(context5);
                } else {
                    View iubVar2 = new iub(context5);
                    qwb.h(svb.d6, null, iubVar2);
                    view3 = iubVar2;
                }
                return ez6.h(view3, view3, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    nvbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    vj5Var2 = new vj5(context6, nvbVar);
                } else if (i == 1) {
                    nvbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    vj5Var2 = new osb(context6, nvbVar2);
                } else if (i == 2) {
                    vj5Var2 = new vsb(context6);
                } else if (i == 3) {
                    nvbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    vj5Var2 = new jv7((Context) obj2, 21, 64, true, nvbVar3);
                } else if (i == 4) {
                    vj5Var2 = new xja(context6, (to9) null);
                } else if (i != 5) {
                    nvbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    vj5Var2 = new atb(context6, nvbVar5);
                } else {
                    nvbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    vj5Var2 = new iub(0, nvbVar4, context6);
                }
                return new md9(vj5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    osbVar = new osb(context7);
                } else if (i == 1) {
                    osbVar = new iub(context7);
                } else if (i == 3) {
                    osbVar = new vj5(context7);
                } else if (i != 4) {
                    osbVar = new atb(context7);
                } else {
                    osbVar = new g58(context7);
                    osbVar.setTag(-33024);
                }
                return new md9(osbVar);
            case 10:
                Context context8 = (Context) obj2;
                cg8 cg8Var = new cg8(context8);
                cg8Var.e = new Paint();
                cg8Var.b = new ss6[4];
                cg8Var.a = new ag8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    cg8Var.a[i5] = new ag8(cg8Var, context8);
                    cg8Var.addView(cg8Var.a[i5]);
                    cg8Var.a[i5].setVisibility(4);
                    cg8Var.a[i5].setTag(Integer.valueOf(i5));
                    cg8Var.a[i5].setOnClickListener(new os7(cg8Var, (byte) 15));
                }
                cg8Var.setDelegate(new z58(this, b5));
                return new md9(cg8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    nvb nvbVar7 = ((rf8) obj).J0;
                    cf8 cf8Var = new cf8(context9);
                    cf8Var.e = new q97(cf8Var, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    cf8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    cf8Var.addView(textView2, n0f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    cf8Var.b = textView3;
                    qwb.X(textView3, svb.og, nvbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    cf8Var.addView(textView3, n0f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ef8 ef8Var = new ef8(context9);
                    Paint paint = new Paint();
                    ef8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    ef8Var.b = paint2;
                    ef8Var.c = ul.M(16.0f);
                    ef8Var.d = 0;
                    ef8Var.e = 0.0f;
                    ef8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    cf8Var.c = ef8Var;
                    cf8Var.addView(ef8Var, n0f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    cf8Var.setSeekBarDelegate(new z58(this, b4));
                    af8Var = cf8Var;
                } else {
                    af8 af8Var2 = new af8(context9);
                    af8Var2.setOnClickListener(new os7(this, (byte) 13));
                    af8Var = af8Var2;
                }
                return new md9(af8Var);
            case 12:
                zf8 zf8Var = (zf8) obj;
                boolean z3 = zf8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    se8 se8Var = new se8(context10, null);
                    se8Var.setDelegate(new wf8(this));
                    se8Var.getCheckFrame().setVisibility(zf8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = se8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new qe9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, n0f.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new hma(1, null, context10);
                } else if (i != 3) {
                    or3 or3Var = new or3(context10, null);
                    or3Var.setForceDarkTheme(z3);
                    viewGroup2 = or3Var;
                } else {
                    ksb ksbVar2 = new ksb(23, context10, true);
                    ksbVar2.setLayoutParams(new qe9(-1, -2));
                    viewGroup2 = ksbVar2;
                    if (z3) {
                        qwb.W(ksbVar2.a, zf8Var.w0, null);
                        qwb.s(ksbVar2.e, svb.gh, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = ksbVar2;
                    }
                }
                return new md9(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                eg8 eg8Var = new eg8(context11);
                eg8Var.setWillNotDraw(false);
                gf0 gf0Var = new gf0(context11);
                eg8Var.a = gf0Var;
                gf0Var.setRoundRadius(ul.M(4.0f));
                eg8Var.addView(gf0Var, n0f.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                eg8Var.b = frameLayout5;
                eg8Var.addView(frameLayout5, n0f.e(42, 42, 53));
                dg8 dg8Var = new dg8(context11);
                eg8Var.e = dg8Var;
                dg8Var.setWillNotDraw(false);
                dg8Var.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
                eg8Var.addView(dg8Var, n0f.e(-1, 16, 83));
                dg8Var.addView(xg4.k(context11, R.drawable.ic_video), n0f.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                eg8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                dg8Var.addView(textView4, n0f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ii2 ii2Var2 = new ii2(24, null, context11);
                eg8Var.c = ii2Var2;
                ii2Var2.setDrawBackgroundAsArc(11);
                ii2Var2.b(svb.W9, svb.X9, svb.V9);
                eg8Var.addView(ii2Var2, n0f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ii2Var2.setVisibility(0);
                eg8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new os7(this, b3));
                return new md9(eg8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    xjaVar = new xja(context12, (to9) null);
                } else if (i == 1) {
                    xjaVar = new iub(context12);
                    qwb.h(svb.d6, null, xjaVar);
                } else if (i == 2) {
                    xjaVar = new vj5(context12);
                    qwb.h(svb.d6, null, xjaVar);
                } else if (i == 3) {
                    xjaVar = new osb(context12);
                    qwb.h(svb.d6, null, xjaVar);
                } else if (i == 4) {
                    xjaVar = new atb(context12);
                } else if (i != 6) {
                    xjaVar = new i49((ProxyListActivity) obj, context12);
                    qwb.h(svb.d6, null, xjaVar);
                } else {
                    xjaVar = new nua(context12, null);
                    qwb.h(svb.d6, null, xjaVar);
                }
                return ez6.h(xjaVar, xjaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                nra nraVar = (nra) obj;
                if (i != 0) {
                    FrameLayout gy8Var = new gy8(context13, r11);
                    gy8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    nraVar.k1 = textView5;
                    qwb.X(textView5, svb.J5, nraVar.H0);
                    nraVar.k1.setTextSize(1, 14.0f);
                    nraVar.k1.setGravity(17);
                    nraVar.k1.setPadding(0, 0, 0, ul.M(8.0f));
                    gy8Var.addView(nraVar.k1, n0f.c(40.0f, -1));
                    frameLayout3 = gy8Var;
                } else {
                    frameLayout3 = new kra(54, nraVar.H0, context13, false);
                }
                return new md9(frameLayout3);
            case 16:
                return new md9(new qmb((rmb) obj, ((rmb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View sh3Var = i == 0 ? new sh3(context14, false) : new kf6(context14);
                sh3Var.setLayoutParams(new qe9(-1, -2));
                return new md9(sh3Var);
            default:
                return new md9(new qqc((sqc) obj, (Context) obj2));
        }
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                t82 t82Var = (t82) obj;
                co8 co8Var = t82Var.z1;
                boolean z = t82Var.J;
                int i2 = ef9Var.f;
                View view = ef9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                to8 to8Var = (to8) view;
                                to8Var.setTag(1);
                                CharSequence charSequence = t82Var.e0;
                                to8Var.o(charSequence != null ? charSequence : "", fg6.M0(2131754467, null), false);
                                to8Var.setTag(null);
                                if (!z) {
                                    to8Var.e.a(co8Var.b(-3), false);
                                }
                                t82Var.w0(ef9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = ef9Var.b();
                            to8 to8Var2 = (to8) view;
                            to8Var2.setTag(1);
                            to8Var2.a.a(t82Var.n0, false);
                            int i3 = b2 - t82Var.F0;
                            to8Var2.o(t82Var.W[i3], fg6.M0(z ? 2131743650 : 2131747449, null), true);
                            to8Var2.setTag(null);
                            if (t82Var.w0 == b2) {
                                EditTextBoldCursor textView = to8Var2.getTextView();
                                textView.requestFocus();
                                t82Var.d.w(textView);
                                t82Var.w0 = -1;
                            }
                            if (!z) {
                                to8Var2.e.a(co8Var.b(i3), false);
                            }
                            t82Var.w0(b2, view);
                            break;
                        }
                    } else {
                        to8 to8Var3 = (to8) view;
                        to8Var3.setTag(1);
                        CharSequence charSequence2 = t82Var.d0;
                        to8Var3.o(charSequence2 != null ? charSequence2 : "", fg6.M0(2131746124, null), false);
                        to8Var3.setTag(null);
                        to8Var3.e.a(co8Var.b(-2), false);
                        t82Var.w0(ef9Var.b(), view);
                        break;
                    }
                } else {
                    to8 to8Var4 = (to8) view;
                    to8Var4.setTag(1);
                    CharSequence charSequence3 = t82Var.c0;
                    to8Var4.o(charSequence3 != null ? charSequence3 : "", fg6.M0(z ? 2131743648 : 2131746123, null), true);
                    to8Var4.setTag(null);
                    t82Var.w0(ef9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (ef9Var.f == 3) {
                    osb osbVar = (osb) ef9Var.a;
                    int b3 = ef9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = fma.a;
                                            osbVar.setChecked(wc6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = fma.a;
                                        osbVar.setChecked(wc6.e(2048));
                                        break;
                                    }
                                } else {
                                    osbVar.setChecked(fma.y0);
                                    break;
                                }
                            } else {
                                osbVar.setChecked(fma.x0);
                                break;
                            }
                        } else {
                            osbVar.setChecked(fma.w0);
                            break;
                        }
                    } else {
                        osbVar.setChecked(fma.z0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ef9Var.f == 3) {
                    osb osbVar2 = (osb) ef9Var.a;
                    int b4 = ef9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            osbVar2.setChecked(fma.V0);
                            break;
                        }
                    } else {
                        osbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // ie9
    public final void z(ef9 ef9Var) {
        switch (this.c) {
            case 1:
                t82 t82Var = (t82) this.e;
                int i = ef9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((to8) ef9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (t82Var.U) {
                            l82 l82Var = t82Var.O;
                            if (l82Var != null) {
                                l82Var.f();
                            }
                            t82Var.n0(true);
                        }
                        t82Var.s1 = null;
                        textView.clearFocus();
                        t82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public v30(oo4 oo4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = oo4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ v30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public v30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
