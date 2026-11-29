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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s30 extends t99 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public s30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        sg3 sg3Var = new sg3();
        sg3Var.a = nd6.M0(2131743792, null);
        sg3Var.b = nd6.M0(2131743784, null);
        sg3Var.c = (byte) 0;
        sg3Var.d = (byte) 0;
        sg3Var.e = true;
        sg3Var.f = false;
        sg3Var.g = (byte) 0;
        sg3Var.h = currentTimeMillis;
        sg3Var.i = false;
        sg3Var.j = false;
        sg3Var.k = 2;
        arrayList.add(sg3Var);
        sg3 sg3Var2 = new sg3();
        sg3Var2.a = nd6.M0(2131743791, null);
        sg3Var2.b = nd6.M0(2131743783, null);
        sg3Var2.c = (byte) 1;
        sg3Var2.d = (byte) 2;
        sg3Var2.e = false;
        sg3Var2.f = false;
        sg3Var2.g = (byte) 0;
        sg3Var2.h = currentTimeMillis - 3600;
        sg3Var2.i = false;
        sg3Var2.j = false;
        sg3Var2.k = -1;
        arrayList.add(sg3Var2);
        sg3 sg3Var3 = new sg3();
        sg3Var3.a = nd6.M0(2131743790, null);
        sg3Var3.b = nd6.M0(2131743782, null);
        sg3Var3.c = (byte) 2;
        sg3Var3.d = (byte) 3;
        sg3Var3.e = false;
        sg3Var3.f = true;
        sg3Var3.g = (byte) 0;
        sg3Var3.h = currentTimeMillis - 7200;
        sg3Var3.i = false;
        sg3Var3.j = true;
        sg3Var3.k = -1;
        arrayList.add(sg3Var3);
        sg3 sg3Var4 = new sg3();
        sg3Var4.a = nd6.M0(2131743789, null);
        sg3Var4.b = nd6.M0(2131743781, null);
        sg3Var4.c = (byte) 3;
        sg3Var4.d = (byte) 0;
        sg3Var4.e = false;
        sg3Var4.f = false;
        sg3Var4.g = (byte) 2;
        sg3Var4.h = currentTimeMillis - 10800;
        sg3Var4.i = false;
        sg3Var4.j = false;
        sg3Var4.k = -1;
        arrayList.add(sg3Var4);
        sg3 sg3Var5 = new sg3();
        sg3Var5.a = nd6.M0(2131743788, null);
        sg3Var5.b = nd6.M0(2131743780, null);
        sg3Var5.c = (byte) 4;
        sg3Var5.d = (byte) 0;
        sg3Var5.e = false;
        sg3Var5.f = false;
        sg3Var5.g = (byte) 1;
        sg3Var5.h = currentTimeMillis - 14400;
        sg3Var5.i = false;
        sg3Var5.j = false;
        sg3Var5.k = 2;
        arrayList.add(sg3Var5);
        sg3 sg3Var6 = new sg3();
        sg3Var6.a = nd6.M0(2131743787, null);
        sg3Var6.b = nd6.M0(2131743779, null);
        sg3Var6.c = (byte) 5;
        sg3Var6.d = (byte) 0;
        sg3Var6.e = false;
        sg3Var6.f = false;
        sg3Var6.g = (byte) 0;
        sg3Var6.h = currentTimeMillis - 18000;
        sg3Var6.i = false;
        sg3Var6.j = false;
        sg3Var6.k = -1;
        arrayList.add(sg3Var6);
        sg3 sg3Var7 = new sg3();
        sg3Var7.a = nd6.M0(2131743786, null);
        sg3Var7.b = nd6.M0(2131743778, null);
        sg3Var7.c = (byte) 6;
        sg3Var7.d = (byte) 0;
        sg3Var7.e = false;
        sg3Var7.f = false;
        sg3Var7.g = (byte) 0;
        sg3Var7.h = currentTimeMillis - 21600;
        sg3Var7.i = true;
        sg3Var7.j = false;
        sg3Var7.k = -1;
        arrayList.add(sg3Var7);
        sg3 sg3Var8 = new sg3();
        sg3Var8.a = nd6.M0(2131743785, null);
        sg3Var8.b = nd6.M0(2131743777, null);
        sg3Var8.c = (byte) 0;
        sg3Var8.d = (byte) 0;
        sg3Var8.e = false;
        sg3Var8.f = false;
        sg3Var8.g = (byte) 0;
        sg3Var8.h = currentTimeMillis - 25200;
        sg3Var8.i = true;
        sg3Var8.j = false;
        sg3Var8.k = -1;
        arrayList.add(sg3Var8);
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
    private final void G(xa9 xa9Var, int i) {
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
        int i31 = xa9Var.f;
        if (i31 == 0) {
            fh5 fh5Var = (fh5) xa9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                fh5Var.setText(nd6.M0(2131747604, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                fh5Var.setText(nd6.M0(2131748941, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                fh5Var.setText(nd6.M0(2131750818, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                fh5Var.setText(nd6.M0(2131747586, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                fh5Var.setText(nd6.M0(2131745813, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                fh5Var.setText(nd6.M0(2131742899, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                fh5Var.setText(nd6.M0(2131753694, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    fh5Var.setText(nd6.M0(2131745032, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            xnb xnbVar = (xnb) xa9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = ye7.t1(i2).X3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                xnbVar.f(nd6.M0(2131748937, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                xnbVar.f(nd6.M0(2131748936, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                xnbVar.f(nd6.M0(2131748938, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                xnbVar.g(nd6.M0(2131748940, null), nd6.M0(2131748939, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                xnbVar.f(nd6.M0(2131751723, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                xnbVar.f(nd6.M0(2131746923, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                xnbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                xnbVar.g(nd6.M0(2131747571, "NotificationsService"), nd6.M0(2131747568, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().m4.G3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                xnbVar.g(nd6.M0(2131747570, "NotificationsServiceConnection"), nd6.M0(2131747569, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().m4.H3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                xnbVar.f(nd6.M0(2131753692, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                xnbVar.f(nd6.M0(2131753693, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                xnbVar.f(nd6.M0(2131753691, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                xnbVar.f(nd6.M0(2131748935, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                xnbVar.f(nd6.M0(2131743237, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                xnbVar.f(nd6.M0(2131754263, "AllAccounts"), ye7.g1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            eob eobVar = (eob) xa9Var.a;
            eobVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                eobVar.a(nd6.M0(2131745807, "ResetAllNotifications"), nd6.M0(2131743509, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    job jobVar = (job) xa9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        jobVar.setText(nd6.M0(2131745031, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            rpb rpbVar = (rpb) xa9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = ye7.t1(i30).X3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", nd6.M0(2131751532, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = nd6.M0(2131747850, "NoSound");
                }
                rpbVar.c(nd6.M0(2131742861, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    rpbVar.c(nd6.M0(2131745970, "RepeatNotifications"), i32 == 0 ? nd6.M0(2131745969, "RepeatNotificationsNever") : i32 < 60 ? nd6.G(i32, "Minutes", new Object[0]) : nd6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                rpbVar.c(nd6.M0(2131743237, "Vibrate"), nd6.M0(2131743236, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                rpbVar.c(nd6.M0(2131743237, "Vibrate"), nd6.M0(2131745062, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                rpbVar.c(nd6.M0(2131743237, "Vibrate"), nd6.M0(2131743235, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                rpbVar.c(nd6.M0(2131743237, "Vibrate"), nd6.M0(2131748445, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                rpbVar.c(nd6.M0(2131743237, "Vibrate"), nd6.M0(2131747516, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        zq7 zq7Var = (zq7) xa9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = ye7.t1(i15).X3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = nd6.M0(2131747573, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = nd6.M0(2131747627, null);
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
                        M0 = nd6.M0(2131747631, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = nd6.M0(2131747616, null);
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
                            sb.append(nd6.M0(2131747587, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(nd6.M0(2131747589, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = nd6.e1(i21);
                            sb.append(nd6.a0("NotificationsOffUntil", null, 2131747588, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(nd6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(nd6.M0(2131743882, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(nd6.M0(2131747589, "NotificationsOff"));
                        } else {
                            sb.append(nd6.M0(2131747587, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(nd6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(nd6.M0(2131747589, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(nd6.M0(2131747630, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(nd6.M0(2131747629, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                zq7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = nd6.M0(2131747602, null);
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
        zq7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.C(r7).R() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(xa9 xa9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = true;
        if (i9 == 0) {
            xnb xnbVar = (xnb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                xnbVar.f(nd6.M0(2131743496, null), rha.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                xnbVar.f(nd6.M0(2131745537, null), rha.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = nd6.M0(2131742784, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    xnbVar.f(M0, c.C(i3).S(), false);
                    return;
                }
                return;
            }
            String M02 = nd6.M0(2131742785, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.C(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            xnbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            rpb rpbVar = (rpb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                rpbVar.b(nd6.M0(2131752493, null), true);
                if (rha.r.isEmpty()) {
                    int i10 = brb.E6;
                    rpbVar.setTag(Integer.valueOf(i10));
                    asb.X(rpbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = brb.G6;
                    rpbVar.setTag(Integer.valueOf(i11));
                    asb.X(rpbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = rha.x;
                rpbVar.c(nd6.M0(2131753761, null), i12 == 0 ? nd6.a0("AutoLockDisabled", null, 2131753760, new Object[0]) : i12 < 3600 ? nd6.a0("AutoLockInTime", null, 2131753759, nd6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? nd6.a0("AutoLockInTime", null, 2131753759, nd6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : nd6.a0("AutoLockInTime", null, 2131753759, nd6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = brb.G6;
                rpbVar.setTag(Integer.valueOf(i13));
                asb.X(rpbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                rpbVar.b(nd6.M0(2131751366, null), false);
                int i14 = brb.q7;
                rpbVar.setTag(Integer.valueOf(i14));
                asb.X(rpbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    b18 b18Var = (b18) view;
                    b18Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    b18Var.a.d();
                    return;
                }
                return;
            }
            fh5 fh5Var = (fh5) view;
            fh5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                fh5Var.setText(nd6.M0(2131745539, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    fh5Var.setText(nd6.M0(2131742697, null));
                    return;
                }
                return;
            }
        }
        job jobVar = (job) view;
        if (i == passcodeActivity.H) {
            jobVar.setText(nd6.M0(2131747350, null));
            jobVar.setBackground(null);
            jobVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            jobVar.setText(nd6.M0(2131753758, null));
            jobVar.getTextView().setGravity(nd6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            jobVar.setText(nd6.M0(2131742696, null));
            jobVar.getTextView().setGravity(nd6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            jobVar.setText(nd6.M0(2131745538, null));
            jobVar.getTextView().setGravity(nd6.a0 ? 5 : 3);
        }
    }

    private final void I(xa9 xa9Var, int i) {
        kb8 kb8Var = (kb8) this.e;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ua8 ua8Var = (ua8) view;
                ua8Var.setTag(Integer.valueOf(i));
                if (i == kb8Var.E) {
                    ua8Var.a(kb8Var.O, nd6.M0(2131743735, null));
                    return;
                } else {
                    if (i == kb8Var.F) {
                        ua8Var.a(kb8Var.P, nd6.M0(2131743736, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        wa8 wa8Var = (wa8) view;
        wa8Var.setTag(Integer.valueOf(i));
        if (i == kb8Var.b) {
            wa8Var.a(nd6.M0(2131751059, null), 0, kb8Var.H);
            return;
        }
        if (i == kb8Var.r) {
            wa8Var.a(nd6.M0(2131749024, null), -100, kb8Var.Q);
            return;
        }
        if (i == kb8Var.d) {
            wa8Var.a(nd6.M0(2131751702, null), -100, kb8Var.J);
            return;
        }
        if (i == kb8Var.c) {
            wa8Var.a(nd6.M0(2131750790, null), -100, kb8Var.I);
            return;
        }
        if (i == kb8Var.f) {
            wa8Var.a(nd6.M0(2131742548, null), -100, kb8Var.K);
            return;
        }
        if (i == kb8Var.e) {
            wa8Var.a(nd6.M0(2131745643, null), -100, kb8Var.L);
            return;
        }
        if (i == kb8Var.w) {
            wa8Var.a(nd6.M0(2131743144, null), 0, kb8Var.S);
            return;
        }
        if (i == kb8Var.s) {
            wa8Var.a(nd6.M0(2131745161, null), -100, kb8Var.R);
            return;
        }
        if (i == kb8Var.x) {
            wa8Var.a(nd6.M0(2131749263, null), 0, kb8Var.T);
            return;
        }
        if (i == kb8Var.y) {
            wa8Var.a(nd6.M0(2131745063, null), 0, kb8Var.V);
        } else if (i == kb8Var.h) {
            wa8Var.a(nd6.M0(2131750779, null), 0, kb8Var.M);
        } else if (i == kb8Var.n) {
            wa8Var.a(nd6.M0(2131744989, null), 0, kb8Var.N);
        }
    }

    private final void J(xa9 xa9Var, int i) {
        boolean Q0;
        sb8 sb8Var = (sb8) this.e;
        bq6 bq6Var = sb8Var.K;
        ArrayList arrayList = sb8Var.n;
        ArrayList arrayList2 = sb8Var.c;
        HashMap hashMap = sb8Var.b;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            ma8 ma8Var = (ma8) view;
            ma8Var.setItemSize(sb8Var.S);
            df0 imageView = ma8Var.getImageView();
            ma8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (bq6Var != null) {
                lq6 lq6Var = (lq6) bq6Var.e.get(i);
                ma8Var.d(lq6Var, arrayList2.size() > 1, true, false, false);
                int i3 = lq6Var.C;
                ma8Var.b(sb8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(lq6Var.I);
            } else {
                pq6 pq6Var = (pq6) sb8Var.f.get(i);
                ma8Var.e(pq6Var);
                ma8Var.getVideoInfoContainer().setVisibility(4);
                ma8Var.b(sb8Var.e ? arrayList2.indexOf(pq6Var.B) : -1, hashMap.containsKey(pq6Var.B), false);
                Q0 = PhotoViewer.Q0(pq6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            ma8Var.getCheckBox().setVisibility((sb8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = sb8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            lq6 lq6Var2 = (lq6) bq6Var.e.get(i);
            tha thaVar = (tha) view;
            thaVar.setPhotoEntry(lq6Var2);
            thaVar.b(hashMap.containsKey(Integer.valueOf(lq6Var2.C)), false);
            thaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            tnb tnbVar = (tnb) view;
            if (i < arrayList.size()) {
                tnbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                tnbVar.o(R.drawable.msg_clear_recent, nd6.M0(2131752000, null), false);
            }
        }
    }

    private final void K(xa9 xa9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        xb8 xb8Var = (xb8) xa9Var.a;
        int L = hm.L(85.0f);
        int L2 = i != 0 ? hm.L(6.0f) : 0;
        xb8Var.f = L;
        vh2 vh2Var = xb8Var.c;
        df0 df0Var = xb8Var.a;
        wb8 wb8Var = xb8Var.e;
        xb8Var.h = L2;
        ((FrameLayout.LayoutParams) xb8Var.b.getLayoutParams()).rightMargin = L2;
        ((FrameLayout.LayoutParams) df0Var.getLayoutParams()).rightMargin = L2;
        ((FrameLayout.LayoutParams) wb8Var.getLayoutParams()).rightMargin = L2;
        df0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof lq6)) {
            if (obj instanceof pq6) {
                pq6 pq6Var = (pq6) obj;
                xb8Var.setTag(pq6Var);
                xb8Var.setImage(pq6Var);
                wb8Var.setVisibility(4);
                vh2Var.a.f(-1, true, false);
                vh2Var.setVisibility(0);
                return;
            }
            return;
        }
        lq6 lq6Var = (lq6) obj;
        int i2 = lq6Var.C;
        xb8Var.setTag(lq6Var);
        wb8Var.setVisibility(4);
        String str = lq6Var.c;
        if (str != null) {
            df0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (lq6Var.I != null) {
            df0Var.s(lq6Var.J, lq6Var.K, true);
            if (!lq6Var.b || lq6Var.d()) {
                StringBuilder m = mk9.m(i2, "thumb://", ":");
                m.append(lq6Var.I);
                df0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                wb8Var.setVisibility(0);
                xb8Var.d.setText(hm.g0(lq6Var.E, false, false));
                df0Var.p("vthumb://" + i2 + ":" + lq6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            df0Var.setImageResource(R.drawable.nophotos);
        }
        vh2Var.a.f(-1, true, false);
        vh2Var.setVisibility(0);
    }

    private final void L(xa9 xa9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        switch (i4) {
            case 1:
                rpb rpbVar = (rpb) view;
                asb.X(rpbVar.getTextView(), brb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    rpbVar.b(nd6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    asb.X(rpbVar.getTextView(), brb.p7, null);
                    rpbVar.b(nd6.M0(2131751513, null), false);
                    break;
                }
                break;
            case 2:
                fh5 fh5Var = (fh5) view;
                if (i == proxyListActivity.h) {
                    fh5Var.setText(nd6.M0(2131746300, null));
                    break;
                }
                break;
            case 3:
                xnb xnbVar = (xnb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    xnbVar.f(nd6.M0(2131743406, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    xnbVar.f(nd6.M0(2131743408, null), rha.W0, true);
                    break;
                }
                break;
            case 4:
                job jobVar = (job) view;
                if (i == proxyListActivity.y) {
                    jobVar.setText(nd6.M0(2131746298, null));
                    break;
                }
                break;
            case 5:
                wz8 wz8Var = (wz8) view;
                qha qhaVar = (qha) arrayList2.get(i - proxyListActivity.n);
                wz8Var.setProxy(qhaVar);
                wz8Var.setChecked(rha.x1 == qhaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                wz8Var.h = contains;
                wz8Var.f.a(contains, false);
                wz8Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    upa upaVar = (upa) view;
                    ArrayList arrayList3 = new ArrayList(xz8.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = nd6.a0(null, null, 2131746297, arrayList3.get(i5));
                    }
                    upaVar.setCallback(new vr8((byte) 5));
                    upaVar.b(rha.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(xa9 xa9Var, int i) {
        TextView textView;
        yma ymaVar = (yma) this.e;
        int i2 = xa9Var.f;
        if (i2 == 0) {
            ((vma) xa9Var.a).setDialog(yma.E0(i - 1));
        } else {
            if (i2 != 1 || (textView = ymaVar.o1) == null) {
                return;
            }
            textView.setText(nd6.a0("SharingLiveLocationTitle", null, 2131745088, nd6.G(hf6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(xa9 xa9Var, int i) {
        zhb zhbVar = (zhb) xa9Var.a;
        aib aibVar = (aib) this.d;
        ArrayList arrayList = aibVar.x;
        String str = arrayList == null ? null : ((eu6) arrayList.get(i)).a;
        int direction = aibVar.getDirection();
        int i2 = zhb.h;
        zhbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            zhbVar.setImageDrawable(uw3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = zhbVar.b;
                if (!(drawable instanceof wm) || ((wm) drawable).h() != parseLong) {
                    zhbVar.setImageDrawable(wm.m(aec.t0, parseLong, null, zhbVar.f.d()));
                }
            } catch (Exception unused) {
                zhbVar.setImageDrawable(null);
            }
        }
        if (zhbVar.d != direction) {
            zhbVar.d = direction;
            zhbVar.requestLayout();
        }
    }

    private final void O(xa9 xa9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (xa9Var.f == 0) {
            xg3 xg3Var = (xg3) xa9Var.a;
            xg3Var.t2 = i != arrayList.size() - 1;
            xg3Var.setDialog((sg3) arrayList.get(i));
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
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
                int b2 = xa9Var.b();
                if (b2 != 1) {
                    i = ((e) ((cs9) obj)).currentAccount;
                    if (!MediaController.v0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = xa9Var.b();
                d82 d82Var = (d82) obj;
                if (b3 == d82Var.v0 || b3 == d82Var.H0 || b3 == d82Var.C0 || b3 == d82Var.G0 || b3 == d82Var.D0 || b3 == d82Var.I0 || b3 == d82Var.E0 || b3 == d82Var.F0 || b3 == d82Var.J0 || b3 == d82Var.K0 || b3 == d82Var.O0.b || b3 == d82Var.N0.b || b3 == d82Var.M0) {
                    break;
                }
                break;
            case 2:
                int b4 = xa9Var.b();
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
                int b5 = xa9Var.b();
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
                if (um8.G(3)[xa9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = xa9Var.b();
                uj6 uj6Var = (uj6) obj;
                if (b6 == uj6Var.c || b6 == uj6Var.d || b6 == uj6Var.e || b6 == uj6Var.f || b6 == uj6Var.h || b6 == uj6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = xa9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = xa9Var.b();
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
                sb8 sb8Var = (sb8) obj;
                if (sb8Var.K == null) {
                    if (TextUtils.isEmpty(sb8Var.w)) {
                        if (xa9Var.f != 3) {
                        }
                    } else if (xa9Var.b() >= sb8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = xa9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (xa9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (xa9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        eoa eoaVar;
        eoa eoaVar2;
        eoa eoaVar3;
        eoa eoaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        eoaVar = ((e) proxyListActivity).simpleActionBar;
        boolean z = eoaVar.z();
        if (size <= 0) {
            if (z) {
                eoaVar2 = ((e) proxyListActivity).simpleActionBar;
                eoaVar2.y();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        eoaVar3 = ((e) proxyListActivity).simpleActionBar;
        eoaVar3.I(size, z);
        if (z) {
            return;
        }
        eoaVar4 = ((e) proxyListActivity).simpleActionBar;
        eoaVar4.M();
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
        qha qhaVar = (qha) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(qhaVar)) {
            arrayList.remove(qhaVar);
        } else {
            arrayList.add(qhaVar);
        }
        h(i, 1);
        E();
    }

    @Override // aa9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((d82) obj).R0;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((kh4) obj).h.size();
            case 5:
                int size = ((gi4) obj).u1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((pm4) obj).F.size();
            case 7:
                return ((uj6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((fa8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((kb8) obj).G;
            case 12:
                sb8 sb8Var = (sb8) obj;
                ArrayList arrayList = sb8Var.n;
                ArrayList arrayList2 = sb8Var.f;
                bq6 bq6Var = sb8Var.K;
                if (bq6Var != null) {
                    return bq6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!sb8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(sb8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                of8 of8Var = photoViewer.d;
                if (of8Var == null || of8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return hf6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((aib) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((wlc) obj).h.size();
        }
    }

    @Override // aa9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((kh4) obj).m0.get(i);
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
                return ((qha) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((aib) this.d).x == null) {
                    return 0L;
                }
                return ((eu6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((tlc) ((wlc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // aa9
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
                d82 d82Var = (d82) obj;
                if (i == d82Var.C0 || i == d82Var.G0 || i == d82Var.H0 || i == d82Var.D0 || i == d82Var.E0 || i == d82Var.F0 || i == d82Var.I0 || i == d82Var.N0.b || i == d82Var.O0.b) {
                    return 10;
                }
                if (i == d82Var.m0 || i == d82Var.t0 || i == d82Var.x0 || i == d82Var.p0) {
                    return 0;
                }
                if (i == d82Var.s0) {
                    return 1;
                }
                if (i == d82Var.w0 || i == d82Var.y0 || i == d82Var.r0 || i == d82Var.L0) {
                    return 2;
                }
                if (i == d82Var.v0 || i == d82Var.J0 || i == d82Var.M0) {
                    return 3;
                }
                if (i == d82Var.n0) {
                    return 4;
                }
                if (i == d82Var.o0) {
                    return 11;
                }
                if (i == d82Var.q0) {
                    return 7;
                }
                if (i == d82Var.z0 || i == d82Var.A0 || i == d82Var.K0) {
                    return 6;
                }
                if (i == d82Var.B0) {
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
                return um8.F(((hm4) ((pm4) obj).F.get(i)).b);
            case 7:
                uj6 uj6Var = (uj6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == uj6Var.c || i == uj6Var.d || i == uj6Var.e || i == uj6Var.f || i == uj6Var.h) {
                    return 1;
                }
                if (i == uj6Var.n) {
                    return 2;
                }
                return i == uj6Var.r ? 3 : 4;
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
                kb8 kb8Var = (kb8) obj;
                return (i == kb8Var.E || i == kb8Var.F) ? 1 : 0;
            case 12:
                sb8 sb8Var = (sb8) obj;
                ArrayList arrayList = sb8Var.f;
                if (sb8Var.Z) {
                    return 2;
                }
                if (sb8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != sb8Var.n.size() ? 3 : 4;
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
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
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
        rr3 o;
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
        rr3 o2;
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
        tnb tnbVar;
        int i33;
        vlc vlcVar;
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
                i2 = ((e) ((cs9) obj2)).currentAccount;
                boolean v0 = MediaController.v0(i2);
                int i36 = xa9Var.f;
                View view = xa9Var.a;
                if (i36 == 0) {
                    ((fh5) view).setText(nd6.M0(2131753885, null));
                    break;
                } else if (i36 == 1) {
                    ((xnb) view).f(nd6.M0(2131753879, null), v0, false);
                    break;
                } else if (i36 == 2) {
                    rpb rpbVar = (rpb) view;
                    rpbVar.setEnabled(v0);
                    rpbVar.c(nd6.M0(2131753883, null), nd6.M0(((e40) zkd.c.a()) == e40.b ? 2131753881 : 2131753882, null), false, false);
                    break;
                } else {
                    ((job) view).setText(nd6.M0(2131753884, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                d82 d82Var = (d82) obj2;
                boolean z8 = d82Var.f0;
                egc egcVar = d82Var.N0;
                egc egcVar2 = d82Var.O0;
                wqb wqbVar = d82Var.a;
                boolean z9 = d82Var.n;
                int i37 = xa9Var.f;
                View view2 = xa9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        jk8 jk8Var = (jk8) view2;
                                        jk8Var.setDivider(false);
                                        if (i == d82Var.C0) {
                                            jk8Var.a(nd6.M0(2131746819, null), nd6.M0(2131746818, null), in5.c, R.drawable.filled_poll_view_24, !d82Var.b0);
                                        } else {
                                            if (i == d82Var.G0) {
                                                jk8Var.a(nd6.M0(2131746844, null), nd6.M0(2131746843, null), in5.f, R.drawable.filled_poll_multiple_24, d82Var.c0);
                                            } else if (i == d82Var.E0) {
                                                jk8Var.a(nd6.M0(2131746842, null), nd6.M0(2131746841, null), in5.w, R.drawable.filled_poll_revote_24, d82Var.S);
                                            } else if (i == d82Var.D0) {
                                                jk8Var.a(nd6.M0(2131746846, null), nd6.M0(2131746845, null), in5.s, R.drawable.filled_poll_add_24, d82Var.U);
                                            } else if (i == d82Var.F0) {
                                                jk8Var.a(nd6.M0(2131746817, null), nd6.M0(2131746816, null), in5.h, R.drawable.filled_poll_shuffle_24, d82Var.T);
                                            } else if (i == d82Var.H0) {
                                                jk8Var.a(nd6.M0(2131746821, null), nd6.M0(2131746820, null), in5.n, R.drawable.filled_poll_correct_24, d82Var.d0);
                                            } else if (i == egcVar2.b) {
                                                jk8Var.a(nd6.M0(2131746832, null), nd6.M0(2131746831, null), in5.e, R.drawable.filled_location, egcVar2.a);
                                            } else if (i == egcVar.b) {
                                                jk8Var.a(nd6.M0(2131746824, null), nd6.M0(2131746823, null), in5.d, R.drawable.msg_folders_groups, egcVar.a);
                                            } else if (i == d82Var.I0) {
                                                jk8Var.a(nd6.M0(2131746830, null), nd6.M0(2131746829, null), in5.r, R.drawable.filled_poll_deadline_24, (d82Var.V == 0 && d82Var.W == 0) ? false : true);
                                                jk8Var = jk8Var;
                                                jk8Var.setDivider((d82Var.V == 0 && d82Var.W == 0) ? false : true);
                                            }
                                            jk8Var = jk8Var;
                                        }
                                        if (i == d82Var.H0) {
                                            jk8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == d82Var.D0) {
                                            Switch checkBox = jk8Var.getCheckBox();
                                            if (!d82Var.d0 && !d82Var.b0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            jk8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                tnb tnbVar2 = (tnb) view2;
                                if (i == d82Var.M0) {
                                    String M04 = nd6.M0(2131746840, null);
                                    ArrayList arrayList = d82Var.Q0;
                                    if (arrayList.isEmpty()) {
                                        G = nd6.M0(2131745507, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = nd6.i0(2131750449, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = nd6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    tnbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == d82Var.J0) {
                                    d82Var.T(tnbVar2, false);
                                    break;
                                } else {
                                    tnbVar2.g(-1, brb.Zl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int v02 = brb.v0(brb.N6, wqbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(v02, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.k7, wqbVar), mode));
                                    d82Var.o1 = drawable;
                                    d82Var.p1 = drawable2;
                                    tnbVar2.p(nd6.M0(z9 ? 2131743689 : 2131754464, null), new go2(drawable, drawable2), false);
                                    tnbVar2.x = 20;
                                    tnbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            job jobVar = (job) view2;
                            jobVar.setFixedSize(0);
                            new go2(new ColorDrawable(brb.v0(brb.a7, wqbVar)), brb.W0(context, R.drawable.greydivider_bottom, brb.b7)).x = true;
                            if (i == d82Var.r0) {
                                jobVar.setText(nd6.M0(2131754465, null));
                                break;
                            } else if (i == d82Var.y0) {
                                jobVar.setFixedSize(12);
                                jobVar.setText(null);
                                break;
                            } else {
                                int i38 = d82Var.K - d82Var.N;
                                if (i38 <= 0) {
                                    jobVar.setText(nd6.M0(z9 ? 2131743729 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    jobVar.setText(nd6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == d82Var.L0) {
                                    jobVar.setText(nd6.M0(2131746833, null));
                                    break;
                                } else {
                                    jobVar.setText(nd6.a0(null, null, 2131754463, nd6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        xnb xnbVar = (xnb) view2;
                        if (i == d82Var.z0) {
                            xnbVar.f(nd6.M0(2131743714, null), d82Var.g0, d82Var.A0 != -1);
                            xnbVar.e(null, true);
                            break;
                        } else if (i == d82Var.A0) {
                            xnbVar.f(nd6.M0(2131743713, null), d82Var.h0, false);
                            xnbVar.e(null, true);
                            break;
                        } else if (i == d82Var.K0) {
                            xnbVar.f(nd6.M0(2131746834, null), d82Var.a0, false);
                            xnbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    fh5 fh5Var = (fh5) view2;
                    if (i == d82Var.m0) {
                        fh5Var.getTextView().setGravity(19);
                        fh5Var.setText(nd6.M0(z9 ? 2131743675 : 2131746860, null));
                        break;
                    } else if (i == d82Var.p0) {
                        fh5Var.getTextView().setGravity(19);
                        fh5Var.setText(nd6.M0(2131754466, null));
                        break;
                    } else {
                        fh5Var.getTextView().setGravity((nd6.a0 ? 5 : 3) | 16);
                        if (i == d82Var.t0) {
                            if (z8) {
                                fh5Var.setText(nd6.M0(2131746142, null));
                                break;
                            } else {
                                fh5Var.setText(nd6.M0(z9 ? 2131743693 : 2131754207, null));
                                break;
                            }
                        } else if (i == d82Var.x0) {
                            fh5Var.setText(nd6.M0(2131745191, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                rr3 rr3Var = dataAutoDownloadActivity.H;
                int i40 = xa9Var.f;
                View view3 = xa9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    job jobVar2 = (job) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        jobVar2.setText(nd6.M0(2131753804, null));
                                        jobVar2.setFixedSize(0);
                                        jobVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                jobVar2.setText(nd6.M0(2131753784, null));
                                            } else if (i39 == 1) {
                                                jobVar2.setText(nd6.M0(2131753779, null));
                                            } else if (i39 == 2) {
                                                jobVar2.setText(nd6.M0(2131753782, null));
                                            }
                                            jobVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            jobVar2.setText(null);
                                            jobVar2.setFixedSize(12);
                                            jobVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                zq7 zq7Var = (zq7) view3;
                                zq7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = nd6.M0(2131753778, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = nd6.M0(2131753767, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = nd6.M0(2131753770, null);
                                            zq7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = nd6.M0(2131753799, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = sr3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = sr3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = sr3.q(i8).o();
                                }
                                long j = o.b[sr3.x(i7)];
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
                                                    sb.append(nd6.M0(2131753802, null));
                                                } else if (i41 == 1) {
                                                    sb.append(nd6.M0(2131753775, null));
                                                } else if (i41 == 2) {
                                                    sb.append(nd6.M0(2131753796, null));
                                                } else if (i41 == 3) {
                                                    sb.append(nd6.M0(2131753803, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(nd6.M0(2131753787, null));
                                            } else {
                                                sb.append(nd6.a0("AutoDownloadUpToOnAllChats", null, 2131753768, hm.i0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(nd6.M0(2131753789, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(nd6.a0("AutoDownloadOnFor", null, 2131753786, sb.toString())) : new StringBuilder(nd6.a0("AutoDownloadOnUpToFor", null, 2131753781, hm.i0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(nd6.a0("AutoDownloadOn", null, 2131753788, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(nd6.a0("AutoDownloadOff", null, 2131753789, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    zq7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                zq7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.r0((upa) view3);
                            break;
                        }
                    } else {
                        fh5 fh5Var2 = (fh5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            fh5Var2.setText(nd6.M0(2131753800, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            fh5Var2.setText(nd6.M0(2131753769, null));
                            break;
                        }
                    }
                } else {
                    xnb xnbVar2 = (xnb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        xnbVar2.setDrawCheckRipple(true);
                        xnbVar2.f(nd6.M0(2131753791, null), rr3Var.g, false);
                        xnbVar2.setTag(Integer.valueOf(rr3Var.g ? brb.f6 : brb.e6));
                        asb.h(rr3Var.g ? brb.f6 : brb.e6, null, xnbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = xa9Var.f;
                View view4 = xa9Var.a;
                switch (i42) {
                    case 1:
                        rpb rpbVar2 = (rpb) view4;
                        rpbVar2.setCanDisable(false);
                        asb.X(rpbVar2.getTextView(), brb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            rpbVar2.setIcon(0);
                            int i43 = ye7.f1().getInt("VoipDataSaving", aoc.c());
                            rpbVar2.c(nd6.M0(2131742849, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : nd6.M0(2131743416, null) : nd6.M0(2131743419, null) : nd6.M0(2131743417, null) : nd6.M0(2131743418, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                rpbVar2.setIcon(0);
                                rpbVar2.b(nd6.M0(2131746296, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    rpbVar2.setIcon(0);
                                    rpbVar2.setCanDisable(true);
                                    asb.X(rpbVar2.getTextView(), brb.p7, null);
                                    rpbVar2.b(nd6.M0(2131745806, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        rpbVar2.setIcon(0);
                                        rpbVar2.b(nd6.M0(2131746538, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        fh5 fh5Var3 = (fh5) view4;
                        if (i == dataSettingsActivity.d) {
                            fh5Var3.setText(nd6.M0(2131753728, null));
                            break;
                        } else if (i == 0) {
                            fh5Var3.setText(nd6.M0(2131751609, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            fh5Var3.setText(nd6.M0(2131752545, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            fh5Var3.setText(nd6.M0(2131746306, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            fh5Var3.setText(nd6.M0(2131744059, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            fh5Var3.setText(nd6.M0(2131753725, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            fh5Var3.setText(nd6.M0(2131745614, null));
                            break;
                        }
                        break;
                    case 3:
                        xnb xnbVar3 = (xnb) view4;
                        if (i == dataSettingsActivity.E) {
                            xnbVar3.f(nd6.M0(2131751077, null), rha.x0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                xnbVar3.f("(beta only) Show MKV as Video", rha.z0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                xnbVar3.f("(beta only) Stream All Videos", rha.y0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = nd6.M0(2131753726, null);
                                boolean z11 = rha.a;
                                xnbVar3.f(M05, ga6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = nd6.M0(2131753724, null);
                                boolean z12 = rha.a;
                                xnbVar3.f(M06, ga6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        job jobVar3 = (job) view4;
                        if (i == dataSettingsActivity.I) {
                            jobVar3.setText(nd6.M0(2131751091, null));
                            break;
                        }
                        break;
                    case 5:
                        zq7 zq7Var2 = (zq7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = nd6.M0(2131745615, null);
                            dw9 dw9Var = o1f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = dw9Var.c(i32);
                            a = o1f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = nd6.M0(2131745622, null);
                                dw9 dw9Var2 = o1f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = dw9Var2.c(i31);
                                a = o1f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = nd6.M0(2131745624, null);
                                    dw9 dw9Var3 = o1f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = dw9Var3.c(i30);
                                    z3 = o1f.c.a();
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
                                                    sb2.append(nd6.M0(2131747896, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(nd6.M0(2131753777, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(nd6.M0(2131753766, null));
                                                        sb2.append(String.format(" (%1$s)", hm.i0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(nd6.M0(2131753798, null));
                                                        sb2.append(String.format(" (%1$s)", hm.i0(jArr[sr3.x(8)], true, false)));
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
                                    zq7Var2.setAnimationsEnabled(true);
                                    zq7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = nd6.M0(2131742483, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = sr3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = sr3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = nd6.M0(2131742485, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = sr3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = sr3.q(i27).p();
                                    } else {
                                        M02 = nd6.M0(2131742484, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = sr3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = sr3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        zq7Var2.setAnimationsEnabled(true);
                                        zq7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    zq7Var2.setAnimationsEnabled(true);
                                    zq7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        zq7Var2.setAnimationsEnabled(true);
                        zq7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        tnb tnbVar3 = (tnb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                tnbVar3.r(nd6.M0(2131744441, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                tnbVar = tnbVar3;
                                tnbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                tnbVar = tnbVar3;
                                String M07 = nd6.M0(2131744441, null);
                                long j2 = dataSettingsActivity.Y;
                                tnbVar.r(M07, j2 <= 0 ? "" : hm.i0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                tnbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            tnbVar = tnbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                u4b c4 = u4b.c(i33);
                                tnbVar.r(nd6.M0(2131748020, null), hm.i0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(rha.e0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(rha.e0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    tnbVar.r(nd6.M0(2131744445, null), nd6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748910 : 2131745536, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                tnbVar = tnbVar;
                            }
                        }
                        tnbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                ih4 ih4Var = (ih4) xa9Var.a;
                int id = ih4Var.b != null ? ih4Var.getId() : -1;
                gh4 gh4Var = (gh4) ((kh4) obj2).h.get(i);
                ih4Var.b = gh4Var;
                ih4Var.e = i;
                ih4Var.setContentDescription(gh4Var.b);
                ih4Var.requestLayout();
                boolean z18 = ih4Var.n;
                gh4 gh4Var2 = ih4Var.b;
                if (z18 != (gh4Var2 != null && gh4Var2.g)) {
                    hn.release(ih4Var, ih4Var.r);
                    hn.release(ih4Var, ih4Var.P);
                    hn.release(ih4Var, ih4Var.R);
                    hn.release(ih4Var, ih4Var.T);
                    if (ih4Var.m0) {
                        ih4Var.r = hn.update(ih4Var.b.g ? 26 : 0, ih4Var, ih4Var.r, ih4Var.s);
                        ih4Var.P = hn.update(ih4Var.b.g ? 26 : 0, ih4Var, ih4Var.P, ih4Var.Q);
                        ih4Var.R = hn.update(ih4Var.b.g ? 26 : 0, ih4Var, ih4Var.R, ih4Var.S);
                        ih4Var.T = hn.update(ih4Var.b.g ? 26 : 0, ih4Var, ih4Var.T, ih4Var.U);
                    }
                    ih4Var.n = ih4Var.b.g;
                }
                if (id != ih4Var.getId()) {
                    ih4Var.l0 = ih4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                gy0 gy0Var = (gy0) xa9Var.a;
                gi4 gi4Var = (gi4) obj2;
                ArrayList arrayList2 = gi4Var.v1;
                ArrayList arrayList3 = gi4Var.u1;
                if (i < arrayList3.size()) {
                    asb.s(gy0Var.getImageView(), brb.J5, null, PorterDuff.Mode.MULTIPLY);
                    ee7 ee7Var = (ee7) arrayList3.get(i);
                    asb.X(gy0Var.getTextView(), brb.j5, null);
                    int i46 = ee7Var.g;
                    int i47 = ye7.u5;
                    int i48 = i46 & 31;
                    gy0Var.a(s67.A5(uw3.m(ee7Var.b, gy0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), ee7Var.c, gy0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new to4(gi4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, ee7Var.m), false);
                    gy0Var.getTextView().setEmojiColor(brb.v0(brb.Fi, gi4Var.J0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!ee7Var.a(k5.a(gi4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    gy0Var.setChecked(z7);
                    break;
                } else {
                    gy0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = gy0Var.getImageView();
                    int i50 = brb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    asb.x(imageView, drawable3, i50, null, mode2);
                    asb.x(gy0Var.getImageView(), drawable4, brb.k7, null, mode2);
                    go2 go2Var = new go2(drawable3, drawable4);
                    asb.X(gy0Var.getTextView(), brb.q6, null);
                    gy0Var.a(nd6.M0(2131751649, null), 0, go2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = xa9Var.a;
                hm4 hm4Var = (hm4) ((pm4) obj2).F.get(i);
                int i51 = hm4Var.b;
                so soVar = hm4Var.f;
                String str2 = hm4Var.a;
                int F = um8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            om4 om4Var = (om4) view5;
                            om4Var.f = str2.toString();
                            om4Var.d = ((Float) soVar.get(null)).floatValue();
                            om4Var.b = hm4Var.d;
                            om4Var.c = hm4Var.e;
                            om4Var.e = soVar;
                            om4Var.invalidate();
                            break;
                        }
                    } else {
                        fh5 fh5Var4 = (fh5) view5;
                        fh5Var4.setTextColor(brb.w0(null, brb.L6, false));
                        fh5Var4.setText(str2);
                        break;
                    }
                } else {
                    be beVar = (be) view5;
                    beVar.setTextColor(brb.w0(null, brb.j5, false));
                    beVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                uj6 uj6Var = (uj6) obj2;
                int i52 = xa9Var.f;
                View view6 = xa9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                job jobVar4 = (job) view6;
                                if (i == uj6Var.s) {
                                    jobVar4.setText(nd6.M0(2131748464, null));
                                    break;
                                }
                            }
                        } else {
                            rpb rpbVar3 = (rpb) view6;
                            if (i == uj6Var.r) {
                                asb.X(rpbVar3.getTextView(), brb.p7, null);
                                rpbVar3.b(nd6.M0(2131748463, null), false);
                                break;
                            }
                        }
                    } else {
                        eob eobVar = (eob) view6;
                        if (i == uj6Var.c) {
                            eobVar.b(R.drawable.msg_contact_add, nd6.M0(2131754461, null), nd6.M0(2131754460, null), true);
                            break;
                        } else if (i == uj6Var.d) {
                            eobVar.b(R.drawable.msg_permissions, nd6.M0(2131745217, null), nd6.M0(2131745216, null), true);
                            break;
                        } else if (i == uj6Var.e) {
                            eobVar.b(R.drawable.msg_clearcache, nd6.M0(2131752031, null), nd6.M0(2131752027, null), true);
                            break;
                        } else if (i == uj6Var.f) {
                            eobVar.b(R.drawable.msg_newphone, nd6.M0(2131752486, null), nd6.M0(2131752485, null), true);
                            break;
                        } else if (i == uj6Var.h) {
                            eobVar.b(R.drawable.msg_help, nd6.M0(2131751716, null), nd6.M0(2131751715, null), false);
                            break;
                        }
                    }
                } else {
                    fh5 fh5Var5 = (fh5) view6;
                    if (i == 0) {
                        fh5Var5.setText(nd6.M0(2131754231, null));
                        break;
                    }
                }
                break;
            case 8:
                G(xa9Var, i);
                break;
            case 9:
                H(xa9Var, i);
                break;
            case 10:
                vb8 vb8Var = (vb8) xa9Var.a;
                fa8 fa8Var = (fa8) obj2;
                vb8Var.setAlbumsCount(fa8Var.n);
                while (true) {
                    byte b2 = fa8Var.n;
                    if (i34 >= b2) {
                        vb8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < fa8Var.d.size()) {
                            vb8Var.a(i34, (bq6) fa8Var.d.get(i53));
                        } else {
                            vb8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(xa9Var, i);
                break;
            case 12:
                J(xa9Var, i);
                break;
            case 13:
                K(xa9Var, i);
                break;
            case 14:
                L(xa9Var, i);
                break;
            case 15:
                M(xa9Var, i);
                break;
            case 16:
                N(xa9Var, i);
                break;
            case 17:
                O(xa9Var, i);
                break;
            default:
                ulc ulcVar = (ulc) xa9Var.a;
                wlc wlcVar = (wlc) obj2;
                tlc tlcVar = (tlc) wlcVar.h.get(i);
                ulcVar.a = tlcVar;
                ulcVar.setContentDescription(tlcVar.b);
                ulcVar.setAlpha(1.0f);
                ulcVar.requestLayout();
                if (wlcVar.n0 && (vlcVar = wlcVar.E) != null && vlcVar.z(i)) {
                    z5 = true;
                }
                ulcVar.setReordering(z5);
                break;
        }
    }

    @Override // aa9
    public final void w(xa9 xa9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = xa9Var.f;
                View view = xa9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    wz8 wz8Var = (wz8) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != wz8Var.h) {
                        wz8Var.h = contains;
                        wz8Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        wz8Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (xa9Var.f != 3 || !list.contains(0)) {
                    t(xa9Var, i);
                    break;
                } else {
                    xnb xnbVar = (xnb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            xnbVar.setChecked(rha.W0);
                            break;
                        }
                    } else {
                        xnbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(xa9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [x72] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        View fh5Var;
        View view;
        FrameLayout frameLayout2;
        View view2;
        View fh5Var2;
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        wqb wqbVar4;
        wqb wqbVar5;
        View xnbVar;
        ua8 ua8Var;
        ViewGroup viewGroup2;
        View kfaVar;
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
                    frameLayout = new fh5(context);
                } else if (i == 1) {
                    frameLayout = new xnb(context);
                } else if (i == 2) {
                    rpb rpbVar = new rpb(context);
                    rpbVar.setCanDisable(true);
                    frameLayout = rpbVar;
                } else {
                    frameLayout = new job(context);
                }
                frameLayout.setLayoutParams(new ja9(-1, -2));
                return new e99(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                d82 d82Var = (d82) obj;
                boolean z = d82Var.n;
                wqb wqbVar6 = d82Var.a;
                switch (i) {
                    case 0:
                        fh5Var = new fh5((Context) obj2, brb.L6, 21, 15, false, d82Var.a);
                        break;
                    case 1:
                        View kfaVar2 = new kfa(context2, (mk9) null);
                        new go2(new ColorDrawable(brb.v0(brb.a7, wqbVar6)), brb.W0(context2, R.drawable.greydivider, brb.b7)).x = true;
                        fh5Var = kfaVar2;
                        break;
                    case 2:
                        fh5Var = new job(context2, wqbVar6);
                        break;
                    case 3:
                        fh5Var = new tnb(context2, wqbVar6);
                        break;
                    case 4:
                    case 11:
                        y72 y72Var = new y72(this, (Context) obj2, d82Var.J ? 1 : 0, d82Var.a, i);
                        if (i == 11 && !z) {
                            y72Var.setTextRight(98);
                            kj8 b6 = y72Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b6.setOnClickListener(new View.OnClickListener(this) { // from class: x72
                                public final /* synthetic */ s30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b7 = z2;
                                    s30 s30Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((d82) s30Var.e).e0(-2);
                                            break;
                                        case 1:
                                            ((d82) s30Var.e).e0(-3);
                                            break;
                                        default:
                                            ((d82) s30Var.e).W(view3, (lk8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        y72Var.e();
                        y72Var.setIconsColor(brb.o7);
                        y72Var.c(new z72(this, y72Var, i));
                        fh5Var = y72Var;
                        break;
                    case 5:
                    default:
                        b82 b82Var = new b82(this, (Context) obj2, d82Var.J ? 1 : 0, new View.OnClickListener(this) { // from class: x72
                            public final /* synthetic */ s30 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b7 = b4;
                                s30 s30Var = this.b;
                                switch (b7) {
                                    case 0:
                                        ((d82) s30Var.e).e0(-2);
                                        break;
                                    case 1:
                                        ((d82) s30Var.e).e0(-3);
                                        break;
                                    default:
                                        ((d82) s30Var.e).W(view3, (lk8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, d82Var.a);
                        if (!z) {
                            b82Var.setTextRight(op7.V1);
                            b82Var.b().setOnClickListener(new tc1((Object) this, (Object) b82Var, (byte) 12));
                        }
                        int i2 = brb.o7;
                        b82Var.setIconsColor(i2);
                        vh2 vh2Var = b82Var.r;
                        if (vh2Var != null) {
                            vh2Var.getCheckBoxBase().i(hm.L(6.0f));
                            CheckBoxBase checkBoxBase = vh2Var.getCheckBoxBase();
                            float f = b82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        b82Var.getCheckBox().b(-1, i2, brb.k7);
                        b82Var.c(new qz(this, b82Var, b4));
                        b82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = b82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new ig(this, b82Var, b4));
                        textView.setOnKeyListener(new w6(b82Var, b4));
                        fh5Var = b82Var;
                        break;
                    case 6:
                        fh5Var = new xnb(context2, wqbVar6);
                        break;
                    case 7:
                        a82 a82Var = new a82(this, context2, d82Var.J ? 1 : 0);
                        a82Var.e();
                        if (!z) {
                            a82Var.setTextRight(98);
                            a82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: x72
                                public final /* synthetic */ s30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b7 = b5;
                                    s30 s30Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((d82) s30Var.e).e0(-2);
                                            break;
                                        case 1:
                                            ((d82) s30Var.e).e0(-3);
                                            break;
                                        default:
                                            ((d82) s30Var.e).W(view3, (lk8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        a82Var.setIconsColor(brb.o7);
                        a82Var.c(new qz(this, a82Var, b5));
                        fh5Var = a82Var;
                        break;
                    case 8:
                        View w72Var = new w72(context2, false ? 1 : 0);
                        w72Var.setTag(-33024);
                        fh5Var = w72Var;
                        break;
                    case 9:
                        View tbVar = new tb(b2, context2, this);
                        tbVar.setTag(-33024);
                        fh5Var = tbVar;
                        break;
                    case 10:
                        jk8 jk8Var = new jk8(context2, wqbVar6);
                        jk8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        fh5Var = jk8Var;
                        break;
                }
                return ow6.h(fh5Var, fh5Var, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    xnb xnbVar2 = new xnb(context3);
                    xnbVar2.d(brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
                    xnbVar2.setTypeface(hm.o());
                    xnbVar2.setHeight(56);
                    view = xnbVar2;
                } else if (i == 1) {
                    view = new kfa(context3, (mk9) null);
                } else if (i == 2) {
                    view = new fh5(context3);
                } else if (i != 3) {
                    view = i != 4 ? new job(context3) : new zq7(context3);
                } else {
                    upa upaVar = new upa(context3, null);
                    upaVar.setCallback(new uh2(this, (byte) 16));
                    view = upaVar;
                }
                return ow6.h(view, view, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View tnbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new tnb(context4) : new zq7(context4) : new job(context4) : new xnb(context4) : new fh5(context4, 22) : new rpb(context4) : new kfa(context4, (mk9) null);
                return ow6.h(tnbVar, tnbVar, -1, -2);
            case 4:
                return new e99(new ih4((kh4) obj, (Context) obj2));
            case 5:
                gy0 gy0Var = new gy0(0, null, (Activity) obj2);
                gy0Var.setBackground(null);
                gy0Var.setLayoutParams(new ja9(-1, -2));
                return new e99(gy0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = um8.F(um8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new fh5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new be(launchActivity, null);
                } else {
                    om4 om4Var = new om4(launchActivity);
                    om4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    om4Var.h = textPaint;
                    textPaint.setTextSize(hm.L(16.0f));
                    n1a n1aVar = new n1a(launchActivity);
                    om4Var.a = n1aVar;
                    n1aVar.setReportChanges(true);
                    n1aVar.setDelegate(new tk3(om4Var, b3));
                    n1aVar.setImportantForAccessibility(2);
                    om4Var.addView(n1aVar, dve.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = om4Var;
                }
                frameLayout2.setLayoutParams(new ja9(-1, -2));
                return new e99(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View fh5Var3 = new fh5(context5);
                    asb.h(brb.d6, null, fh5Var3);
                    view2 = fh5Var3;
                } else if (i == 1) {
                    eob eobVar = new eob(context5);
                    eobVar.setMultilineDetail(true);
                    asb.h(brb.d6, null, eobVar);
                    view2 = eobVar;
                } else if (i == 2) {
                    view2 = new kfa(context5, (mk9) null);
                } else if (i != 3) {
                    view2 = new job(context5);
                } else {
                    View rpbVar2 = new rpb(context5);
                    asb.h(brb.d6, null, rpbVar2);
                    view2 = rpbVar2;
                }
                return ow6.h(view2, view2, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    wqbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    fh5Var2 = new fh5(context6, wqbVar);
                } else if (i == 1) {
                    wqbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    fh5Var2 = new xnb(context6, wqbVar2);
                } else if (i == 2) {
                    fh5Var2 = new eob(context6);
                } else if (i == 3) {
                    wqbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    fh5Var2 = new zq7((Context) obj2, 21, 64, true, wqbVar3);
                } else if (i == 4) {
                    fh5Var2 = new kfa(context6, (mk9) null);
                } else if (i != 5) {
                    wqbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    fh5Var2 = new job(context6, wqbVar5);
                } else {
                    wqbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    fh5Var2 = new rpb(0, wqbVar4, context6);
                }
                return new e99(fh5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    xnbVar = new xnb(context7);
                } else if (i == 1) {
                    xnbVar = new rpb(context7);
                } else if (i == 3) {
                    xnbVar = new fh5(context7);
                } else if (i != 4) {
                    xnbVar = new job(context7);
                } else {
                    xnbVar = new b18(context7);
                    xnbVar.setTag(-33024);
                }
                return new e99(xnbVar);
            case 10:
                Context context8 = (Context) obj2;
                vb8 vb8Var = new vb8(context8);
                vb8Var.e = new Paint();
                vb8Var.b = new bq6[4];
                vb8Var.a = new tb8[4];
                for (int i3 = 0; i3 < 4; i3++) {
                    vb8Var.a[i3] = new tb8(vb8Var, context8);
                    vb8Var.addView(vb8Var.a[i3]);
                    vb8Var.a[i3].setVisibility(4);
                    vb8Var.a[i3].setTag(Integer.valueOf(i3));
                    vb8Var.a[i3].setOnClickListener(new b97(vb8Var, (byte) 16));
                }
                vb8Var.setDelegate(new ez7(this, b2));
                return new e99(vb8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    wqb wqbVar7 = ((kb8) obj).J0;
                    wa8 wa8Var = new wa8(context9);
                    byte b7 = 7;
                    wa8Var.e = new pk7(wa8Var, b7);
                    TextView textView2 = new TextView(context9);
                    wa8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    wa8Var.addView(textView2, dve.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    wa8Var.b = textView3;
                    asb.X(textView3, brb.qg, wqbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    wa8Var.addView(textView3, dve.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ya8 ya8Var = new ya8(context9);
                    Paint paint = new Paint();
                    ya8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    ya8Var.b = paint2;
                    ya8Var.c = hm.L(16.0f);
                    ya8Var.d = 0;
                    ya8Var.e = 0.0f;
                    ya8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    wa8Var.c = ya8Var;
                    wa8Var.addView(ya8Var, dve.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    wa8Var.setSeekBarDelegate(new ez7(this, b7));
                    ua8Var = wa8Var;
                } else {
                    ua8 ua8Var2 = new ua8(context9);
                    ua8Var2.setOnClickListener(new b97(this, (byte) 14));
                    ua8Var = ua8Var2;
                }
                return new e99(ua8Var);
            case 12:
                sb8 sb8Var = (sb8) obj;
                boolean z3 = sb8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    ma8 ma8Var = new ma8(context10, null);
                    ma8Var.setDelegate(new pb8(this));
                    ma8Var.getCheckFrame().setVisibility(sb8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = ma8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new ja9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, dve.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new tha(1, null, context10);
                } else if (i != 3) {
                    oq3 oq3Var = new oq3(context10, null);
                    oq3Var.setForceDarkTheme(z3);
                    viewGroup2 = oq3Var;
                } else {
                    tnb tnbVar2 = new tnb(23, context10, true);
                    tnbVar2.setLayoutParams(new ja9(-1, -2));
                    viewGroup2 = tnbVar2;
                    if (z3) {
                        asb.W(tnbVar2.a, sb8Var.w0, null);
                        asb.s(tnbVar2.e, brb.ih, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = tnbVar2;
                    }
                }
                return new e99(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                xb8 xb8Var = new xb8(context11);
                xb8Var.setWillNotDraw(false);
                df0 df0Var = new df0(context11);
                xb8Var.a = df0Var;
                df0Var.setRoundRadius(hm.L(4.0f));
                xb8Var.addView(df0Var, dve.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                xb8Var.b = frameLayout5;
                xb8Var.addView(frameLayout5, dve.e(42, 42, 53));
                wb8 wb8Var = new wb8(context11);
                xb8Var.e = wb8Var;
                wb8Var.setWillNotDraw(false);
                wb8Var.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
                xb8Var.addView(wb8Var, dve.e(-1, 16, 83));
                wb8Var.addView(te4.k(context11, R.drawable.ic_video), dve.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                xb8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                wb8Var.addView(textView4, dve.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                vh2 vh2Var2 = new vh2(24, null, context11);
                xb8Var.c = vh2Var2;
                vh2Var2.setDrawBackgroundAsArc(11);
                vh2Var2.b(brb.W9, brb.X9, brb.V9);
                xb8Var.addView(vh2Var2, dve.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                vh2Var2.setVisibility(0);
                xb8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new b97(this, (byte) 18));
                return new e99(xb8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    kfaVar = new kfa(context12, (mk9) null);
                } else if (i == 1) {
                    kfaVar = new rpb(context12);
                    asb.h(brb.d6, null, kfaVar);
                } else if (i == 2) {
                    kfaVar = new fh5(context12);
                    asb.h(brb.d6, null, kfaVar);
                } else if (i == 3) {
                    kfaVar = new xnb(context12);
                    asb.h(brb.d6, null, kfaVar);
                } else if (i == 4) {
                    kfaVar = new job(context12);
                } else if (i != 6) {
                    kfaVar = new wz8((ProxyListActivity) obj, context12);
                    asb.h(brb.d6, null, kfaVar);
                } else {
                    kfaVar = new upa(context12, null);
                    asb.h(brb.d6, null, kfaVar);
                }
                return ow6.h(kfaVar, kfaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                yma ymaVar = (yma) obj;
                if (i != 0) {
                    FrameLayout xt8Var = new xt8(context13, r8);
                    xt8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    ymaVar.o1 = textView5;
                    asb.X(textView5, brb.J5, ymaVar.J0);
                    ymaVar.o1.setTextSize(1, 14.0f);
                    ymaVar.o1.setGravity(17);
                    ymaVar.o1.setPadding(0, 0, 0, hm.L(8.0f));
                    xt8Var.addView(ymaVar.o1, dve.c(40.0f, -1));
                    frameLayout3 = xt8Var;
                } else {
                    frameLayout3 = new vma(54, ymaVar.J0, context13, false);
                }
                return new e99(frameLayout3);
            case 16:
                return new e99(new zhb((aib) obj, ((aib) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View xg3Var = i == 0 ? new xg3(context14, false) : new tc6(context14);
                xg3Var.setLayoutParams(new ja9(-1, -2));
                return new e99(xg3Var);
            default:
                return new e99(new ulc((wlc) obj, (Context) obj2));
        }
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                d82 d82Var = (d82) obj;
                uj8 uj8Var = d82Var.n1;
                boolean z = d82Var.n;
                int i2 = xa9Var.f;
                View view = xa9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                lk8 lk8Var = (lk8) view;
                                lk8Var.setTag(1);
                                CharSequence charSequence = d82Var.Q;
                                lk8Var.o(charSequence != null ? charSequence : "", nd6.M0(2131754467, null), false);
                                lk8Var.setTag(null);
                                if (!z) {
                                    lk8Var.e.a(uj8Var.b(-3), false);
                                }
                                d82Var.i0(xa9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = xa9Var.b();
                            lk8 lk8Var2 = (lk8) view;
                            lk8Var2.setTag(1);
                            lk8Var2.a.a(d82Var.c0, false);
                            int i3 = b2 - d82Var.u0;
                            lk8Var2.o(d82Var.L[i3], nd6.M0(z ? 2131743676 : 2131747469, null), true);
                            lk8Var2.setTag(null);
                            if (d82Var.l0 == b2) {
                                EditTextBoldCursor textView = lk8Var2.getTextView();
                                textView.requestFocus();
                                hm.E3(textView);
                                d82Var.l0 = -1;
                            }
                            if (!z) {
                                lk8Var2.e.a(uj8Var.b(i3), false);
                            }
                            d82Var.i0(b2, view);
                            break;
                        }
                    } else {
                        lk8 lk8Var3 = (lk8) view;
                        lk8Var3.setTag(1);
                        CharSequence charSequence2 = d82Var.P;
                        lk8Var3.o(charSequence2 != null ? charSequence2 : "", nd6.M0(2131746144, null), false);
                        lk8Var3.setTag(null);
                        lk8Var3.e.a(uj8Var.b(-2), false);
                        d82Var.i0(xa9Var.b(), view);
                        break;
                    }
                } else {
                    lk8 lk8Var4 = (lk8) view;
                    lk8Var4.setTag(1);
                    CharSequence charSequence3 = d82Var.O;
                    lk8Var4.o(charSequence3 != null ? charSequence3 : "", nd6.M0(z ? 2131743674 : 2131746143, null), true);
                    lk8Var4.setTag(null);
                    d82Var.i0(xa9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (xa9Var.f == 3) {
                    xnb xnbVar = (xnb) xa9Var.a;
                    int b3 = xa9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = rha.a;
                                            xnbVar.setChecked(ga6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = rha.a;
                                        xnbVar.setChecked(ga6.e(2048));
                                        break;
                                    }
                                } else {
                                    xnbVar.setChecked(rha.z0);
                                    break;
                                }
                            } else {
                                xnbVar.setChecked(rha.y0);
                                break;
                            }
                        } else {
                            xnbVar.setChecked(rha.x0);
                            break;
                        }
                    } else {
                        xnbVar.setChecked(rha.A0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (xa9Var.f == 3) {
                    xnb xnbVar2 = (xnb) xa9Var.a;
                    int b4 = xa9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            xnbVar2.setChecked(rha.W0);
                            break;
                        }
                    } else {
                        xnbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // aa9
    public final void z(xa9 xa9Var) {
        switch (this.c) {
            case 1:
                d82 d82Var = (d82) this.e;
                int i = xa9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((lk8) xa9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (d82Var.J) {
                            v72 v72Var = d82Var.y;
                            if (v72Var != null) {
                                v72Var.f();
                            }
                            d82Var.Z(true);
                        }
                        d82Var.h1 = null;
                        textView.clearFocus();
                        hm.t1(textView);
                        break;
                    }
                }
                break;
        }
    }

    public s30(pm4 pm4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = pm4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ s30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public s30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
