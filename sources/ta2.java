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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ta2 extends to9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public ta2(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        xl3 xl3Var = new xl3();
        xl3Var.a = xo6.M0(2131743617, null);
        xl3Var.b = xo6.M0(2131743609, null);
        xl3Var.c = (byte) 0;
        xl3Var.d = (byte) 0;
        xl3Var.e = true;
        xl3Var.f = false;
        xl3Var.g = (byte) 0;
        xl3Var.h = currentTimeMillis;
        xl3Var.i = false;
        xl3Var.j = false;
        xl3Var.k = 2;
        arrayList.add(xl3Var);
        xl3 xl3Var2 = new xl3();
        xl3Var2.a = xo6.M0(2131743616, null);
        xl3Var2.b = xo6.M0(2131743608, null);
        xl3Var2.c = (byte) 1;
        xl3Var2.d = (byte) 2;
        xl3Var2.e = false;
        xl3Var2.f = false;
        xl3Var2.g = (byte) 0;
        xl3Var2.h = currentTimeMillis - 3600;
        xl3Var2.i = false;
        xl3Var2.j = false;
        xl3Var2.k = -1;
        arrayList.add(xl3Var2);
        xl3 xl3Var3 = new xl3();
        xl3Var3.a = xo6.M0(2131743615, null);
        xl3Var3.b = xo6.M0(2131743607, null);
        xl3Var3.c = (byte) 2;
        xl3Var3.d = (byte) 3;
        xl3Var3.e = false;
        xl3Var3.f = true;
        xl3Var3.g = (byte) 0;
        xl3Var3.h = currentTimeMillis - 7200;
        xl3Var3.i = false;
        xl3Var3.j = true;
        xl3Var3.k = -1;
        arrayList.add(xl3Var3);
        xl3 xl3Var4 = new xl3();
        xl3Var4.a = xo6.M0(2131743614, null);
        xl3Var4.b = xo6.M0(2131743606, null);
        xl3Var4.c = (byte) 3;
        xl3Var4.d = (byte) 0;
        xl3Var4.e = false;
        xl3Var4.f = false;
        xl3Var4.g = (byte) 2;
        xl3Var4.h = currentTimeMillis - 10800;
        xl3Var4.i = false;
        xl3Var4.j = false;
        xl3Var4.k = -1;
        arrayList.add(xl3Var4);
        xl3 xl3Var5 = new xl3();
        xl3Var5.a = xo6.M0(2131743613, null);
        xl3Var5.b = xo6.M0(2131743605, null);
        xl3Var5.c = (byte) 4;
        xl3Var5.d = (byte) 0;
        xl3Var5.e = false;
        xl3Var5.f = false;
        xl3Var5.g = (byte) 1;
        xl3Var5.h = currentTimeMillis - 14400;
        xl3Var5.i = false;
        xl3Var5.j = false;
        xl3Var5.k = 2;
        arrayList.add(xl3Var5);
        xl3 xl3Var6 = new xl3();
        xl3Var6.a = xo6.M0(2131743612, null);
        xl3Var6.b = xo6.M0(2131743604, null);
        xl3Var6.c = (byte) 5;
        xl3Var6.d = (byte) 0;
        xl3Var6.e = false;
        xl3Var6.f = false;
        xl3Var6.g = (byte) 0;
        xl3Var6.h = currentTimeMillis - 18000;
        xl3Var6.i = false;
        xl3Var6.j = false;
        xl3Var6.k = -1;
        arrayList.add(xl3Var6);
        xl3 xl3Var7 = new xl3();
        xl3Var7.a = xo6.M0(2131743611, null);
        xl3Var7.b = xo6.M0(2131743603, null);
        xl3Var7.c = (byte) 6;
        xl3Var7.d = (byte) 0;
        xl3Var7.e = false;
        xl3Var7.f = false;
        xl3Var7.g = (byte) 0;
        xl3Var7.h = currentTimeMillis - 21600;
        xl3Var7.i = true;
        xl3Var7.j = false;
        xl3Var7.k = -1;
        arrayList.add(xl3Var7);
        xl3 xl3Var8 = new xl3();
        xl3Var8.a = xo6.M0(2131743610, null);
        xl3Var8.b = xo6.M0(2131743602, null);
        xl3Var8.c = (byte) 0;
        xl3Var8.d = (byte) 0;
        xl3Var8.e = false;
        xl3Var8.f = false;
        xl3Var8.g = (byte) 0;
        xl3Var8.h = currentTimeMillis - 25200;
        xl3Var8.i = true;
        xl3Var8.j = false;
        xl3Var8.k = -1;
        arrayList.add(xl3Var8);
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
    private final void G(vp9 vp9Var, int i) {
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
        int i31 = vp9Var.f;
        if (i31 == 0) {
            xr5 xr5Var = (xr5) vp9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                xr5Var.setText(xo6.M0(2131747471, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                xr5Var.setText(xo6.M0(2131748858, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                xr5Var.setText(xo6.M0(2131750808, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                xr5Var.setText(xo6.M0(2131747453, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                xr5Var.setText(xo6.M0(2131745676, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                xr5Var.setText(xo6.M0(2131742721, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                xr5Var.setText(xo6.M0(2131753687, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    xr5Var.setText(xo6.M0(2131744889, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            g5c g5cVar = (g5c) vp9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = pq7.v1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                g5cVar.f(xo6.M0(2131748854, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                g5cVar.f(xo6.M0(2131748853, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                g5cVar.f(xo6.M0(2131748855, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                g5cVar.g(xo6.M0(2131748857, null), xo6.M0(2131748856, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                g5cVar.f(xo6.M0(2131751713, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                g5cVar.f(xo6.M0(2131746789, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                g5cVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                g5cVar.g(xo6.M0(2131747438, "NotificationsService"), xo6.M0(2131747435, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.N3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                g5cVar.g(xo6.M0(2131747437, "NotificationsServiceConnection"), xo6.M0(2131747436, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.O3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                g5cVar.f(xo6.M0(2131753685, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                g5cVar.f(xo6.M0(2131753686, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                g5cVar.f(xo6.M0(2131753684, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                g5cVar.f(xo6.M0(2131748852, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                g5cVar.f(xo6.M0(2131743060, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                g5cVar.f(xo6.M0(2131754255, "AllAccounts"), pq7.g1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            n5c n5cVar = (n5c) vp9Var.a;
            n5cVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                n5cVar.a(xo6.M0(2131745670, "ResetAllNotifications"), xo6.M0(2131743332, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    s5c s5cVar = (s5c) vp9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        s5cVar.setText(xo6.M0(2131744888, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            b7c b7cVar = (b7c) vp9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = pq7.v1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", xo6.M0(2131751522, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = xo6.M0(2131747717, "NoSound");
                }
                b7cVar.c(xo6.M0(2131742683, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    b7cVar.c(xo6.M0(2131745834, "RepeatNotifications"), i32 == 0 ? xo6.M0(2131745833, "RepeatNotificationsNever") : i32 < 60 ? xo6.G(i32, "Minutes", new Object[0]) : xo6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                b7cVar.c(xo6.M0(2131743060, "Vibrate"), xo6.M0(2131743059, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                b7cVar.c(xo6.M0(2131743060, "Vibrate"), xo6.M0(2131744919, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                b7cVar.c(xo6.M0(2131743060, "Vibrate"), xo6.M0(2131743058, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                b7cVar.c(xo6.M0(2131743060, "Vibrate"), xo6.M0(2131748359, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                b7cVar.c(xo6.M0(2131743060, "Vibrate"), xo6.M0(2131747383, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        u48 u48Var = (u48) vp9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = pq7.v1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = xo6.M0(2131747440, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = xo6.M0(2131747494, null);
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
                        M0 = xo6.M0(2131747498, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = xo6.M0(2131747483, null);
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
                            sb.append(xo6.M0(2131747454, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(xo6.M0(2131747456, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = xo6.e1(i21);
                            sb.append(xo6.a0("NotificationsOffUntil", null, 2131747455, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(xo6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(xo6.M0(2131743707, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(xo6.M0(2131747456, "NotificationsOff"));
                        } else {
                            sb.append(xo6.M0(2131747454, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(xo6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(xo6.M0(2131747456, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(xo6.M0(2131747497, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(xo6.M0(2131747496, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                u48Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = xo6.M0(2131747469, null);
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
        u48Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(vp9 vp9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = true;
        if (i9 == 0) {
            g5c g5cVar = (g5c) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                g5cVar.f(xo6.M0(2131743319, null), yxa.B, false);
                return;
            }
            if (i == passcodeActivity.R) {
                g5cVar.f(xo6.M0(2131745400, null), yxa.y, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = xo6.M0(2131742605, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    g5cVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = xo6.M0(2131742606, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            g5cVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            b7c b7cVar = (b7c) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                b7cVar.b(xo6.M0(2131752487, null), true);
                if (yxa.q.isEmpty()) {
                    int i10 = l8c.y6;
                    b7cVar.setTag(Integer.valueOf(i10));
                    n9c.X(b7cVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = l8c.A6;
                    b7cVar.setTag(Integer.valueOf(i11));
                    n9c.X(b7cVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = yxa.w;
                b7cVar.c(xo6.M0(2131753754, null), i12 == 0 ? xo6.a0("AutoLockDisabled", null, 2131753753, new Object[0]) : i12 < 3600 ? xo6.a0("AutoLockInTime", null, 2131753752, xo6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? xo6.a0("AutoLockInTime", null, 2131753752, xo6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : xo6.a0("AutoLockInTime", null, 2131753752, xo6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = l8c.A6;
                b7cVar.setTag(Integer.valueOf(i13));
                n9c.X(b7cVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                b7cVar.b(xo6.M0(2131751356, null), false);
                int i14 = l8c.k7;
                b7cVar.setTag(Integer.valueOf(i14));
                n9c.X(b7cVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    mf8 mf8Var = (mf8) view;
                    mf8Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    mf8Var.a.d();
                    return;
                }
                return;
            }
            xr5 xr5Var = (xr5) view;
            xr5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                xr5Var.setText(xo6.M0(2131745402, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    xr5Var.setText(xo6.M0(2131742518, null));
                    return;
                }
                return;
            }
        }
        s5c s5cVar = (s5c) view;
        if (i == passcodeActivity.K) {
            s5cVar.setText(xo6.M0(2131747217, null));
            s5cVar.setBackground(null);
            s5cVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            s5cVar.setText(xo6.M0(2131753751, null));
            s5cVar.getTextView().setGravity(xo6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            s5cVar.setText(xo6.M0(2131742517, null));
            s5cVar.getTextView().setGravity(xo6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            s5cVar.setText(xo6.M0(2131745401, null));
            s5cVar.getTextView().setGravity(xo6.a0 ? 5 : 3);
        }
    }

    private final void I(vp9 vp9Var, int i) {
        wp8 wp8Var = (wp8) this.e;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                gp8 gp8Var = (gp8) view;
                gp8Var.setTag(Integer.valueOf(i));
                if (i == wp8Var.H) {
                    gp8Var.a(wp8Var.R, xo6.M0(2131743558, null));
                    return;
                } else {
                    if (i == wp8Var.I) {
                        gp8Var.a(wp8Var.S, xo6.M0(2131743559, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        hp8 hp8Var = (hp8) view;
        hp8Var.setTag(Integer.valueOf(i));
        if (i == wp8Var.b) {
            hp8Var.a(xo6.M0(2131751049, null), 0, wp8Var.K);
            return;
        }
        if (i == wp8Var.r) {
            hp8Var.a(xo6.M0(2131748941, null), -100, wp8Var.T);
            return;
        }
        if (i == wp8Var.d) {
            hp8Var.a(xo6.M0(2131751692, null), -100, wp8Var.M);
            return;
        }
        if (i == wp8Var.c) {
            hp8Var.a(xo6.M0(2131750780, null), -100, wp8Var.L);
            return;
        }
        if (i == wp8Var.f) {
            hp8Var.a(xo6.M0(2131742292, null), -100, wp8Var.N);
            return;
        }
        if (i == wp8Var.e) {
            hp8Var.a(xo6.M0(2131745506, null), -100, wp8Var.O);
            return;
        }
        if (i == wp8Var.w) {
            hp8Var.a(xo6.M0(2131742967, null), 0, wp8Var.V);
            return;
        }
        if (i == wp8Var.s) {
            hp8Var.a(xo6.M0(2131745018, null), -100, wp8Var.U);
            return;
        }
        if (i == wp8Var.x) {
            hp8Var.a(xo6.M0(2131749180, null), 0, wp8Var.W);
            return;
        }
        if (i == wp8Var.y) {
            hp8Var.a(xo6.M0(2131744920, null), 0, wp8Var.b0);
        } else if (i == wp8Var.h) {
            hp8Var.a(xo6.M0(2131750769, null), 0, wp8Var.P);
        } else if (i == wp8Var.n) {
            hp8Var.a(xo6.M0(2131744817, null), 0, wp8Var.Q);
        }
    }

    private final void J(vp9 vp9Var, int i) {
        boolean R0;
        gq8 gq8Var = (gq8) this.e;
        q17 q17Var = gq8Var.N;
        ArrayList arrayList = gq8Var.n;
        ArrayList arrayList2 = gq8Var.c;
        HashMap hashMap = gq8Var.b;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            yo8 yo8Var = (yo8) view;
            yo8Var.setItemSize(gq8Var.V);
            yo8Var.setUnderColor(l8c.v0(null, gq8Var.y0, false));
            yg0 imageView = yo8Var.getImageView();
            yo8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (q17Var != null) {
                a27 a27Var = (a27) q17Var.e.get(i);
                yo8Var.h(a27Var, arrayList2.size() > 1, true, false, false);
                int i3 = a27Var.C;
                yo8Var.e(gq8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                R0 = PhotoViewer.R0(a27Var.I);
            } else {
                e27 e27Var = (e27) gq8Var.f.get(i);
                yo8Var.i(e27Var);
                yo8Var.getVideoInfoContainer().setVisibility(4);
                yo8Var.e(gq8Var.e ? arrayList2.indexOf(e27Var.B) : -1, hashMap.containsKey(e27Var.B), false);
                R0 = PhotoViewer.R0(e27Var.g());
            }
            imageView.getImageReceiver().u0(!R0, true);
            yo8Var.getCheckBox().setVisibility((gq8Var.X != 0 || R0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = gq8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            a27 a27Var2 = (a27) q17Var.e.get(i);
            aya ayaVar = (aya) view;
            ayaVar.setPhotoEntry(a27Var2);
            ayaVar.b(hashMap.containsKey(Integer.valueOf(a27Var2.C)), false);
            ayaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            c5c c5cVar = (c5c) view;
            if (i < arrayList.size()) {
                c5cVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                c5cVar.o(R.drawable.msg_clear_recent, xo6.M0(2131751990, null), false);
            }
        }
    }

    private final void K(vp9 vp9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        lq8 lq8Var = (lq8) vp9Var.a;
        int M = cn.M(85.0f);
        int M2 = i != 0 ? cn.M(6.0f) : 0;
        lq8Var.f = M;
        fl2 fl2Var = lq8Var.c;
        yg0 yg0Var = lq8Var.a;
        kq8 kq8Var = lq8Var.e;
        lq8Var.h = M2;
        ((FrameLayout.LayoutParams) lq8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) yg0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) kq8Var.getLayoutParams()).rightMargin = M2;
        yg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof a27)) {
            if (obj instanceof e27) {
                e27 e27Var = (e27) obj;
                lq8Var.setTag(e27Var);
                lq8Var.setImage(e27Var);
                kq8Var.setVisibility(4);
                fl2Var.a.f(-1, true, false);
                fl2Var.setVisibility(0);
                return;
            }
            return;
        }
        a27 a27Var = (a27) obj;
        int i2 = a27Var.C;
        lq8Var.setTag(a27Var);
        kq8Var.setVisibility(4);
        String str = a27Var.c;
        if (str != null) {
            yg0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (a27Var.I != null) {
            yg0Var.s(a27Var.J, a27Var.K, true);
            if (!a27Var.b || a27Var.d()) {
                StringBuilder k = xyb.k(i2, "thumb://", ":");
                k.append(a27Var.I);
                yg0Var.p(k.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                kq8Var.setVisibility(0);
                lq8Var.d.setText(cn.h0(a27Var.E, false, false));
                yg0Var.p("vthumb://" + i2 + ":" + a27Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            yg0Var.setImageResource(R.drawable.nophotos);
        }
        fl2Var.a.f(-1, true, false);
        fl2Var.setVisibility(0);
    }

    private final void L(vp9 vp9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        switch (i4) {
            case 1:
                b7c b7cVar = (b7c) view;
                n9c.X(b7cVar.getTextView(), l8c.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    b7cVar.b(xo6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    n9c.X(b7cVar.getTextView(), l8c.j7, null);
                    b7cVar.b(xo6.M0(2131751503, null), false);
                    break;
                }
                break;
            case 2:
                xr5 xr5Var = (xr5) view;
                if (i == proxyListActivity.h) {
                    xr5Var.setText(xo6.M0(2131746166, null));
                    break;
                }
                break;
            case 3:
                g5c g5cVar = (g5c) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    g5cVar.f(xo6.M0(2131743229, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    g5cVar.f(xo6.M0(2131743231, null), yxa.W0, true);
                    break;
                }
                break;
            case 4:
                s5c s5cVar = (s5c) view;
                if (i == proxyListActivity.y) {
                    s5cVar.setText(xo6.M0(2131746164, null));
                    break;
                }
                break;
            case 5:
                ze9 ze9Var = (ze9) view;
                xxa xxaVar = (xxa) arrayList2.get(i - proxyListActivity.n);
                ze9Var.setProxy(xxaVar);
                ze9Var.setChecked(yxa.x1 == xxaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                ze9Var.h = contains;
                ze9Var.f.a(contains, false);
                ze9Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    l6b l6bVar = (l6b) view;
                    ArrayList arrayList3 = new ArrayList(af9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = xo6.a0(null, null, 2131746163, arrayList3.get(i5));
                    }
                    l6bVar.setCallback(new qf8((byte) 19));
                    l6bVar.b(yxa.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(vp9 vp9Var, int i) {
        hzb hzbVar = (hzb) vp9Var.a;
        izb izbVar = (izb) this.d;
        ArrayList arrayList = izbVar.x;
        String str = arrayList == null ? null : ((t57) arrayList.get(i)).a;
        int direction = izbVar.getDirection();
        int i2 = hzb.h;
        hzbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            hzbVar.setImageDrawable(u24.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = hzbVar.b;
                if (!(drawable instanceof rn) || ((rn) drawable).h() != parseLong) {
                    hzbVar.setImageDrawable(rn.m(hwc.w0, parseLong, null, hzbVar.f.d()));
                }
            } catch (Exception unused) {
                hzbVar.setImageDrawable(null);
            }
        }
        if (hzbVar.d != direction) {
            hzbVar.d = direction;
            hzbVar.requestLayout();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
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
                int b2 = vp9Var.b();
                va2 va2Var = (va2) obj;
                if (b2 == va2Var.J0 || b2 == va2Var.V0 || b2 == va2Var.Q0 || b2 == va2Var.U0 || b2 == va2Var.R0 || b2 == va2Var.W0 || b2 == va2Var.S0 || b2 == va2Var.T0 || b2 == va2Var.X0 || b2 == va2Var.Y0 || b2 == va2Var.c1.b || b2 == va2Var.b1.b || b2 == va2Var.a1) {
                    break;
                }
                break;
            case 1:
                int b3 = vp9Var.b();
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
                int b4 = vp9Var.b();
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
                if (j19.G(3)[vp9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = vp9Var.b();
                hv6 hv6Var = (hv6) obj;
                if (b5 == hv6Var.c || b5 == hv6Var.d || b5 == hv6Var.e || b5 == hv6Var.f || b5 == hv6Var.h || b5 == hv6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = vp9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.I && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.Q && b6 != notificationsSettingsActivity.W && b6 != notificationsSettingsActivity.R && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.V && b6 != notificationsSettingsActivity.J && b6 != notificationsSettingsActivity.K && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.X && b6 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 8:
                int b7 = vp9Var.b();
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
                gq8 gq8Var = (gq8) obj;
                if (gq8Var.N == null) {
                    if (TextUtils.isEmpty(gq8Var.w)) {
                        if (vp9Var.f != 3) {
                        }
                    } else if (vp9Var.b() >= gq8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = vp9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (vp9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (vp9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        v4b v4bVar;
        v4b v4bVar2;
        v4b v4bVar3;
        v4b v4bVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        v4bVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = v4bVar.M();
        if (size <= 0) {
            if (M) {
                v4bVar2 = ((e) proxyListActivity).simpleActionBar;
                v4bVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        v4bVar3 = ((e) proxyListActivity).simpleActionBar;
        v4bVar3.Y(size, M);
        if (M) {
            return;
        }
        v4bVar4 = ((e) proxyListActivity).simpleActionBar;
        v4bVar4.f0();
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
        xxa xxaVar = (xxa) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(xxaVar)) {
            arrayList.remove(xxaVar);
        } else {
            arrayList.add(xxaVar);
        }
        h(i, 1);
        E();
    }

    @Override // zo9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((va2) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((bp4) obj).h.size();
            case 4:
                int size = ((zp4) obj).t1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((hu4) obj).I.size();
            case 6:
                return ((hv6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                if (((ro8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((wp8) obj).J;
            case 11:
                gq8 gq8Var = (gq8) obj;
                ArrayList arrayList = gq8Var.n;
                ArrayList arrayList2 = gq8Var.f;
                q17 q17Var = gq8Var.N;
                if (q17Var != null) {
                    return q17Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!gq8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(gq8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                cu8 cu8Var = photoViewer.d;
                if (cu8Var == null || cu8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return sq6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((izb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((y5d) obj).h.size();
        }
    }

    @Override // zo9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((bp4) obj).p0.get(i);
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
                return ((xxa) proxyListActivity.J.get(i - r2)).hashCode();
            case 15:
                if (((izb) this.d).x == null) {
                    return 0L;
                }
                return ((t57) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((v5d) ((y5d) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // zo9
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
                va2 va2Var = (va2) obj;
                if (i == va2Var.Q0 || i == va2Var.U0 || i == va2Var.V0 || i == va2Var.R0 || i == va2Var.S0 || i == va2Var.T0 || i == va2Var.W0 || i == va2Var.b1.b || i == va2Var.c1.b) {
                    return 10;
                }
                if (i == va2Var.A0 || i == va2Var.H0 || i == va2Var.L0 || i == va2Var.D0) {
                    return 0;
                }
                if (i == va2Var.G0) {
                    return 1;
                }
                if (i == va2Var.K0 || i == va2Var.M0 || i == va2Var.F0 || i == va2Var.Z0) {
                    return 2;
                }
                if (i == va2Var.J0 || i == va2Var.X0 || i == va2Var.a1) {
                    return 3;
                }
                if (i == va2Var.B0) {
                    return 4;
                }
                if (i == va2Var.C0) {
                    return 11;
                }
                if (i == va2Var.E0) {
                    return 7;
                }
                if (i == va2Var.N0 || i == va2Var.O0 || i == va2Var.Y0) {
                    return 6;
                }
                if (i == va2Var.P0) {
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
                return j19.F(((zt4) ((hu4) obj).I.get(i)).b);
            case 6:
                hv6 hv6Var = (hv6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == hv6Var.c || i == hv6Var.d || i == hv6Var.e || i == hv6Var.f || i == hv6Var.h) {
                    return 1;
                }
                if (i == hv6Var.n) {
                    return 2;
                }
                return i != hv6Var.r ? 4 : 3;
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
                wp8 wp8Var = (wp8) obj;
                return (i == wp8Var.H || i == wp8Var.I) ? 1 : 0;
            case 11:
                gq8 gq8Var = (gq8) obj;
                ArrayList arrayList = gq8Var.f;
                if (gq8Var.c0) {
                    return 2;
                }
                if (gq8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == gq8Var.n.size() ? 4 : 3;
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        hx3 o;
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
        hx3 o2;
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
        c5c c5cVar;
        int i32;
        TextView textView;
        x5d x5dVar;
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
                va2 va2Var = (va2) obj2;
                boolean z8 = va2Var.t0;
                xyc xycVar = va2Var.b1;
                xyc xycVar2 = va2Var.c1;
                h8c h8cVar = va2Var.c;
                boolean z9 = va2Var.M;
                int i35 = vp9Var.f;
                View view = vp9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        yy8 yy8Var = (yy8) view;
                                        yy8Var.setDivider(false);
                                        if (i == va2Var.Q0) {
                                            yy8Var.a(xo6.M0(2131746685, null), xo6.M0(2131746684, null), ay5.c, R.drawable.filled_poll_view_24, !va2Var.p0);
                                        } else {
                                            if (i == va2Var.U0) {
                                                yy8Var.a(xo6.M0(2131746710, null), xo6.M0(2131746709, null), ay5.f, R.drawable.filled_poll_multiple_24, va2Var.q0);
                                            } else if (i == va2Var.S0) {
                                                yy8Var.a(xo6.M0(2131746708, null), xo6.M0(2131746707, null), ay5.w, R.drawable.filled_poll_revote_24, va2Var.j0);
                                            } else if (i == va2Var.R0) {
                                                yy8Var.a(xo6.M0(2131746712, null), xo6.M0(2131746711, null), ay5.s, R.drawable.filled_poll_add_24, va2Var.l0);
                                            } else if (i == va2Var.T0) {
                                                yy8Var.a(xo6.M0(2131746683, null), xo6.M0(2131746682, null), ay5.h, R.drawable.filled_poll_shuffle_24, va2Var.k0);
                                            } else if (i == va2Var.V0) {
                                                yy8Var.a(xo6.M0(2131746687, null), xo6.M0(2131746686, null), ay5.n, R.drawable.filled_poll_correct_24, va2Var.r0);
                                            } else if (i == xycVar2.b) {
                                                yy8Var.a(xo6.M0(2131746698, null), xo6.M0(2131746697, null), ay5.e, R.drawable.filled_location, xycVar2.a);
                                            } else if (i == xycVar.b) {
                                                yy8Var.a(xo6.M0(2131746690, null), xo6.M0(2131746689, null), ay5.d, R.drawable.msg_folders_groups, xycVar.a);
                                            } else if (i == va2Var.W0) {
                                                yy8Var.a(xo6.M0(2131746696, null), xo6.M0(2131746695, null), ay5.r, R.drawable.filled_poll_deadline_24, (va2Var.m0 == 0 && va2Var.n0 == 0) ? false : true);
                                                yy8Var = yy8Var;
                                                yy8Var.setDivider((va2Var.m0 == 0 && va2Var.n0 == 0) ? false : true);
                                            }
                                            yy8Var = yy8Var;
                                        }
                                        if (i == va2Var.V0) {
                                            yy8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == va2Var.R0) {
                                            Switch checkBox = yy8Var.getCheckBox();
                                            if (!va2Var.r0 && !va2Var.p0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            yy8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                c5c c5cVar2 = (c5c) view;
                                if (i == va2Var.a1) {
                                    String M04 = xo6.M0(2131746706, null);
                                    ArrayList arrayList = va2Var.e1;
                                    if (arrayList.isEmpty()) {
                                        i0 = xo6.M0(2131745370, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? xo6.i0(2131750439, (String) arrayList.get(0)) : xo6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    c5cVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == va2Var.X0) {
                                    va2Var.i0(c5cVar2, false);
                                    break;
                                } else {
                                    c5cVar2.g(-1, l8c.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = l8c.u0(l8c.H6, h8cVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.e7, h8cVar), mode));
                                    va2Var.D1 = drawable;
                                    va2Var.E1 = drawable2;
                                    c5cVar2.p(xo6.M0(z9 ? 2131743512 : 2131754464, null), new sr2(drawable, drawable2), false);
                                    c5cVar2.y = 20;
                                    c5cVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            s5c s5cVar = (s5c) view;
                            s5cVar.setFixedSize(0);
                            new sr2(new ColorDrawable(l8c.u0(l8c.U6, h8cVar)), l8c.Y0(context, R.drawable.greydivider_bottom, l8c.V6)).x = true;
                            if (i == va2Var.F0) {
                                s5cVar.setText(xo6.M0(2131754465, null));
                                break;
                            } else if (i == va2Var.M0) {
                                s5cVar.setFixedSize(12);
                                s5cVar.setText(null);
                                break;
                            } else {
                                int i36 = va2Var.b0 - va2Var.e0;
                                if (i36 <= 0) {
                                    s5cVar.setText(xo6.M0(z9 ? 2131743552 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    s5cVar.setText(xo6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == va2Var.Z0) {
                                    s5cVar.setText(xo6.M0(2131746699, null));
                                    break;
                                } else {
                                    s5cVar.setText(xo6.a0(null, null, 2131754463, xo6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        g5c g5cVar = (g5c) view;
                        if (i == va2Var.N0) {
                            g5cVar.f(xo6.M0(2131743537, null), va2Var.u0, va2Var.O0 != -1);
                            g5cVar.e(null, true);
                            break;
                        } else if (i == va2Var.O0) {
                            g5cVar.f(xo6.M0(2131743536, null), va2Var.v0, false);
                            g5cVar.e(null, true);
                            break;
                        } else if (i == va2Var.Y0) {
                            g5cVar.f(xo6.M0(2131746700, null), va2Var.o0, false);
                            g5cVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    xr5 xr5Var = (xr5) view;
                    if (i == va2Var.A0) {
                        xr5Var.getTextView().setGravity(19);
                        xr5Var.setText(xo6.M0(z9 ? 2131743498 : 2131746726, null));
                        break;
                    } else if (i == va2Var.D0) {
                        xr5Var.getTextView().setGravity(19);
                        xr5Var.setText(xo6.M0(2131754466, null));
                        break;
                    } else {
                        xr5Var.getTextView().setGravity((xo6.a0 ? 5 : 3) | 16);
                        if (i == va2Var.H0) {
                            if (z8) {
                                xr5Var.setText(xo6.M0(2131746008, null));
                                break;
                            } else {
                                xr5Var.setText(xo6.M0(z9 ? 2131743516 : 2131754199, null));
                                break;
                            }
                        } else if (i == va2Var.L0) {
                            xr5Var.setText(xo6.M0(2131745048, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                hx3 hx3Var = dataAutoDownloadActivity.K;
                int i38 = vp9Var.f;
                View view2 = vp9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    s5c s5cVar2 = (s5c) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        s5cVar2.setText(xo6.M0(2131753797, null));
                                        s5cVar2.setFixedSize(0);
                                        s5cVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                s5cVar2.setText(xo6.M0(2131753777, null));
                                            } else if (i37 == 1) {
                                                s5cVar2.setText(xo6.M0(2131753772, null));
                                            } else if (i37 == 2) {
                                                s5cVar2.setText(xo6.M0(2131753775, null));
                                            }
                                            s5cVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            s5cVar2.setText(null);
                                            s5cVar2.setFixedSize(12);
                                            s5cVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                u48 u48Var = (u48) view2;
                                u48Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = xo6.M0(2131753771, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = xo6.M0(2131753760, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = xo6.M0(2131753763, null);
                                            u48Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = xo6.M0(2131753792, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ix3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ix3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ix3.q(i7).o();
                                }
                                long j = o.b[ix3.x(i6)];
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
                                                    sb.append(xo6.M0(2131753795, null));
                                                } else if (i39 == 1) {
                                                    sb.append(xo6.M0(2131753768, null));
                                                } else if (i39 == 2) {
                                                    sb.append(xo6.M0(2131753789, null));
                                                } else if (i39 == 3) {
                                                    sb.append(xo6.M0(2131753796, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(xo6.M0(2131753780, null));
                                            } else {
                                                sb.append(xo6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, cn.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(xo6.M0(2131753782, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(xo6.a0("AutoDownloadOnFor", null, 2131753779, sb.toString())) : new StringBuilder(xo6.a0("AutoDownloadOnUpToFor", null, 2131753774, cn.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(xo6.a0("AutoDownloadOn", null, 2131753781, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(xo6.a0("AutoDownloadOff", null, 2131753782, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    u48Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                u48Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.z0((l6b) view2);
                            break;
                        }
                    } else {
                        xr5 xr5Var2 = (xr5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            xr5Var2.setText(xo6.M0(2131753793, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            xr5Var2.setText(xo6.M0(2131753762, null));
                            break;
                        }
                    }
                } else {
                    g5c g5cVar2 = (g5c) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        g5cVar2.setDrawCheckRipple(true);
                        g5cVar2.f(xo6.M0(2131753784, null), hx3Var.g, false);
                        g5cVar2.setTag(Integer.valueOf(hx3Var.g ? l8c.Z5 : l8c.Y5));
                        n9c.h(hx3Var.g ? l8c.Z5 : l8c.Y5, null, g5cVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = vp9Var.f;
                View view3 = vp9Var.a;
                switch (i40) {
                    case 1:
                        b7c b7cVar = (b7c) view3;
                        b7cVar.setCanDisable(false);
                        n9c.X(b7cVar.getTextView(), l8c.A6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            b7cVar.setIcon(0);
                            int i41 = pq7.f1().getInt("VoipDataSaving", d8d.c());
                            b7cVar.c(xo6.M0(2131742671, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : xo6.M0(2131743239, null) : xo6.M0(2131743242, null) : xo6.M0(2131743240, null) : xo6.M0(2131743241, null), dataSettingsActivity.Y, true);
                            dataSettingsActivity.Y = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                b7cVar.setIcon(0);
                                b7cVar.b(xo6.M0(2131746162, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    b7cVar.setIcon(0);
                                    b7cVar.setCanDisable(true);
                                    n9c.X(b7cVar.getTextView(), l8c.j7, null);
                                    b7cVar.b(xo6.M0(2131745669, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        b7cVar.setIcon(0);
                                        b7cVar.b(xo6.M0(2131746404, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        xr5 xr5Var3 = (xr5) view3;
                        if (i == dataSettingsActivity.d) {
                            xr5Var3.setText(xo6.M0(2131753721, null));
                            break;
                        } else if (i == 0) {
                            xr5Var3.setText(xo6.M0(2131751599, null));
                            break;
                        } else if (i == dataSettingsActivity.Q) {
                            xr5Var3.setText(xo6.M0(2131752539, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            xr5Var3.setText(xo6.M0(2131746172, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            xr5Var3.setText(xo6.M0(2131743884, null));
                            break;
                        } else if (i == dataSettingsActivity.M) {
                            xr5Var3.setText(xo6.M0(2131753718, null));
                            break;
                        } else if (i == dataSettingsActivity.V) {
                            xr5Var3.setText(xo6.M0(2131745477, null));
                            break;
                        }
                        break;
                    case 3:
                        g5c g5cVar3 = (g5c) view3;
                        if (i == dataSettingsActivity.H) {
                            g5cVar3.f(xo6.M0(2131751067, null), yxa.v0, dataSettingsActivity.J != -1);
                            break;
                        } else if (i != dataSettingsActivity.I) {
                            if (i == dataSettingsActivity.K) {
                                g5cVar3.f("(beta only) Show MKV as Video", yxa.x0, true);
                                break;
                            } else if (i == dataSettingsActivity.J) {
                                g5cVar3.f("(beta only) Stream All Videos", yxa.w0, false);
                                break;
                            } else if (i == dataSettingsActivity.N) {
                                String M05 = xo6.M0(2131753719, null);
                                boolean z11 = yxa.a;
                                g5cVar3.f(M05, ol6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.O) {
                                String M06 = xo6.M0(2131753717, null);
                                boolean z12 = yxa.a;
                                g5cVar3.f(M06, ol6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        s5c s5cVar3 = (s5c) view3;
                        if (i == dataSettingsActivity.L) {
                            s5cVar3.setText(xo6.M0(2131751081, null));
                            break;
                        }
                        break;
                    case 5:
                        u48 u48Var2 = (u48) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = xo6.M0(2131745478, null);
                            mba mbaVar = xmf.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = mbaVar.c(i31);
                            a = xmf.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = xo6.M0(2131745485, null);
                                mba mbaVar2 = xmf.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = mbaVar2.c(i30);
                                a = xmf.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = xo6.M0(2131745487, null);
                                    mba mbaVar3 = xmf.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = mbaVar3.c(i29);
                                    z3 = xmf.c.a();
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
                                                    sb2.append(xo6.M0(2131747763, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(xo6.M0(2131753770, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(xo6.M0(2131753759, null));
                                                        sb2.append(String.format(" (%1$s)", cn.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(xo6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", cn.j0(jArr[ix3.x(8)], true, false)));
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
                                    u48Var2.setAnimationsEnabled(true);
                                    u48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = xo6.M0(2131742227, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ix3.q(i27).Q.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ix3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = xo6.M0(2131742229, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ix3.q(i25).R.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ix3.q(i26).p();
                                    } else {
                                        M02 = xo6.M0(2131742228, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = ix3.q(i22).S.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ix3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        u48Var2.setAnimationsEnabled(true);
                                        u48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    u48Var2.setAnimationsEnabled(true);
                                    u48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        u48Var2.setAnimationsEnabled(true);
                        u48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        c5c c5cVar3 = (c5c) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.a0) {
                                c5cVar3.r(xo6.M0(2131744266, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                c5cVar = c5cVar3;
                                c5cVar.h(45, true, dataSettingsActivity.Z);
                            } else {
                                c5cVar = c5cVar3;
                                String M07 = xo6.M0(2131744266, null);
                                long j2 = dataSettingsActivity.b0;
                                c5cVar.r(M07, j2 <= 0 ? "" : cn.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                c5cVar.h(45, false, dataSettingsActivity.Z);
                            }
                            dataSettingsActivity.Z = false;
                        } else {
                            c5cVar = c5cVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                plb c4 = plb.c(i32);
                                c5cVar.r(xo6.M0(2131747929, null), cn.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(yxa.c0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(yxa.c0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    c5cVar.r(xo6.M0(2131744270, null), xo6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748827 : 2131745399, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                c5cVar = c5cVar;
                            }
                        }
                        c5cVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                zo4 zo4Var = (zo4) vp9Var.a;
                int id = zo4Var.b != null ? zo4Var.getId() : -1;
                xo4 xo4Var = (xo4) ((bp4) obj2).h.get(i);
                zo4Var.b = xo4Var;
                zo4Var.e = i;
                zo4Var.setContentDescription(xo4Var.b);
                zo4Var.requestLayout();
                boolean z18 = zo4Var.n;
                xo4 xo4Var2 = zo4Var.b;
                if (z18 != (xo4Var2 != null && xo4Var2.g)) {
                    co.release(zo4Var, zo4Var.r);
                    co.release(zo4Var, zo4Var.S);
                    co.release(zo4Var, zo4Var.U);
                    co.release(zo4Var, zo4Var.W);
                    if (zo4Var.p0) {
                        zo4Var.r = co.update(zo4Var.b.g ? 26 : 0, zo4Var, zo4Var.r, zo4Var.s);
                        zo4Var.S = co.update(zo4Var.b.g ? 26 : 0, zo4Var, zo4Var.S, zo4Var.T);
                        zo4Var.U = co.update(zo4Var.b.g ? 26 : 0, zo4Var, zo4Var.U, zo4Var.V);
                        zo4Var.W = co.update(zo4Var.b.g ? 26 : 0, zo4Var, zo4Var.W, zo4Var.a0);
                    }
                    zo4Var.n = zo4Var.b.g;
                }
                if (id != zo4Var.getId()) {
                    zo4Var.o0 = zo4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                c01 c01Var = (c01) vp9Var.a;
                zp4 zp4Var = (zp4) obj2;
                ArrayList arrayList2 = zp4Var.u1;
                ArrayList arrayList3 = zp4Var.t1;
                if (i < arrayList3.size()) {
                    n9c.s(c01Var.getImageView(), l8c.D5, null, PorterDuff.Mode.MULTIPLY);
                    vp7 vp7Var = (vp7) arrayList3.get(i);
                    n9c.X(c01Var.getTextView(), l8c.d5, null);
                    int i44 = vp7Var.g;
                    int i45 = pq7.B5;
                    int i46 = i44 & 31;
                    c01Var.a(fi7.O5(u24.m(vp7Var.b, c01Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), vp7Var.c, c01Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new ow4(zp4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, vp7Var.m), false);
                    c01Var.getTextView().setEmojiColor(l8c.u0(l8c.xi, zp4Var.K0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!vp7Var.a(k5.a(zp4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
                            z7 = false;
                        }
                    }
                    c01Var.setChecked(z7);
                    break;
                } else {
                    c01Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = c01Var.getImageView();
                    int i48 = l8c.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    n9c.x(imageView, drawable3, i48, null, mode2);
                    n9c.x(c01Var.getImageView(), drawable4, l8c.e7, null, mode2);
                    sr2 sr2Var = new sr2(drawable3, drawable4);
                    n9c.X(c01Var.getTextView(), l8c.k6, null);
                    c01Var.a(xo6.M0(2131751639, null), 0, sr2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = vp9Var.a;
                zt4 zt4Var = (zt4) ((hu4) obj2).I.get(i);
                int i49 = zt4Var.b;
                tp tpVar = zt4Var.f;
                String str2 = zt4Var.a;
                int F = j19.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            gu4 gu4Var = (gu4) view4;
                            gu4Var.f = str2.toString();
                            gu4Var.d = ((Float) tpVar.get(null)).floatValue();
                            gu4Var.b = zt4Var.d;
                            gu4Var.c = zt4Var.e;
                            gu4Var.e = tpVar;
                            gu4Var.invalidate();
                            break;
                        }
                    } else {
                        xr5 xr5Var4 = (xr5) view4;
                        xr5Var4.setTextColor(l8c.v0(null, l8c.F6, false));
                        xr5Var4.setText(str2);
                        break;
                    }
                } else {
                    oe oeVar = (oe) view4;
                    oeVar.setTextColor(l8c.v0(null, l8c.d5, false));
                    oeVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                hv6 hv6Var = (hv6) obj2;
                int i50 = vp9Var.f;
                View view5 = vp9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                s5c s5cVar4 = (s5c) view5;
                                if (i == hv6Var.s) {
                                    s5cVar4.setText(xo6.M0(2131748378, null));
                                    break;
                                }
                            }
                        } else {
                            b7c b7cVar2 = (b7c) view5;
                            if (i == hv6Var.r) {
                                n9c.X(b7cVar2.getTextView(), l8c.j7, null);
                                b7cVar2.b(xo6.M0(2131748377, null), false);
                                break;
                            }
                        }
                    } else {
                        n5c n5cVar = (n5c) view5;
                        if (i == hv6Var.c) {
                            n5cVar.b(R.drawable.msg_contact_add, xo6.M0(2131754461, null), xo6.M0(2131754460, null), true);
                            break;
                        } else if (i == hv6Var.d) {
                            n5cVar.b(R.drawable.msg_permissions, xo6.M0(2131745074, null), xo6.M0(2131745073, null), true);
                            break;
                        } else if (i == hv6Var.e) {
                            n5cVar.b(R.drawable.msg_clearcache, xo6.M0(2131752021, null), xo6.M0(2131752017, null), true);
                            break;
                        } else if (i == hv6Var.f) {
                            n5cVar.b(R.drawable.msg_newphone, xo6.M0(2131752480, null), xo6.M0(2131752479, null), true);
                            break;
                        } else if (i == hv6Var.h) {
                            n5cVar.b(R.drawable.msg_help, xo6.M0(2131751706, null), xo6.M0(2131751705, null), false);
                            break;
                        }
                    }
                } else {
                    xr5 xr5Var5 = (xr5) view5;
                    if (i == 0) {
                        xr5Var5.setText(xo6.M0(2131754223, null));
                        break;
                    }
                }
                break;
            case 7:
                G(vp9Var, i);
                break;
            case 8:
                H(vp9Var, i);
                break;
            case 9:
                jq8 jq8Var = (jq8) vp9Var.a;
                ro8 ro8Var = (ro8) obj2;
                jq8Var.setAlbumsCount(ro8Var.n);
                while (true) {
                    byte b2 = ro8Var.n;
                    if (i33 >= b2) {
                        jq8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < ro8Var.d.size()) {
                            jq8Var.a(i33, (q17) ro8Var.d.get(i51));
                        } else {
                            jq8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(vp9Var, i);
                break;
            case 11:
                J(vp9Var, i);
                break;
            case 12:
                K(vp9Var, i);
                break;
            case 13:
                L(vp9Var, i);
                break;
            case 14:
                x2b x2bVar = (x2b) obj2;
                int i52 = vp9Var.f;
                if (i52 == 0) {
                    ((u2b) vp9Var.a).setDialog(x2b.z0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = x2bVar.n1) != null) {
                    textView.setText(xo6.a0("SharingLiveLocationTitle", null, 2131744945, xo6.G(sq6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(vp9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (vp9Var.f == 0) {
                    cm3 cm3Var = (cm3) vp9Var.a;
                    cm3Var.v2 = i != arrayList4.size() - 1;
                    cm3Var.setDialog((xl3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                w5d w5dVar = (w5d) vp9Var.a;
                y5d y5dVar = (y5d) obj2;
                v5d v5dVar = (v5d) y5dVar.h.get(i);
                w5dVar.a = v5dVar;
                w5dVar.setContentDescription(v5dVar.b);
                w5dVar.setAlpha(1.0f);
                w5dVar.requestLayout();
                if (y5dVar.q0 && (x5dVar = y5dVar.H) != null && x5dVar.j(i)) {
                    z5 = true;
                }
                w5dVar.setReordering(z5);
                break;
        }
    }

    @Override // zo9
    public final void w(vp9 vp9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = vp9Var.f;
                View view = vp9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    ze9 ze9Var = (ze9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != ze9Var.h) {
                        ze9Var.h = contains;
                        ze9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        ze9Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (vp9Var.f != 3 || !list.contains(0)) {
                    t(vp9Var, i);
                    break;
                } else {
                    g5c g5cVar = (g5c) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            g5cVar.setChecked(yxa.W0);
                            break;
                        }
                    } else {
                        g5cVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(vp9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [oa2] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        int i2;
        View xr5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout;
        View view3;
        View xr5Var2;
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        h8c h8cVar4;
        h8c h8cVar5;
        View g5cVar;
        gp8 gp8Var;
        ViewGroup viewGroup2;
        View qvaVar;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 6;
        Object obj = this.e;
        final byte b3 = 0;
        final byte b4 = 2;
        final byte b5 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                va2 va2Var = (va2) obj;
                boolean z = va2Var.M;
                h8c h8cVar6 = va2Var.c;
                switch (i) {
                    case 0:
                        i2 = -1;
                        xr5Var = new xr5((Context) obj2, l8c.F6, 21, 15, false, va2Var.c);
                        break;
                    case 1:
                        i2 = -1;
                        View qvaVar2 = new qva(context, (dg9) null);
                        new sr2(new ColorDrawable(l8c.u0(l8c.U6, h8cVar6)), l8c.Y0(context, R.drawable.greydivider, l8c.V6)).x = true;
                        xr5Var = qvaVar2;
                        break;
                    case 2:
                        i3 = -1;
                        view = new s5c(context, h8cVar6);
                        i2 = i3;
                        xr5Var = view;
                        break;
                    case 3:
                        i3 = -1;
                        view = new c5c(context, h8cVar6);
                        i2 = i3;
                        xr5Var = view;
                        break;
                    case 4:
                    case 11:
                        i3 = -1;
                        pa2 pa2Var = new pa2(this, (Context) obj2, va2Var.a0 ? 1 : 0, va2Var.c, i);
                        if (i == 11 && !z) {
                            pa2Var.setTextRight(98);
                            pa2Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: oa2
                                public final /* synthetic */ ta2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b6 = b3;
                                    ta2 ta2Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            ((va2) ta2Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((va2) ta2Var.e).s0(-3);
                                            break;
                                        default:
                                            ((va2) ta2Var.e).l0(view4, (az8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        pa2Var.e();
                        pa2Var.setIconsColor(l8c.i7);
                        pa2Var.d(new qa2(this, pa2Var, i));
                        view = pa2Var;
                        i2 = i3;
                        xr5Var = view;
                        break;
                    case 5:
                    default:
                        i3 = -1;
                        sa2 sa2Var = new sa2(this, (Context) obj2, va2Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: oa2
                            public final /* synthetic */ ta2 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b6 = b4;
                                ta2 ta2Var = this.b;
                                switch (b6) {
                                    case 0:
                                        ((va2) ta2Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((va2) ta2Var.e).s0(-3);
                                        break;
                                    default:
                                        ((va2) ta2Var.e).l0(view4, (az8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, va2Var.c);
                        if (!z) {
                            sa2Var.setTextRight(j38.V1);
                            sa2Var.b().setOnClickListener(new ve1((Object) this, (Object) sa2Var, (byte) 12));
                        }
                        int i4 = l8c.i7;
                        sa2Var.setIconsColor(i4);
                        fl2 fl2Var = sa2Var.r;
                        if (fl2Var != null) {
                            fl2Var.getCheckBoxBase().i(cn.M(6.0f));
                            CheckBoxBase checkBoxBase = fl2Var.getCheckBoxBase();
                            float f = sa2Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        sa2Var.getCheckBox().b(-1, i4, l8c.e7);
                        sa2Var.d(new h10(this, sa2Var, b4));
                        sa2Var.setShowNextButton(true);
                        EditTextBoldCursor textView = sa2Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dh(this, sa2Var, b4));
                        textView.setOnKeyListener(new y6(sa2Var, b4));
                        view = sa2Var;
                        i2 = i3;
                        xr5Var = view;
                        break;
                    case 6:
                        i3 = -1;
                        view = new g5c(context, h8cVar6);
                        i2 = i3;
                        xr5Var = view;
                        break;
                    case 7:
                        i3 = -1;
                        ra2 ra2Var = new ra2(this, context, va2Var.a0 ? 1 : 0);
                        ra2Var.e();
                        if (!z) {
                            ra2Var.setTextRight(98);
                            ra2Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: oa2
                                public final /* synthetic */ ta2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b6 = b5;
                                    ta2 ta2Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            ((va2) ta2Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((va2) ta2Var.e).s0(-3);
                                            break;
                                        default:
                                            ((va2) ta2Var.e).l0(view4, (az8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        ra2Var.setIconsColor(l8c.i7);
                        ra2Var.d(new h10(this, ra2Var, b5));
                        view = ra2Var;
                        i2 = i3;
                        xr5Var = view;
                        break;
                    case 8:
                        i3 = -1;
                        View na2Var = new na2(context, b3);
                        na2Var.setTag(-33024);
                        view = na2Var;
                        i2 = i3;
                        xr5Var = view;
                        break;
                    case 9:
                        i3 = -1;
                        View wbVar = new wb(b2, context, this);
                        wbVar.setTag(-33024);
                        view = wbVar;
                        i2 = i3;
                        xr5Var = view;
                        break;
                    case 10:
                        i3 = -1;
                        yy8 yy8Var = new yy8(context, h8cVar6);
                        yy8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = yy8Var;
                        i2 = i3;
                        xr5Var = view;
                        break;
                }
                return yz6.g(xr5Var, xr5Var, i2, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    g5c g5cVar2 = new g5c(context2);
                    g5cVar2.d(l8c.a6, l8c.I6, l8c.J6, l8c.K6, l8c.L6);
                    g5cVar2.setTypeface(cn.o());
                    g5cVar2.setHeight(56);
                    view2 = g5cVar2;
                } else if (i == 1) {
                    view2 = new qva(context2, (dg9) null);
                } else if (i == 2) {
                    view2 = new xr5(context2);
                } else if (i != 3) {
                    view2 = i != 4 ? new s5c(context2) : new u48(context2);
                } else {
                    l6b l6bVar = new l6b(context2, null);
                    l6bVar.setCallback(new wq2(this, (byte) 15));
                    view2 = l6bVar;
                }
                return yz6.g(view2, view2, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View c5cVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new c5c(context3) : new u48(context3) : new s5c(context3) : new g5c(context3) : new xr5(context3, 22) : new b7c(context3) : new qva(context3, (dg9) null);
                return yz6.g(c5cVar, c5cVar, -1, -2);
            case 3:
                return new eo9(new zo4((bp4) obj, (Context) obj2));
            case 4:
                c01 c01Var = new c01(0, null, (Activity) obj2);
                c01Var.setBackground(null);
                c01Var.setLayoutParams(new hp9(-1, -2));
                return new eo9(c01Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = j19.F(j19.G(3)[i]);
                if (F == 1) {
                    frameLayout = new xr5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new oe(launchActivity, null);
                } else {
                    gu4 gu4Var = new gu4(launchActivity);
                    gu4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    gu4Var.h = textPaint;
                    textPaint.setTextSize(cn.M(16.0f));
                    dha dhaVar = new dha(launchActivity);
                    gu4Var.a = dhaVar;
                    dhaVar.setReportChanges(true);
                    dhaVar.setDelegate(new oo4(gu4Var, b4));
                    dhaVar.setImportantForAccessibility(2);
                    gu4Var.addView(dhaVar, mgf.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = gu4Var;
                }
                frameLayout.setLayoutParams(new hp9(-1, -2));
                return new eo9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View xr5Var3 = new xr5(context4);
                    n9c.h(l8c.X5, null, xr5Var3);
                    view3 = xr5Var3;
                } else if (i == 1) {
                    n5c n5cVar = new n5c(context4);
                    n5cVar.setMultilineDetail(true);
                    n9c.h(l8c.X5, null, n5cVar);
                    view3 = n5cVar;
                } else if (i == 2) {
                    view3 = new qva(context4, (dg9) null);
                } else if (i != 3) {
                    view3 = new s5c(context4);
                } else {
                    View b7cVar = new b7c(context4);
                    n9c.h(l8c.X5, null, b7cVar);
                    view3 = b7cVar;
                }
                return yz6.g(view3, view3, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    h8cVar = ((e) notificationsSettingsActivity).resourceProvider;
                    xr5Var2 = new xr5(context5, h8cVar);
                } else if (i == 1) {
                    h8cVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    xr5Var2 = new g5c(context5, h8cVar2);
                } else if (i == 2) {
                    xr5Var2 = new n5c(context5);
                } else if (i == 3) {
                    h8cVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    xr5Var2 = new u48(21, 64, h8cVar3, (Context) obj2, true);
                } else if (i == 4) {
                    xr5Var2 = new qva(context5, (dg9) null);
                } else if (i != 5) {
                    h8cVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    xr5Var2 = new s5c(context5, h8cVar5);
                } else {
                    h8cVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    xr5Var2 = new b7c(0, h8cVar4, context5);
                }
                return new eo9(xr5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    g5cVar = new g5c(context6);
                } else if (i == 1) {
                    g5cVar = new b7c(context6);
                } else if (i == 3) {
                    g5cVar = new xr5(context6);
                } else if (i != 4) {
                    g5cVar = new s5c(context6);
                } else {
                    g5cVar = new mf8(context6);
                    g5cVar.setTag(-33024);
                }
                return new eo9(g5cVar);
            case 9:
                Context context7 = (Context) obj2;
                jq8 jq8Var = new jq8(context7);
                jq8Var.e = new Paint();
                jq8Var.b = new q17[4];
                jq8Var.a = new hq8[4];
                while (b3 < 4) {
                    jq8Var.a[b3] = new hq8(jq8Var, context7);
                    jq8Var.addView(jq8Var.a[b3]);
                    jq8Var.a[b3].setVisibility(4);
                    jq8Var.a[b3].setTag(Integer.valueOf(b3));
                    jq8Var.a[b3].setOnClickListener(new jx6(jq8Var, (byte) 20));
                    b3++;
                }
                jq8Var.setDelegate(new xc8(this, (byte) 8));
                return new eo9(jq8Var);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    h8c h8cVar7 = ((wp8) obj).M0;
                    hp8 hp8Var = new hp8(context8);
                    hp8Var.e = new kk7(hp8Var, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    hp8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    hp8Var.addView(textView2, mgf.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    hp8Var.b = textView3;
                    n9c.X(textView3, l8c.ig, h8cVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    hp8Var.addView(textView3, mgf.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    jp8 jp8Var = new jp8(context8);
                    Paint paint = new Paint();
                    jp8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    jp8Var.b = paint2;
                    jp8Var.c = cn.M(16.0f);
                    jp8Var.d = 0;
                    jp8Var.e = 0.0f;
                    jp8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    hp8Var.c = jp8Var;
                    hp8Var.addView(jp8Var, mgf.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    hp8Var.setSeekBarDelegate(new xc8(this, (byte) 9));
                    gp8Var = hp8Var;
                } else {
                    gp8 gp8Var2 = new gp8(context8);
                    gp8Var2.setOnClickListener(new jx6(this, (byte) 18));
                    gp8Var = gp8Var2;
                }
                return new eo9(gp8Var);
            case 11:
                gq8 gq8Var = (gq8) obj;
                boolean z2 = gq8Var.v0;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    yo8 yo8Var = new yo8(context9, null);
                    yo8Var.setDelegate(new dq8(this));
                    yo8Var.getCheckFrame().setVisibility(gq8Var.X != 0 ? 8 : 0);
                    viewGroup2 = yo8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context9);
                    frameLayout3.setLayoutParams(new hp9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, mgf.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new aya(1, null, context9);
                } else if (i != 3) {
                    dw3 dw3Var = new dw3(context9, null);
                    dw3Var.setForceDarkTheme(z2);
                    viewGroup2 = dw3Var;
                } else {
                    c5c c5cVar2 = new c5c(23, context9, true);
                    c5cVar2.setLayoutParams(new hp9(-1, -2));
                    viewGroup2 = c5cVar2;
                    if (z2) {
                        n9c.W(c5cVar2.a, gq8Var.z0, null);
                        n9c.s(c5cVar2.e, l8c.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = c5cVar2;
                    }
                }
                return new eo9(viewGroup2);
            case 12:
                Context context10 = (Context) obj2;
                lq8 lq8Var = new lq8(context10);
                lq8Var.setWillNotDraw(false);
                yg0 yg0Var = new yg0(context10);
                lq8Var.a = yg0Var;
                yg0Var.setRoundRadius(cn.M(4.0f));
                lq8Var.addView(yg0Var, mgf.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context10);
                lq8Var.b = frameLayout4;
                lq8Var.addView(frameLayout4, mgf.e(42, 42, 53));
                kq8 kq8Var = new kq8(context10);
                lq8Var.e = kq8Var;
                kq8Var.setWillNotDraw(false);
                kq8Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
                lq8Var.addView(kq8Var, mgf.e(-1, 16, 83));
                kq8Var.addView(rl4.l(context10, R.drawable.ic_video), mgf.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                lq8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                kq8Var.addView(textView4, mgf.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                fl2 fl2Var2 = new fl2(24, null, context10);
                lq8Var.c = fl2Var2;
                fl2Var2.setDrawBackgroundAsArc(11);
                fl2Var2.b(l8c.Q9, l8c.R9, l8c.P9);
                lq8Var.addView(fl2Var2, mgf.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                fl2Var2.setVisibility(0);
                lq8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new jx6(this, (byte) 22));
                return new eo9(lq8Var);
            case 13:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    qvaVar = new qva(context11, (dg9) null);
                } else if (i == 1) {
                    qvaVar = new b7c(context11);
                    n9c.h(l8c.X5, null, qvaVar);
                } else if (i == 2) {
                    qvaVar = new xr5(context11);
                    n9c.h(l8c.X5, null, qvaVar);
                } else if (i == 3) {
                    qvaVar = new g5c(context11);
                    n9c.h(l8c.X5, null, qvaVar);
                } else if (i == 4) {
                    qvaVar = new s5c(context11);
                } else if (i != 6) {
                    qvaVar = new ze9((ProxyListActivity) obj, context11);
                    n9c.h(l8c.X5, null, qvaVar);
                } else {
                    qvaVar = new l6b(context11, null);
                    n9c.h(l8c.X5, null, qvaVar);
                }
                return yz6.g(qvaVar, qvaVar, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                x2b x2bVar = (x2b) obj;
                if (i != 0) {
                    FrameLayout p89Var = new p89(context12, (byte) 7);
                    p89Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    x2bVar.n1 = textView5;
                    n9c.X(textView5, l8c.D5, x2bVar.K0);
                    x2bVar.n1.setTextSize(1, 14.0f);
                    x2bVar.n1.setGravity(17);
                    x2bVar.n1.setPadding(0, 0, 0, cn.M(8.0f));
                    p89Var.addView(x2bVar.n1, mgf.c(40.0f, -1));
                    frameLayout2 = p89Var;
                } else {
                    frameLayout2 = new u2b(54, x2bVar.K0, context12, false);
                }
                return new eo9(frameLayout2);
            case 15:
                return new eo9(new hzb((izb) obj, ((izb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                View cm3Var = i == 0 ? new cm3(context13, false) : new co6(context13);
                cm3Var.setLayoutParams(new hp9(-1, -2));
                return new eo9(cm3Var);
            default:
                return new eo9(new w5d((y5d) obj, (Context) obj2));
        }
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                va2 va2Var = (va2) obj;
                jy8 jy8Var = va2Var.C1;
                boolean z = va2Var.M;
                int i2 = vp9Var.f;
                View view = vp9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                az8 az8Var = (az8) view;
                                az8Var.setTag(1);
                                CharSequence charSequence = va2Var.h0;
                                az8Var.o(charSequence != null ? charSequence : "", xo6.M0(2131754467, null), false);
                                az8Var.setTag(null);
                                if (!z) {
                                    az8Var.e.a(jy8Var.b(-3), false);
                                }
                                va2Var.x0(vp9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = vp9Var.b();
                            az8 az8Var2 = (az8) view;
                            az8Var2.setTag(1);
                            az8Var2.a.a(va2Var.q0, false);
                            int i3 = b2 - va2Var.I0;
                            az8Var2.o(va2Var.c0[i3], xo6.M0(z ? 2131743499 : 2131747336, null), true);
                            az8Var2.setTag(null);
                            if (va2Var.z0 == b2) {
                                EditTextBoldCursor textView = az8Var2.getTextView();
                                textView.requestFocus();
                                va2Var.d.v(textView);
                                va2Var.z0 = -1;
                            }
                            if (!z) {
                                az8Var2.e.a(jy8Var.b(i3), false);
                            }
                            va2Var.x0(b2, view);
                            break;
                        }
                    } else {
                        az8 az8Var3 = (az8) view;
                        az8Var3.setTag(1);
                        CharSequence charSequence2 = va2Var.g0;
                        az8Var3.o(charSequence2 != null ? charSequence2 : "", xo6.M0(2131746010, null), false);
                        az8Var3.setTag(null);
                        az8Var3.e.a(jy8Var.b(-2), false);
                        va2Var.x0(vp9Var.b(), view);
                        break;
                    }
                } else {
                    az8 az8Var4 = (az8) view;
                    az8Var4.setTag(1);
                    CharSequence charSequence3 = va2Var.f0;
                    az8Var4.o(charSequence3 != null ? charSequence3 : "", xo6.M0(z ? 2131743497 : 2131746009, null), true);
                    az8Var4.setTag(null);
                    va2Var.x0(vp9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (vp9Var.f == 3) {
                    g5c g5cVar = (g5c) vp9Var.a;
                    int b3 = vp9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = yxa.a;
                                            g5cVar.setChecked(ol6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = yxa.a;
                                        g5cVar.setChecked(ol6.e(2048));
                                        break;
                                    }
                                } else {
                                    g5cVar.setChecked(yxa.x0);
                                    break;
                                }
                            } else {
                                g5cVar.setChecked(yxa.w0);
                                break;
                            }
                        } else {
                            g5cVar.setChecked(yxa.v0);
                            break;
                        }
                    } else {
                        g5cVar.setChecked(yxa.y0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (vp9Var.f == 3) {
                    g5c g5cVar2 = (g5c) vp9Var.a;
                    int b4 = vp9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            g5cVar2.setChecked(yxa.W0);
                            break;
                        }
                    } else {
                        g5cVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // zo9
    public final void z(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                va2 va2Var = (va2) this.e;
                int i = vp9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((az8) vp9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (va2Var.a0) {
                            ma2 ma2Var = va2Var.R;
                            if (ma2Var != null) {
                                ma2Var.f();
                            }
                            va2Var.n0(true);
                        }
                        va2Var.v1 = null;
                        textView.clearFocus();
                        va2Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public ta2(hu4 hu4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = hu4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ ta2(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public ta2(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
