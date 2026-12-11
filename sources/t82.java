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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t82 extends xe9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public t82(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        sh3 sh3Var = new sh3();
        sh3Var.a = jh6.M0(2131743743, null);
        sh3Var.b = jh6.M0(2131743735, null);
        sh3Var.c = (byte) 0;
        sh3Var.d = (byte) 0;
        sh3Var.e = true;
        sh3Var.f = false;
        sh3Var.g = (byte) 0;
        sh3Var.h = currentTimeMillis;
        sh3Var.i = false;
        sh3Var.j = false;
        sh3Var.k = 2;
        arrayList.add(sh3Var);
        sh3 sh3Var2 = new sh3();
        sh3Var2.a = jh6.M0(2131743742, null);
        sh3Var2.b = jh6.M0(2131743734, null);
        sh3Var2.c = (byte) 1;
        sh3Var2.d = (byte) 2;
        sh3Var2.e = false;
        sh3Var2.f = false;
        sh3Var2.g = (byte) 0;
        sh3Var2.h = currentTimeMillis - 3600;
        sh3Var2.i = false;
        sh3Var2.j = false;
        sh3Var2.k = -1;
        arrayList.add(sh3Var2);
        sh3 sh3Var3 = new sh3();
        sh3Var3.a = jh6.M0(2131743741, null);
        sh3Var3.b = jh6.M0(2131743733, null);
        sh3Var3.c = (byte) 2;
        sh3Var3.d = (byte) 3;
        sh3Var3.e = false;
        sh3Var3.f = true;
        sh3Var3.g = (byte) 0;
        sh3Var3.h = currentTimeMillis - 7200;
        sh3Var3.i = false;
        sh3Var3.j = true;
        sh3Var3.k = -1;
        arrayList.add(sh3Var3);
        sh3 sh3Var4 = new sh3();
        sh3Var4.a = jh6.M0(2131743740, null);
        sh3Var4.b = jh6.M0(2131743732, null);
        sh3Var4.c = (byte) 3;
        sh3Var4.d = (byte) 0;
        sh3Var4.e = false;
        sh3Var4.f = false;
        sh3Var4.g = (byte) 2;
        sh3Var4.h = currentTimeMillis - 10800;
        sh3Var4.i = false;
        sh3Var4.j = false;
        sh3Var4.k = -1;
        arrayList.add(sh3Var4);
        sh3 sh3Var5 = new sh3();
        sh3Var5.a = jh6.M0(2131743739, null);
        sh3Var5.b = jh6.M0(2131743731, null);
        sh3Var5.c = (byte) 4;
        sh3Var5.d = (byte) 0;
        sh3Var5.e = false;
        sh3Var5.f = false;
        sh3Var5.g = (byte) 1;
        sh3Var5.h = currentTimeMillis - 14400;
        sh3Var5.i = false;
        sh3Var5.j = false;
        sh3Var5.k = 2;
        arrayList.add(sh3Var5);
        sh3 sh3Var6 = new sh3();
        sh3Var6.a = jh6.M0(2131743738, null);
        sh3Var6.b = jh6.M0(2131743730, null);
        sh3Var6.c = (byte) 5;
        sh3Var6.d = (byte) 0;
        sh3Var6.e = false;
        sh3Var6.f = false;
        sh3Var6.g = (byte) 0;
        sh3Var6.h = currentTimeMillis - 18000;
        sh3Var6.i = false;
        sh3Var6.j = false;
        sh3Var6.k = -1;
        arrayList.add(sh3Var6);
        sh3 sh3Var7 = new sh3();
        sh3Var7.a = jh6.M0(2131743737, null);
        sh3Var7.b = jh6.M0(2131743729, null);
        sh3Var7.c = (byte) 6;
        sh3Var7.d = (byte) 0;
        sh3Var7.e = false;
        sh3Var7.f = false;
        sh3Var7.g = (byte) 0;
        sh3Var7.h = currentTimeMillis - 21600;
        sh3Var7.i = true;
        sh3Var7.j = false;
        sh3Var7.k = -1;
        arrayList.add(sh3Var7);
        sh3 sh3Var8 = new sh3();
        sh3Var8.a = jh6.M0(2131743736, null);
        sh3Var8.b = jh6.M0(2131743728, null);
        sh3Var8.c = (byte) 0;
        sh3Var8.d = (byte) 0;
        sh3Var8.e = false;
        sh3Var8.f = false;
        sh3Var8.g = (byte) 0;
        sh3Var8.h = currentTimeMillis - 25200;
        sh3Var8.i = true;
        sh3Var8.j = false;
        sh3Var8.k = -1;
        arrayList.add(sh3Var8);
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
    private final void G(zf9 zf9Var, int i) {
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
        int i31 = zf9Var.f;
        if (i31 == 0) {
            yk5 yk5Var = (yk5) zf9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                yk5Var.setText(jh6.M0(2131747567, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                yk5Var.setText(jh6.M0(2131748949, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                yk5Var.setText(jh6.M0(2131750844, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                yk5Var.setText(jh6.M0(2131747549, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                yk5Var.setText(jh6.M0(2131745773, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                yk5Var.setText(jh6.M0(2131742850, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                yk5Var.setText(jh6.M0(2131753719, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    yk5Var.setText(jh6.M0(2131744986, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            ftb ftbVar = (ftb) zf9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = li7.s1(i2).Z3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                ftbVar.f(jh6.M0(2131748945, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                ftbVar.f(jh6.M0(2131748944, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                ftbVar.f(jh6.M0(2131748946, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                ftbVar.g(jh6.M0(2131748948, null), jh6.M0(2131748947, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                ftbVar.f(jh6.M0(2131751749, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                ftbVar.f(jh6.M0(2131746886, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                ftbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                ftbVar.g(jh6.M0(2131747534, "NotificationsService"), jh6.M0(2131747531, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.I3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                ftbVar.g(jh6.M0(2131747533, "NotificationsServiceConnection"), jh6.M0(2131747532, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.J3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                ftbVar.f(jh6.M0(2131753717, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                ftbVar.f(jh6.M0(2131753718, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                ftbVar.f(jh6.M0(2131753716, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                ftbVar.f(jh6.M0(2131748943, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                ftbVar.f(jh6.M0(2131743188, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                ftbVar.f(jh6.M0(2131754287, "AllAccounts"), li7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            mtb mtbVar = (mtb) zf9Var.a;
            mtbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                mtbVar.a(jh6.M0(2131745767, "ResetAllNotifications"), jh6.M0(2131743460, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    rtb rtbVar = (rtb) zf9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        rtbVar.setText(jh6.M0(2131744985, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            avb avbVar = (avb) zf9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = li7.s1(i30).Z3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", jh6.M0(2131751558, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = jh6.M0(2131747813, "NoSound");
                }
                avbVar.c(jh6.M0(2131742812, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    avbVar.c(jh6.M0(2131745931, "RepeatNotifications"), i32 == 0 ? jh6.M0(2131745930, "RepeatNotificationsNever") : i32 < 60 ? jh6.G(i32, "Minutes", new Object[0]) : jh6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                avbVar.c(jh6.M0(2131743188, "Vibrate"), jh6.M0(2131743187, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                avbVar.c(jh6.M0(2131743188, "Vibrate"), jh6.M0(2131745016, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                avbVar.c(jh6.M0(2131743188, "Vibrate"), jh6.M0(2131743186, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                avbVar.c(jh6.M0(2131743188, "Vibrate"), jh6.M0(2131748450, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                avbVar.c(jh6.M0(2131743188, "Vibrate"), jh6.M0(2131747479, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        cw7 cw7Var = (cw7) zf9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = li7.s1(i15).Z3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = jh6.M0(2131747536, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = jh6.M0(2131747590, null);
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
                        M0 = jh6.M0(2131747594, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = jh6.M0(2131747579, null);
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
                            sb.append(jh6.M0(2131747550, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(jh6.M0(2131747552, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = jh6.e1(i21);
                            sb.append(jh6.a0("NotificationsOffUntil", null, 2131747551, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(jh6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(jh6.M0(2131743833, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(jh6.M0(2131747552, "NotificationsOff"));
                        } else {
                            sb.append(jh6.M0(2131747550, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(jh6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(jh6.M0(2131747552, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(jh6.M0(2131747593, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(jh6.M0(2131747592, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                cw7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = jh6.M0(2131747565, null);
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
        cw7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(zf9 zf9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = zf9Var.f;
        View view = zf9Var.a;
        boolean z = true;
        if (i9 == 0) {
            ftb ftbVar = (ftb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                ftbVar.f(jh6.M0(2131743447, null), uma.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                ftbVar.f(jh6.M0(2131745497, null), uma.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = jh6.M0(2131742735, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    ftbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = jh6.M0(2131742736, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            ftbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            avb avbVar = (avb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                avbVar.b(jh6.M0(2131752519, null), true);
                if (uma.r.isEmpty()) {
                    int i10 = jwb.E6;
                    avbVar.setTag(Integer.valueOf(i10));
                    hxb.X(avbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = jwb.G6;
                    avbVar.setTag(Integer.valueOf(i11));
                    hxb.X(avbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = uma.x;
                avbVar.c(jh6.M0(2131753786, null), i12 == 0 ? jh6.a0("AutoLockDisabled", null, 2131753785, new Object[0]) : i12 < 3600 ? jh6.a0("AutoLockInTime", null, 2131753784, jh6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? jh6.a0("AutoLockInTime", null, 2131753784, jh6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : jh6.a0("AutoLockInTime", null, 2131753784, jh6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = jwb.G6;
                avbVar.setTag(Integer.valueOf(i13));
                hxb.X(avbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                avbVar.b(jh6.M0(2131751392, null), false);
                int i14 = jwb.q7;
                avbVar.setTag(Integer.valueOf(i14));
                hxb.X(avbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    c68 c68Var = (c68) view;
                    c68Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    c68Var.a.d();
                    return;
                }
                return;
            }
            yk5 yk5Var = (yk5) view;
            yk5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                yk5Var.setText(jh6.M0(2131745499, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    yk5Var.setText(jh6.M0(2131742648, null));
                    return;
                }
                return;
            }
        }
        rtb rtbVar = (rtb) view;
        if (i == passcodeActivity.H) {
            rtbVar.setText(jh6.M0(2131747313, null));
            rtbVar.setBackground(null);
            rtbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            rtbVar.setText(jh6.M0(2131753783, null));
            rtbVar.getTextView().setGravity(jh6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            rtbVar.setText(jh6.M0(2131742647, null));
            rtbVar.getTextView().setGravity(jh6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            rtbVar.setText(jh6.M0(2131745498, null));
            rtbVar.getTextView().setGravity(jh6.a0 ? 5 : 3);
        }
    }

    private final void I(zf9 zf9Var, int i) {
        ng8 ng8Var = (ng8) this.e;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                xf8 xf8Var = (xf8) view;
                xf8Var.setTag(Integer.valueOf(i));
                if (i == ng8Var.E) {
                    xf8Var.a(ng8Var.O, jh6.M0(2131743686, null));
                    return;
                } else {
                    if (i == ng8Var.F) {
                        xf8Var.a(ng8Var.P, jh6.M0(2131743687, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        yf8 yf8Var = (yf8) view;
        yf8Var.setTag(Integer.valueOf(i));
        if (i == ng8Var.b) {
            yf8Var.a(jh6.M0(2131751085, null), 0, ng8Var.H);
            return;
        }
        if (i == ng8Var.r) {
            yf8Var.a(jh6.M0(2131749032, null), -100, ng8Var.Q);
            return;
        }
        if (i == ng8Var.d) {
            yf8Var.a(jh6.M0(2131751728, null), -100, ng8Var.J);
            return;
        }
        if (i == ng8Var.c) {
            yf8Var.a(jh6.M0(2131750816, null), -100, ng8Var.I);
            return;
        }
        if (i == ng8Var.f) {
            yf8Var.a(jh6.M0(2131742426, null), -100, ng8Var.K);
            return;
        }
        if (i == ng8Var.e) {
            yf8Var.a(jh6.M0(2131745603, null), -100, ng8Var.L);
            return;
        }
        if (i == ng8Var.w) {
            yf8Var.a(jh6.M0(2131743095, null), 0, ng8Var.S);
            return;
        }
        if (i == ng8Var.s) {
            yf8Var.a(jh6.M0(2131745115, null), -100, ng8Var.R);
            return;
        }
        if (i == ng8Var.x) {
            yf8Var.a(jh6.M0(2131749271, null), 0, ng8Var.T);
            return;
        }
        if (i == ng8Var.y) {
            yf8Var.a(jh6.M0(2131745017, null), 0, ng8Var.V);
        } else if (i == ng8Var.h) {
            yf8Var.a(jh6.M0(2131750805, null), 0, ng8Var.M);
        } else if (i == ng8Var.n) {
            yf8Var.a(jh6.M0(2131744943, null), 0, ng8Var.N);
        }
    }

    private final void J(zf9 zf9Var, int i) {
        boolean Q0;
        vg8 vg8Var = (vg8) this.e;
        lt6 lt6Var = vg8Var.K;
        ArrayList arrayList = vg8Var.n;
        ArrayList arrayList2 = vg8Var.c;
        HashMap hashMap = vg8Var.b;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            of8 of8Var = (of8) view;
            of8Var.setItemSize(vg8Var.S);
            lf0 imageView = of8Var.getImageView();
            of8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (lt6Var != null) {
                vt6 vt6Var = (vt6) lt6Var.e.get(i);
                of8Var.e(vt6Var, arrayList2.size() > 1, true, false, false);
                int i3 = vt6Var.C;
                of8Var.c(vg8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(vt6Var.I);
            } else {
                zt6 zt6Var = (zt6) vg8Var.f.get(i);
                of8Var.f(zt6Var);
                of8Var.getVideoInfoContainer().setVisibility(4);
                of8Var.c(vg8Var.e ? arrayList2.indexOf(zt6Var.B) : -1, hashMap.containsKey(zt6Var.B), false);
                Q0 = PhotoViewer.Q0(zt6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            of8Var.getCheckBox().setVisibility((vg8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = vg8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            vt6 vt6Var2 = (vt6) lt6Var.e.get(i);
            wma wmaVar = (wma) view;
            wmaVar.setPhotoEntry(vt6Var2);
            wmaVar.b(hashMap.containsKey(Integer.valueOf(vt6Var2.C)), false);
            wmaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            btb btbVar = (btb) view;
            if (i < arrayList.size()) {
                btbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                btbVar.o(R.drawable.msg_clear_recent, jh6.M0(2131752026, null), false);
            }
        }
    }

    private final void K(zf9 zf9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        ah8 ah8Var = (ah8) zf9Var.a;
        int M = am.M(85.0f);
        int M2 = i != 0 ? am.M(6.0f) : 0;
        ah8Var.f = M;
        mi2 mi2Var = ah8Var.c;
        lf0 lf0Var = ah8Var.a;
        zg8 zg8Var = ah8Var.e;
        ah8Var.h = M2;
        ((FrameLayout.LayoutParams) ah8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) lf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) zg8Var.getLayoutParams()).rightMargin = M2;
        lf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof vt6)) {
            if (obj instanceof zt6) {
                zt6 zt6Var = (zt6) obj;
                ah8Var.setTag(zt6Var);
                ah8Var.setImage(zt6Var);
                zg8Var.setVisibility(4);
                mi2Var.a.f(-1, true, false);
                mi2Var.setVisibility(0);
                return;
            }
            return;
        }
        vt6 vt6Var = (vt6) obj;
        int i2 = vt6Var.C;
        ah8Var.setTag(vt6Var);
        zg8Var.setVisibility(4);
        String str = vt6Var.c;
        if (str != null) {
            lf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (vt6Var.I != null) {
            lf0Var.s(vt6Var.J, vt6Var.K, true);
            if (!vt6Var.b || vt6Var.d()) {
                StringBuilder m = gp9.m(i2, "thumb://", ":");
                m.append(vt6Var.I);
                lf0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                zg8Var.setVisibility(0);
                ah8Var.d.setText(am.h0(vt6Var.E, false, false));
                lf0Var.p("vthumb://" + i2 + ":" + vt6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            lf0Var.setImageResource(R.drawable.nophotos);
        }
        mi2Var.a.f(-1, true, false);
        mi2Var.setVisibility(0);
    }

    private final void L(zf9 zf9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        switch (i4) {
            case 1:
                avb avbVar = (avb) view;
                hxb.X(avbVar.getTextView(), jwb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    avbVar.b(jh6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    hxb.X(avbVar.getTextView(), jwb.p7, null);
                    avbVar.b(jh6.M0(2131751539, null), false);
                    break;
                }
                break;
            case 2:
                yk5 yk5Var = (yk5) view;
                if (i == proxyListActivity.h) {
                    yk5Var.setText(jh6.M0(2131746263, null));
                    break;
                }
                break;
            case 3:
                ftb ftbVar = (ftb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    ftbVar.f(jh6.M0(2131743357, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    ftbVar.f(jh6.M0(2131743359, null), uma.V0, true);
                    break;
                }
                break;
            case 4:
                rtb rtbVar = (rtb) view;
                if (i == proxyListActivity.y) {
                    rtbVar.setText(jh6.M0(2131746261, null));
                    break;
                }
                break;
            case 5:
                i59 i59Var = (i59) view;
                tma tmaVar = (tma) arrayList2.get(i - proxyListActivity.n);
                i59Var.setProxy(tmaVar);
                i59Var.setChecked(uma.w1 == tmaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                i59Var.h = contains;
                i59Var.f.a(contains, false);
                i59Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    eva evaVar = (eva) view;
                    ArrayList arrayList3 = new ArrayList(j59.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = jh6.a0(null, null, 2131746260, arrayList3.get(i5));
                    }
                    evaVar.setCallback(new dc8((byte) 13));
                    evaVar.b(uma.W0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(zf9 zf9Var, int i) {
        inb inbVar = (inb) zf9Var.a;
        jnb jnbVar = (jnb) this.d;
        ArrayList arrayList = jnbVar.x;
        String str = arrayList == null ? null : ((nx6) arrayList.get(i)).a;
        int direction = jnbVar.getDirection();
        int i2 = inb.h;
        inbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            inbVar.setImageDrawable(ay3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = inbVar.b;
                if (!(drawable instanceof pm) || ((pm) drawable).h() != parseLong) {
                    inbVar.setImageDrawable(pm.m(djc.t0, parseLong, null, inbVar.f.d()));
                }
            } catch (Exception unused) {
                inbVar.setImageDrawable(null);
            }
        }
        if (inbVar.d != direction) {
            inbVar.d = direction;
            inbVar.requestLayout();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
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
                int b2 = zf9Var.b();
                v82 v82Var = (v82) obj;
                if (b2 == v82Var.G0 || b2 == v82Var.S0 || b2 == v82Var.N0 || b2 == v82Var.R0 || b2 == v82Var.O0 || b2 == v82Var.T0 || b2 == v82Var.P0 || b2 == v82Var.Q0 || b2 == v82Var.U0 || b2 == v82Var.V0 || b2 == v82Var.Z0.b || b2 == v82Var.Y0.b || b2 == v82Var.X0) {
                    break;
                }
                break;
            case 1:
                int b3 = zf9Var.b();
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
                int b4 = zf9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s) {
                    i5 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b4 != i5 && b4 != dataSettingsActivity.w) {
                        i6 = dataSettingsActivity.proxyRow;
                        if (b4 != i6) {
                            i7 = dataSettingsActivity.clearDraftsRow;
                            if (b4 != i7 && b4 != dataSettingsActivity.F && b4 != dataSettingsActivity.E && b4 != dataSettingsActivity.G && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.L && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.n) {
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
                if (zr8.G(3)[zf9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = zf9Var.b();
                qn6 qn6Var = (qn6) obj;
                if (b5 == qn6Var.c || b5 == qn6Var.d || b5 == qn6Var.e || b5 == qn6Var.f || b5 == qn6Var.h || b5 == qn6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = zf9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.E && b6 != notificationsSettingsActivity.F && b6 != notificationsSettingsActivity.L && b6 != notificationsSettingsActivity.N && b6 != notificationsSettingsActivity.T && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.M && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.G && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.U && b6 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 8:
                int b7 = zf9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i12 = passcodeActivity.fingerprintRow;
                if (b7 != i12) {
                    i13 = passcodeActivity.autoLockRow;
                    if (b7 != i13 && b7 != passcodeActivity.O) {
                        i14 = passcodeActivity.changePasscodeRow;
                        if (b7 != i14) {
                            i15 = passcodeActivity.disablePasscodeRow;
                            if (b7 != i15 && b7 != passcodeActivity.K && b7 != passcodeActivity.L) {
                            }
                        }
                    }
                }
                break;
            case 11:
                vg8 vg8Var = (vg8) obj;
                if (vg8Var.K == null) {
                    if (TextUtils.isEmpty(vg8Var.w)) {
                        if (zf9Var.f != 3) {
                        }
                    } else if (zf9Var.b() >= vg8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = zf9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (zf9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (zf9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        qta qtaVar;
        qta qtaVar2;
        qta qtaVar3;
        qta qtaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        qtaVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = qtaVar.M();
        if (size <= 0) {
            if (M) {
                qtaVar2 = ((e) proxyListActivity).simpleActionBar;
                qtaVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        qtaVar3 = ((e) proxyListActivity).simpleActionBar;
        qtaVar3.Z(size, M);
        if (M) {
            return;
        }
        qtaVar4 = ((e) proxyListActivity).simpleActionBar;
        qtaVar4.g0();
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

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        tma tmaVar = (tma) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(tmaVar)) {
            arrayList.remove(tmaVar);
        } else {
            arrayList.add(tmaVar);
        }
        h(i, 1);
        E();
    }

    @Override // df9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((v82) obj).c1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).U;
            case 3:
                return ((rj4) obj).h.size();
            case 4:
                int size = ((mk4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((so4) obj).F.size();
            case 6:
                return ((qn6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                if (((hf8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((ng8) obj).G;
            case 11:
                vg8 vg8Var = (vg8) obj;
                ArrayList arrayList = vg8Var.n;
                ArrayList arrayList2 = vg8Var.f;
                lt6 lt6Var = vg8Var.K;
                if (lt6Var != null) {
                    return lt6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!vg8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(vg8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                uk8 uk8Var = photoViewer.d;
                if (uk8Var == null || uk8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return dj6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((jnb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((brc) obj).h.size();
        }
    }

    @Override // df9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((rj4) obj).m0.get(i);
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
                return ((tma) proxyListActivity.G.get(i - r2)).hashCode();
            case 15:
                if (((jnb) this.d).x == null) {
                    return 0L;
                }
                return ((nx6) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((yqc) ((brc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // df9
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
                v82 v82Var = (v82) obj;
                if (i == v82Var.N0 || i == v82Var.R0 || i == v82Var.S0 || i == v82Var.O0 || i == v82Var.P0 || i == v82Var.Q0 || i == v82Var.T0 || i == v82Var.Y0.b || i == v82Var.Z0.b) {
                    return 10;
                }
                if (i == v82Var.x0 || i == v82Var.E0 || i == v82Var.I0 || i == v82Var.A0) {
                    return 0;
                }
                if (i == v82Var.D0) {
                    return 1;
                }
                if (i == v82Var.H0 || i == v82Var.J0 || i == v82Var.C0 || i == v82Var.W0) {
                    return 2;
                }
                if (i == v82Var.G0 || i == v82Var.U0 || i == v82Var.X0) {
                    return 3;
                }
                if (i == v82Var.y0) {
                    return 4;
                }
                if (i == v82Var.z0) {
                    return 11;
                }
                if (i == v82Var.B0) {
                    return 7;
                }
                if (i == v82Var.K0 || i == v82Var.L0 || i == v82Var.V0) {
                    return 6;
                }
                if (i == v82Var.M0) {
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
            case 3:
            case 4:
                return 0;
            case 5:
                return zr8.F(((ko4) ((so4) obj).F.get(i)).b);
            case 6:
                qn6 qn6Var = (qn6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == qn6Var.c || i == qn6Var.d || i == qn6Var.e || i == qn6Var.f || i == qn6Var.h) {
                    return 1;
                }
                if (i == qn6Var.n) {
                    return 2;
                }
                return i != qn6Var.r ? 4 : 3;
            case 7:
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
            case 8:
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
            case 9:
                return 0;
            case 10:
                ng8 ng8Var = (ng8) obj;
                return (i == ng8Var.E || i == ng8Var.F) ? 1 : 0;
            case 11:
                vg8 vg8Var = (vg8) obj;
                ArrayList arrayList = vg8Var.f;
                if (vg8Var.Z) {
                    return 2;
                }
                if (vg8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i == vg8Var.n.size() ? 4 : 3;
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        ts3 o;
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
        ts3 o2;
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
        btb btbVar;
        int i32;
        TextView textView;
        arc arcVar;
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
                v82 v82Var = (v82) obj2;
                boolean z8 = v82Var.q0;
                klc klcVar = v82Var.Y0;
                klc klcVar2 = v82Var.Z0;
                ewb ewbVar = v82Var.c;
                boolean z9 = v82Var.J;
                int i35 = zf9Var.f;
                View view = zf9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        op8 op8Var = (op8) view;
                                        op8Var.setDivider(false);
                                        if (i == v82Var.N0) {
                                            op8Var.a(jh6.M0(2131746782, null), jh6.M0(2131746781, null), br5.c, R.drawable.filled_poll_view_24, !v82Var.m0);
                                        } else {
                                            if (i == v82Var.R0) {
                                                op8Var.a(jh6.M0(2131746807, null), jh6.M0(2131746806, null), br5.f, R.drawable.filled_poll_multiple_24, v82Var.n0);
                                            } else if (i == v82Var.P0) {
                                                op8Var.a(jh6.M0(2131746805, null), jh6.M0(2131746804, null), br5.w, R.drawable.filled_poll_revote_24, v82Var.g0);
                                            } else if (i == v82Var.O0) {
                                                op8Var.a(jh6.M0(2131746809, null), jh6.M0(2131746808, null), br5.s, R.drawable.filled_poll_add_24, v82Var.i0);
                                            } else if (i == v82Var.Q0) {
                                                op8Var.a(jh6.M0(2131746780, null), jh6.M0(2131746779, null), br5.h, R.drawable.filled_poll_shuffle_24, v82Var.h0);
                                            } else if (i == v82Var.S0) {
                                                op8Var.a(jh6.M0(2131746784, null), jh6.M0(2131746783, null), br5.n, R.drawable.filled_poll_correct_24, v82Var.o0);
                                            } else if (i == klcVar2.b) {
                                                op8Var.a(jh6.M0(2131746795, null), jh6.M0(2131746794, null), br5.e, R.drawable.filled_location, klcVar2.a);
                                            } else if (i == klcVar.b) {
                                                op8Var.a(jh6.M0(2131746787, null), jh6.M0(2131746786, null), br5.d, R.drawable.msg_folders_groups, klcVar.a);
                                            } else if (i == v82Var.T0) {
                                                op8Var.a(jh6.M0(2131746793, null), jh6.M0(2131746792, null), br5.r, R.drawable.filled_poll_deadline_24, (v82Var.j0 == 0 && v82Var.k0 == 0) ? false : true);
                                                op8Var = op8Var;
                                                op8Var.setDivider((v82Var.j0 == 0 && v82Var.k0 == 0) ? false : true);
                                            }
                                            op8Var = op8Var;
                                        }
                                        if (i == v82Var.S0) {
                                            op8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == v82Var.O0) {
                                            Switch checkBox = op8Var.getCheckBox();
                                            if (!v82Var.o0 && !v82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            op8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                btb btbVar2 = (btb) view;
                                if (i == v82Var.X0) {
                                    String M04 = jh6.M0(2131746803, null);
                                    ArrayList arrayList = v82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        i0 = jh6.M0(2131745467, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? jh6.i0(2131750475, (String) arrayList.get(0)) : jh6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    btbVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == v82Var.U0) {
                                    v82Var.i0(btbVar2, false);
                                    break;
                                } else {
                                    btbVar2.g(-1, jwb.Xl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int w0 = jwb.w0(jwb.N6, ewbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(w0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.k7, ewbVar), mode));
                                    v82Var.A1 = drawable;
                                    v82Var.B1 = drawable2;
                                    btbVar2.p(jh6.M0(z9 ? 2131743640 : 2131754464, null), new zo2(drawable, drawable2), false);
                                    btbVar2.y = 20;
                                    btbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            rtb rtbVar = (rtb) view;
                            rtbVar.setFixedSize(0);
                            new zo2(new ColorDrawable(jwb.w0(jwb.a7, ewbVar)), jwb.X0(context, R.drawable.greydivider_bottom, jwb.b7)).x = true;
                            if (i == v82Var.C0) {
                                rtbVar.setText(jh6.M0(2131754465, null));
                                break;
                            } else if (i == v82Var.J0) {
                                rtbVar.setFixedSize(12);
                                rtbVar.setText(null);
                                break;
                            } else {
                                int i36 = v82Var.V - v82Var.b0;
                                if (i36 <= 0) {
                                    rtbVar.setText(jh6.M0(z9 ? 2131743680 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    rtbVar.setText(jh6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == v82Var.W0) {
                                    rtbVar.setText(jh6.M0(2131746796, null));
                                    break;
                                } else {
                                    rtbVar.setText(jh6.a0(null, null, 2131754463, jh6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        ftb ftbVar = (ftb) view;
                        if (i == v82Var.K0) {
                            ftbVar.f(jh6.M0(2131743665, null), v82Var.r0, v82Var.L0 != -1);
                            ftbVar.e(null, true);
                            break;
                        } else if (i == v82Var.L0) {
                            ftbVar.f(jh6.M0(2131743664, null), v82Var.s0, false);
                            ftbVar.e(null, true);
                            break;
                        } else if (i == v82Var.V0) {
                            ftbVar.f(jh6.M0(2131746797, null), v82Var.l0, false);
                            ftbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    yk5 yk5Var = (yk5) view;
                    if (i == v82Var.x0) {
                        yk5Var.getTextView().setGravity(19);
                        yk5Var.setText(jh6.M0(z9 ? 2131743626 : 2131746823, null));
                        break;
                    } else if (i == v82Var.A0) {
                        yk5Var.getTextView().setGravity(19);
                        yk5Var.setText(jh6.M0(2131754466, null));
                        break;
                    } else {
                        yk5Var.getTextView().setGravity((jh6.a0 ? 5 : 3) | 16);
                        if (i == v82Var.E0) {
                            if (z8) {
                                yk5Var.setText(jh6.M0(2131746105, null));
                                break;
                            } else {
                                yk5Var.setText(jh6.M0(z9 ? 2131743644 : 2131754231, null));
                                break;
                            }
                        } else if (i == v82Var.I0) {
                            yk5Var.setText(jh6.M0(2131745145, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                ts3 ts3Var = dataAutoDownloadActivity.H;
                int i38 = zf9Var.f;
                View view2 = zf9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    rtb rtbVar2 = (rtb) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        rtbVar2.setText(jh6.M0(2131753829, null));
                                        rtbVar2.setFixedSize(0);
                                        rtbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                rtbVar2.setText(jh6.M0(2131753809, null));
                                            } else if (i37 == 1) {
                                                rtbVar2.setText(jh6.M0(2131753804, null));
                                            } else if (i37 == 2) {
                                                rtbVar2.setText(jh6.M0(2131753807, null));
                                            }
                                            rtbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            rtbVar2.setText(null);
                                            rtbVar2.setFixedSize(12);
                                            rtbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                cw7 cw7Var = (cw7) view2;
                                cw7Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = jh6.M0(2131753803, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = jh6.M0(2131753792, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = jh6.M0(2131753795, null);
                                            cw7Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = jh6.M0(2131753824, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = us3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = us3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = us3.q(i7).o();
                                }
                                long j = o.b[us3.x(i6)];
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
                                                    sb.append(jh6.M0(2131753827, null));
                                                } else if (i39 == 1) {
                                                    sb.append(jh6.M0(2131753800, null));
                                                } else if (i39 == 2) {
                                                    sb.append(jh6.M0(2131753821, null));
                                                } else if (i39 == 3) {
                                                    sb.append(jh6.M0(2131753828, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(jh6.M0(2131753812, null));
                                            } else {
                                                sb.append(jh6.a0("AutoDownloadUpToOnAllChats", null, 2131753793, am.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(jh6.M0(2131753814, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(jh6.a0("AutoDownloadOnFor", null, 2131753811, sb.toString())) : new StringBuilder(jh6.a0("AutoDownloadOnUpToFor", null, 2131753806, am.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(jh6.a0("AutoDownloadOn", null, 2131753813, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(jh6.a0("AutoDownloadOff", null, 2131753814, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    cw7Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                cw7Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.s0((eva) view2);
                            break;
                        }
                    } else {
                        yk5 yk5Var2 = (yk5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            yk5Var2.setText(jh6.M0(2131753825, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            yk5Var2.setText(jh6.M0(2131753794, null));
                            break;
                        }
                    }
                } else {
                    ftb ftbVar2 = (ftb) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        ftbVar2.setDrawCheckRipple(true);
                        ftbVar2.f(jh6.M0(2131753816, null), ts3Var.g, false);
                        ftbVar2.setTag(Integer.valueOf(ts3Var.g ? jwb.f6 : jwb.e6));
                        hxb.h(ts3Var.g ? jwb.f6 : jwb.e6, null, ftbVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = zf9Var.f;
                View view3 = zf9Var.a;
                switch (i40) {
                    case 1:
                        avb avbVar = (avb) view3;
                        avbVar.setCanDisable(false);
                        hxb.X(avbVar.getTextView(), jwb.G6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            avbVar.setIcon(0);
                            int i41 = li7.e1().getInt("VoipDataSaving", gtc.c());
                            avbVar.c(jh6.M0(2131742800, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : jh6.M0(2131743367, null) : jh6.M0(2131743370, null) : jh6.M0(2131743368, null) : jh6.M0(2131743369, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                avbVar.setIcon(0);
                                avbVar.b(jh6.M0(2131746259, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    avbVar.setIcon(0);
                                    avbVar.setCanDisable(true);
                                    hxb.X(avbVar.getTextView(), jwb.p7, null);
                                    avbVar.b(jh6.M0(2131745766, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        avbVar.setIcon(0);
                                        avbVar.b(jh6.M0(2131746501, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        yk5 yk5Var3 = (yk5) view3;
                        if (i == dataSettingsActivity.d) {
                            yk5Var3.setText(jh6.M0(2131753753, null));
                            break;
                        } else if (i == 0) {
                            yk5Var3.setText(jh6.M0(2131751635, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            yk5Var3.setText(jh6.M0(2131752571, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            yk5Var3.setText(jh6.M0(2131746269, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            yk5Var3.setText(jh6.M0(2131744010, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            yk5Var3.setText(jh6.M0(2131753750, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            yk5Var3.setText(jh6.M0(2131745574, null));
                            break;
                        }
                        break;
                    case 3:
                        ftb ftbVar3 = (ftb) view3;
                        if (i == dataSettingsActivity.E) {
                            ftbVar3.f(jh6.M0(2131751103, null), uma.w0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                ftbVar3.f("(beta only) Show MKV as Video", uma.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                ftbVar3.f("(beta only) Stream All Videos", uma.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = jh6.M0(2131753751, null);
                                boolean z11 = uma.a;
                                ftbVar3.f(M05, ae6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = jh6.M0(2131753749, null);
                                boolean z12 = uma.a;
                                ftbVar3.f(M06, ae6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        rtb rtbVar3 = (rtb) view3;
                        if (i == dataSettingsActivity.I) {
                            rtbVar3.setText(jh6.M0(2131751117, null));
                            break;
                        }
                        break;
                    case 5:
                        cw7 cw7Var2 = (cw7) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = jh6.M0(2131745575, null);
                            y0a y0aVar = k7f.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = y0aVar.c(i31);
                            a = k7f.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = jh6.M0(2131745582, null);
                                y0a y0aVar2 = k7f.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = y0aVar2.c(i30);
                                a = k7f.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = jh6.M0(2131745584, null);
                                    y0a y0aVar3 = k7f.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = y0aVar3.c(i29);
                                    z3 = k7f.c.a();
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
                                                    sb2.append(jh6.M0(2131747859, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(jh6.M0(2131753802, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(jh6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", am.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(jh6.M0(2131753823, null));
                                                        sb2.append(String.format(" (%1$s)", am.j0(jArr[us3.x(8)], true, false)));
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
                                    cw7Var2.setAnimationsEnabled(true);
                                    cw7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = jh6.M0(2131742361, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = us3.q(i27).N.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = us3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = jh6.M0(2131742363, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = us3.q(i25).O.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = us3.q(i26).p();
                                    } else {
                                        M02 = jh6.M0(2131742362, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = us3.q(i22).P.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = us3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        cw7Var2.setAnimationsEnabled(true);
                                        cw7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    cw7Var2.setAnimationsEnabled(true);
                                    cw7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        cw7Var2.setAnimationsEnabled(true);
                        cw7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        btb btbVar3 = (btb) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                btbVar3.r(jh6.M0(2131744392, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                btbVar = btbVar3;
                                btbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                btbVar = btbVar3;
                                String M07 = jh6.M0(2131744392, null);
                                long j2 = dataSettingsActivity.Y;
                                btbVar.r(M07, j2 <= 0 ? "" : am.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                btbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            btbVar = btbVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                gab c4 = gab.c(i32);
                                btbVar.r(jh6.M0(2131748025, null), am.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(uma.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(uma.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    btbVar.r(jh6.M0(2131744396, null), jh6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748918 : 2131745496, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                btbVar = btbVar;
                            }
                        }
                        btbVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                pj4 pj4Var = (pj4) zf9Var.a;
                int id = pj4Var.b != null ? pj4Var.getId() : -1;
                nj4 nj4Var = (nj4) ((rj4) obj2).h.get(i);
                pj4Var.b = nj4Var;
                pj4Var.e = i;
                pj4Var.setContentDescription(nj4Var.b);
                pj4Var.requestLayout();
                boolean z18 = pj4Var.n;
                nj4 nj4Var2 = pj4Var.b;
                if (z18 != (nj4Var2 != null && nj4Var2.g)) {
                    an.release(pj4Var, pj4Var.r);
                    an.release(pj4Var, pj4Var.P);
                    an.release(pj4Var, pj4Var.R);
                    an.release(pj4Var, pj4Var.T);
                    if (pj4Var.m0) {
                        pj4Var.r = an.update(pj4Var.b.g ? 26 : 0, pj4Var, pj4Var.r, pj4Var.s);
                        pj4Var.P = an.update(pj4Var.b.g ? 26 : 0, pj4Var, pj4Var.P, pj4Var.Q);
                        pj4Var.R = an.update(pj4Var.b.g ? 26 : 0, pj4Var, pj4Var.R, pj4Var.S);
                        pj4Var.T = an.update(pj4Var.b.g ? 26 : 0, pj4Var, pj4Var.T, pj4Var.U);
                    }
                    pj4Var.n = pj4Var.b.g;
                }
                if (id != pj4Var.getId()) {
                    pj4Var.l0 = pj4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                py0 py0Var = (py0) zf9Var.a;
                mk4 mk4Var = (mk4) obj2;
                ArrayList arrayList2 = mk4Var.r1;
                ArrayList arrayList3 = mk4Var.q1;
                if (i < arrayList3.size()) {
                    hxb.s(py0Var.getImageView(), jwb.J5, null, PorterDuff.Mode.MULTIPLY);
                    qh7 qh7Var = (qh7) arrayList3.get(i);
                    hxb.X(py0Var.getTextView(), jwb.j5, null);
                    int i44 = qh7Var.g;
                    int i45 = li7.x5;
                    int i46 = i44 & 31;
                    py0Var.a(ca7.D5(ay3.m(qh7Var.b, py0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), qh7Var.c, py0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new yq4(mk4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, qh7Var.m), false);
                    py0Var.getTextView().setEmojiColor(jwb.w0(jwb.Di, mk4Var.H0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!qh7Var.a(k5.a(mk4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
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
                    int i48 = jwb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    hxb.x(imageView, drawable3, i48, null, mode2);
                    hxb.x(py0Var.getImageView(), drawable4, jwb.k7, null, mode2);
                    zo2 zo2Var = new zo2(drawable3, drawable4);
                    hxb.X(py0Var.getTextView(), jwb.q6, null);
                    py0Var.a(jh6.M0(2131751675, null), 0, zo2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = zf9Var.a;
                ko4 ko4Var = (ko4) ((so4) obj2).F.get(i);
                int i49 = ko4Var.b;
                ro roVar = ko4Var.f;
                String str2 = ko4Var.a;
                int F = zr8.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            ro4 ro4Var = (ro4) view4;
                            ro4Var.f = str2.toString();
                            ro4Var.d = ((Float) roVar.get(null)).floatValue();
                            ro4Var.b = ko4Var.d;
                            ro4Var.c = ko4Var.e;
                            ro4Var.e = roVar;
                            ro4Var.invalidate();
                            break;
                        }
                    } else {
                        yk5 yk5Var4 = (yk5) view4;
                        yk5Var4.setTextColor(jwb.x0(null, jwb.L6, false));
                        yk5Var4.setText(str2);
                        break;
                    }
                } else {
                    ld ldVar = (ld) view4;
                    ldVar.setTextColor(jwb.x0(null, jwb.j5, false));
                    ldVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                qn6 qn6Var = (qn6) obj2;
                int i50 = zf9Var.f;
                View view5 = zf9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                rtb rtbVar4 = (rtb) view5;
                                if (i == qn6Var.s) {
                                    rtbVar4.setText(jh6.M0(2131748469, null));
                                    break;
                                }
                            }
                        } else {
                            avb avbVar2 = (avb) view5;
                            if (i == qn6Var.r) {
                                hxb.X(avbVar2.getTextView(), jwb.p7, null);
                                avbVar2.b(jh6.M0(2131748468, null), false);
                                break;
                            }
                        }
                    } else {
                        mtb mtbVar = (mtb) view5;
                        if (i == qn6Var.c) {
                            mtbVar.b(R.drawable.msg_contact_add, jh6.M0(2131754461, null), jh6.M0(2131754460, null), true);
                            break;
                        } else if (i == qn6Var.d) {
                            mtbVar.b(R.drawable.msg_permissions, jh6.M0(2131745171, null), jh6.M0(2131745170, null), true);
                            break;
                        } else if (i == qn6Var.e) {
                            mtbVar.b(R.drawable.msg_clearcache, jh6.M0(2131752057, null), jh6.M0(2131752053, null), true);
                            break;
                        } else if (i == qn6Var.f) {
                            mtbVar.b(R.drawable.msg_newphone, jh6.M0(2131752512, null), jh6.M0(2131752511, null), true);
                            break;
                        } else if (i == qn6Var.h) {
                            mtbVar.b(R.drawable.msg_help, jh6.M0(2131751742, null), jh6.M0(2131751741, null), false);
                            break;
                        }
                    }
                } else {
                    yk5 yk5Var5 = (yk5) view5;
                    if (i == 0) {
                        yk5Var5.setText(jh6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 7:
                G(zf9Var, i);
                break;
            case 8:
                H(zf9Var, i);
                break;
            case 9:
                yg8 yg8Var = (yg8) zf9Var.a;
                hf8 hf8Var = (hf8) obj2;
                yg8Var.setAlbumsCount(hf8Var.n);
                while (true) {
                    byte b2 = hf8Var.n;
                    if (i33 >= b2) {
                        yg8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < hf8Var.d.size()) {
                            yg8Var.a(i33, (lt6) hf8Var.d.get(i51));
                        } else {
                            yg8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(zf9Var, i);
                break;
            case 11:
                J(zf9Var, i);
                break;
            case 12:
                K(zf9Var, i);
                break;
            case 13:
                L(zf9Var, i);
                break;
            case 14:
                bsa bsaVar = (bsa) obj2;
                int i52 = zf9Var.f;
                if (i52 == 0) {
                    ((yra) zf9Var.a).setDialog(bsa.y0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = bsaVar.k1) != null) {
                    textView.setText(jh6.a0("SharingLiveLocationTitle", null, 2131745042, jh6.G(dj6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(zf9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (zf9Var.f == 0) {
                    xh3 xh3Var = (xh3) zf9Var.a;
                    xh3Var.s2 = i != arrayList4.size() - 1;
                    xh3Var.setDialog((sh3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                zqc zqcVar = (zqc) zf9Var.a;
                brc brcVar = (brc) obj2;
                yqc yqcVar = (yqc) brcVar.h.get(i);
                zqcVar.a = yqcVar;
                zqcVar.setContentDescription(yqcVar.b);
                zqcVar.setAlpha(1.0f);
                zqcVar.requestLayout();
                if (brcVar.n0 && (arcVar = brcVar.E) != null && arcVar.t(i)) {
                    z5 = true;
                }
                zqcVar.setReordering(z5);
                break;
        }
    }

    @Override // df9
    public final void u(zf9 zf9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = zf9Var.f;
                View view = zf9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    i59 i59Var = (i59) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != i59Var.h) {
                        i59Var.h = contains;
                        i59Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        i59Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (zf9Var.f != 3 || !list.contains(0)) {
                    t(zf9Var, i);
                    break;
                } else {
                    ftb ftbVar = (ftb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            ftbVar.setChecked(uma.V0);
                            break;
                        }
                    } else {
                        ftbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.u(zf9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [o82] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        int i2;
        View yk5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout;
        View view3;
        View yk5Var2;
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        ewb ewbVar4;
        ewb ewbVar5;
        View ftbVar;
        xf8 xf8Var;
        ViewGroup viewGroup2;
        View mkaVar;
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
                v82 v82Var = (v82) obj;
                boolean z = v82Var.J;
                ewb ewbVar6 = v82Var.c;
                switch (i) {
                    case 0:
                        i2 = -1;
                        yk5Var = new yk5((Context) obj2, jwb.L6, 21, 15, false, v82Var.c);
                        break;
                    case 1:
                        i2 = -1;
                        View mkaVar2 = new mka(context, (gp9) null);
                        new zo2(new ColorDrawable(jwb.w0(jwb.a7, ewbVar6)), jwb.X0(context, R.drawable.greydivider, jwb.b7)).x = true;
                        yk5Var = mkaVar2;
                        break;
                    case 2:
                        i3 = -1;
                        view = new rtb(context, ewbVar6);
                        i2 = i3;
                        yk5Var = view;
                        break;
                    case 3:
                        i3 = -1;
                        view = new btb(context, ewbVar6);
                        i2 = i3;
                        yk5Var = view;
                        break;
                    case 4:
                    case 11:
                        i3 = -1;
                        p82 p82Var = new p82(this, (Context) obj2, v82Var.U ? 1 : 0, v82Var.c, i);
                        if (i == 11 && !z) {
                            p82Var.setTextRight(98);
                            po8 b6 = p82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b6.setOnClickListener(new View.OnClickListener(this) { // from class: o82
                                public final /* synthetic */ t82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b7 = z2;
                                    t82 t82Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((v82) t82Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((v82) t82Var.e).s0(-3);
                                            break;
                                        default:
                                            ((v82) t82Var.e).l0(view4, (qp8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        p82Var.e();
                        p82Var.setIconsColor(jwb.o7);
                        p82Var.c(new q82(this, p82Var, i));
                        view = p82Var;
                        i2 = i3;
                        yk5Var = view;
                        break;
                    case 5:
                    default:
                        i3 = -1;
                        s82 s82Var = new s82(this, (Context) obj2, v82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: o82
                            public final /* synthetic */ t82 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b7 = b4;
                                t82 t82Var = this.b;
                                switch (b7) {
                                    case 0:
                                        ((v82) t82Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((v82) t82Var.e).s0(-3);
                                        break;
                                    default:
                                        ((v82) t82Var.e).l0(view4, (qp8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, v82Var.c);
                        if (!z) {
                            s82Var.setTextRight(ru7.V1);
                            s82Var.b().setOnClickListener(new cd1((Object) this, (Object) s82Var, (byte) 12));
                        }
                        int i4 = jwb.o7;
                        s82Var.setIconsColor(i4);
                        mi2 mi2Var = s82Var.r;
                        if (mi2Var != null) {
                            mi2Var.getCheckBoxBase().i(am.M(6.0f));
                            CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
                            float f = s82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        s82Var.getCheckBox().b(-1, i4, jwb.k7);
                        s82Var.c(new a00(this, s82Var, b4));
                        s82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = s82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new bg(this, s82Var, b4));
                        textView.setOnKeyListener(new y6(s82Var, b4));
                        view = s82Var;
                        i2 = i3;
                        yk5Var = view;
                        break;
                    case 6:
                        i3 = -1;
                        view = new ftb(context, ewbVar6);
                        i2 = i3;
                        yk5Var = view;
                        break;
                    case 7:
                        i3 = -1;
                        r82 r82Var = new r82(this, context, v82Var.U ? 1 : 0);
                        r82Var.e();
                        if (!z) {
                            r82Var.setTextRight(98);
                            r82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: o82
                                public final /* synthetic */ t82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b7 = b5;
                                    t82 t82Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((v82) t82Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((v82) t82Var.e).s0(-3);
                                            break;
                                        default:
                                            ((v82) t82Var.e).l0(view4, (qp8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        r82Var.setIconsColor(jwb.o7);
                        r82Var.c(new a00(this, r82Var, b5));
                        view = r82Var;
                        i2 = i3;
                        yk5Var = view;
                        break;
                    case 8:
                        i3 = -1;
                        View n82Var = new n82(context, false ? 1 : 0);
                        n82Var.setTag(-33024);
                        view = n82Var;
                        i2 = i3;
                        yk5Var = view;
                        break;
                    case 9:
                        i3 = -1;
                        View vbVar = new vb(b2, context, this);
                        vbVar.setTag(-33024);
                        view = vbVar;
                        i2 = i3;
                        yk5Var = view;
                        break;
                    case 10:
                        i3 = -1;
                        op8 op8Var = new op8(context, ewbVar6);
                        op8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = op8Var;
                        i2 = i3;
                        yk5Var = view;
                        break;
                }
                return xz6.h(yk5Var, yk5Var, i2, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    ftb ftbVar2 = new ftb(context2);
                    ftbVar2.d(jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
                    ftbVar2.setTypeface(am.o());
                    ftbVar2.setHeight(56);
                    view2 = ftbVar2;
                } else if (i == 1) {
                    view2 = new mka(context2, (gp9) null);
                } else if (i == 2) {
                    view2 = new yk5(context2);
                } else if (i != 3) {
                    view2 = i != 4 ? new rtb(context2) : new cw7(context2);
                } else {
                    eva evaVar = new eva(context2, null);
                    evaVar.setCallback(new lv2(this, (byte) 14));
                    view2 = evaVar;
                }
                return xz6.h(view2, view2, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View btbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new btb(context3) : new cw7(context3) : new rtb(context3) : new ftb(context3) : new yk5(context3, 22) : new avb(context3) : new mka(context3, (gp9) null);
                return xz6.h(btbVar, btbVar, -1, -2);
            case 3:
                return new ie9(new pj4((rj4) obj, (Context) obj2));
            case 4:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new lf9(-1, -2));
                return new ie9(py0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = zr8.F(zr8.G(3)[i]);
                if (F == 1) {
                    frameLayout = new yk5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new ld(launchActivity, null);
                } else {
                    ro4 ro4Var = new ro4(launchActivity);
                    ro4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    ro4Var.h = textPaint;
                    textPaint.setTextSize(am.M(16.0f));
                    l6a l6aVar = new l6a(launchActivity);
                    ro4Var.a = l6aVar;
                    l6aVar.setReportChanges(true);
                    l6aVar.setDelegate(new fj4(ro4Var, b4));
                    l6aVar.setImportantForAccessibility(2);
                    ro4Var.addView(l6aVar, b1f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = ro4Var;
                }
                frameLayout.setLayoutParams(new lf9(-1, -2));
                return new ie9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View yk5Var3 = new yk5(context4);
                    hxb.h(jwb.d6, null, yk5Var3);
                    view3 = yk5Var3;
                } else if (i == 1) {
                    mtb mtbVar = new mtb(context4);
                    mtbVar.setMultilineDetail(true);
                    hxb.h(jwb.d6, null, mtbVar);
                    view3 = mtbVar;
                } else if (i == 2) {
                    view3 = new mka(context4, (gp9) null);
                } else if (i != 3) {
                    view3 = new rtb(context4);
                } else {
                    View avbVar = new avb(context4);
                    hxb.h(jwb.d6, null, avbVar);
                    view3 = avbVar;
                }
                return xz6.h(view3, view3, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    ewbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    yk5Var2 = new yk5(context5, ewbVar);
                } else if (i == 1) {
                    ewbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    yk5Var2 = new ftb(context5, ewbVar2);
                } else if (i == 2) {
                    yk5Var2 = new mtb(context5);
                } else if (i == 3) {
                    ewbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    yk5Var2 = new cw7((Context) obj2, 21, 64, true, ewbVar3);
                } else if (i == 4) {
                    yk5Var2 = new mka(context5, (gp9) null);
                } else if (i != 5) {
                    ewbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    yk5Var2 = new rtb(context5, ewbVar5);
                } else {
                    ewbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    yk5Var2 = new avb(0, ewbVar4, context5);
                }
                return new ie9(yk5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    ftbVar = new ftb(context6);
                } else if (i == 1) {
                    ftbVar = new avb(context6);
                } else if (i == 3) {
                    ftbVar = new yk5(context6);
                } else if (i != 4) {
                    ftbVar = new rtb(context6);
                } else {
                    ftbVar = new c68(context6);
                    ftbVar.setTag(-33024);
                }
                return new ie9(ftbVar);
            case 9:
                Context context7 = (Context) obj2;
                yg8 yg8Var = new yg8(context7);
                yg8Var.e = new Paint();
                yg8Var.b = new lt6[4];
                yg8Var.a = new wg8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    yg8Var.a[i5] = new wg8(yg8Var, context7);
                    yg8Var.addView(yg8Var.a[i5]);
                    yg8Var.a[i5].setVisibility(4);
                    yg8Var.a[i5].setTag(Integer.valueOf(i5));
                    yg8Var.a[i5].setOnClickListener(new fb7(yg8Var, (byte) 18));
                }
                yg8Var.setDelegate(new e68(this, b3));
                return new ie9(yg8Var);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    ewb ewbVar7 = ((ng8) obj).J0;
                    yf8 yf8Var = new yf8(context8);
                    yf8Var.e = new ic7(yf8Var, r10);
                    TextView textView2 = new TextView(context8);
                    yf8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    yf8Var.addView(textView2, b1f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    yf8Var.b = textView3;
                    hxb.X(textView3, jwb.og, ewbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    yf8Var.addView(textView3, b1f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    ag8 ag8Var = new ag8(context8);
                    Paint paint = new Paint();
                    ag8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    ag8Var.b = paint2;
                    ag8Var.c = am.M(16.0f);
                    ag8Var.d = 0;
                    ag8Var.e = 0.0f;
                    ag8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    yf8Var.c = ag8Var;
                    yf8Var.addView(ag8Var, b1f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    yf8Var.setSeekBarDelegate(new e68((Object) this, (byte) 5));
                    xf8Var = yf8Var;
                } else {
                    xf8 xf8Var2 = new xf8(context8);
                    xf8Var2.setOnClickListener(new fb7(this, (byte) 16));
                    xf8Var = xf8Var2;
                }
                return new ie9(xf8Var);
            case 11:
                vg8 vg8Var = (vg8) obj;
                boolean z3 = vg8Var.s0;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    of8 of8Var = new of8(context9, null);
                    of8Var.setDelegate(new sg8(this));
                    of8Var.getCheckFrame().setVisibility(vg8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = of8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context9);
                    frameLayout3.setLayoutParams(new lf9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, b1f.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new wma(1, null, context9);
                } else if (i != 3) {
                    qr3 qr3Var = new qr3(context9, null);
                    qr3Var.setForceDarkTheme(z3);
                    viewGroup2 = qr3Var;
                } else {
                    btb btbVar2 = new btb(23, context9, true);
                    btbVar2.setLayoutParams(new lf9(-1, -2));
                    viewGroup2 = btbVar2;
                    if (z3) {
                        hxb.W(btbVar2.a, vg8Var.w0, null);
                        hxb.s(btbVar2.e, jwb.gh, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = btbVar2;
                    }
                }
                return new ie9(viewGroup2);
            case 12:
                Context context10 = (Context) obj2;
                ah8 ah8Var = new ah8(context10);
                ah8Var.setWillNotDraw(false);
                lf0 lf0Var = new lf0(context10);
                ah8Var.a = lf0Var;
                lf0Var.setRoundRadius(am.M(4.0f));
                ah8Var.addView(lf0Var, b1f.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context10);
                ah8Var.b = frameLayout4;
                ah8Var.addView(frameLayout4, b1f.e(42, 42, 53));
                zg8 zg8Var = new zg8(context10);
                ah8Var.e = zg8Var;
                zg8Var.setWillNotDraw(false);
                zg8Var.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
                ah8Var.addView(zg8Var, b1f.e(-1, 16, 83));
                zg8Var.addView(ah4.k(context10, R.drawable.ic_video), b1f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                ah8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                zg8Var.addView(textView4, b1f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                mi2 mi2Var2 = new mi2(24, null, context10);
                ah8Var.c = mi2Var2;
                mi2Var2.setDrawBackgroundAsArc(11);
                mi2Var2.b(jwb.W9, jwb.X9, jwb.V9);
                ah8Var.addView(mi2Var2, b1f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                mi2Var2.setVisibility(0);
                ah8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new fb7(this, (byte) 20));
                return new ie9(ah8Var);
            case 13:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    mkaVar = new mka(context11, (gp9) null);
                } else if (i == 1) {
                    mkaVar = new avb(context11);
                    hxb.h(jwb.d6, null, mkaVar);
                } else if (i == 2) {
                    mkaVar = new yk5(context11);
                    hxb.h(jwb.d6, null, mkaVar);
                } else if (i == 3) {
                    mkaVar = new ftb(context11);
                    hxb.h(jwb.d6, null, mkaVar);
                } else if (i == 4) {
                    mkaVar = new rtb(context11);
                } else if (i != 6) {
                    mkaVar = new i59((ProxyListActivity) obj, context11);
                    hxb.h(jwb.d6, null, mkaVar);
                } else {
                    mkaVar = new eva(context11, null);
                    hxb.h(jwb.d6, null, mkaVar);
                }
                return xz6.h(mkaVar, mkaVar, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                bsa bsaVar = (bsa) obj;
                if (i != 0) {
                    FrameLayout dz8Var = new dz8(context12, r10);
                    dz8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    bsaVar.k1 = textView5;
                    hxb.X(textView5, jwb.J5, bsaVar.H0);
                    bsaVar.k1.setTextSize(1, 14.0f);
                    bsaVar.k1.setGravity(17);
                    bsaVar.k1.setPadding(0, 0, 0, am.M(8.0f));
                    dz8Var.addView(bsaVar.k1, b1f.c(40.0f, -1));
                    frameLayout2 = dz8Var;
                } else {
                    frameLayout2 = new yra(54, bsaVar.H0, context12, false);
                }
                return new ie9(frameLayout2);
            case 15:
                return new ie9(new inb((jnb) obj, ((jnb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                View xh3Var = i == 0 ? new xh3(context13, false) : new og6(context13);
                xh3Var.setLayoutParams(new lf9(-1, -2));
                return new ie9(xh3Var);
            default:
                return new ie9(new zqc((brc) obj, (Context) obj2));
        }
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                v82 v82Var = (v82) obj;
                zo8 zo8Var = v82Var.z1;
                boolean z = v82Var.J;
                int i2 = zf9Var.f;
                View view = zf9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                qp8 qp8Var = (qp8) view;
                                qp8Var.setTag(1);
                                CharSequence charSequence = v82Var.e0;
                                qp8Var.o(charSequence != null ? charSequence : "", jh6.M0(2131754467, null), false);
                                qp8Var.setTag(null);
                                if (!z) {
                                    qp8Var.e.a(zo8Var.b(-3), false);
                                }
                                v82Var.w0(zf9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = zf9Var.b();
                            qp8 qp8Var2 = (qp8) view;
                            qp8Var2.setTag(1);
                            qp8Var2.a.a(v82Var.n0, false);
                            int i3 = b2 - v82Var.F0;
                            qp8Var2.o(v82Var.W[i3], jh6.M0(z ? 2131743627 : 2131747432, null), true);
                            qp8Var2.setTag(null);
                            if (v82Var.w0 == b2) {
                                EditTextBoldCursor textView = qp8Var2.getTextView();
                                textView.requestFocus();
                                v82Var.d.w(textView);
                                v82Var.w0 = -1;
                            }
                            if (!z) {
                                qp8Var2.e.a(zo8Var.b(i3), false);
                            }
                            v82Var.w0(b2, view);
                            break;
                        }
                    } else {
                        qp8 qp8Var3 = (qp8) view;
                        qp8Var3.setTag(1);
                        CharSequence charSequence2 = v82Var.d0;
                        qp8Var3.o(charSequence2 != null ? charSequence2 : "", jh6.M0(2131746107, null), false);
                        qp8Var3.setTag(null);
                        qp8Var3.e.a(zo8Var.b(-2), false);
                        v82Var.w0(zf9Var.b(), view);
                        break;
                    }
                } else {
                    qp8 qp8Var4 = (qp8) view;
                    qp8Var4.setTag(1);
                    CharSequence charSequence3 = v82Var.c0;
                    qp8Var4.o(charSequence3 != null ? charSequence3 : "", jh6.M0(z ? 2131743625 : 2131746106, null), true);
                    qp8Var4.setTag(null);
                    v82Var.w0(zf9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (zf9Var.f == 3) {
                    ftb ftbVar = (ftb) zf9Var.a;
                    int b3 = zf9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = uma.a;
                                            ftbVar.setChecked(ae6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = uma.a;
                                        ftbVar.setChecked(ae6.e(2048));
                                        break;
                                    }
                                } else {
                                    ftbVar.setChecked(uma.y0);
                                    break;
                                }
                            } else {
                                ftbVar.setChecked(uma.x0);
                                break;
                            }
                        } else {
                            ftbVar.setChecked(uma.w0);
                            break;
                        }
                    } else {
                        ftbVar.setChecked(uma.z0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (zf9Var.f == 3) {
                    ftb ftbVar2 = (ftb) zf9Var.a;
                    int b4 = zf9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            ftbVar2.setChecked(uma.V0);
                            break;
                        }
                    } else {
                        ftbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // df9
    public final void z(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                v82 v82Var = (v82) this.e;
                int i = zf9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((qp8) zf9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (v82Var.U) {
                            m82 m82Var = v82Var.O;
                            if (m82Var != null) {
                                m82Var.f();
                            }
                            v82Var.n0(true);
                        }
                        v82Var.s1 = null;
                        textView.clearFocus();
                        v82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public t82(so4 so4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = so4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ t82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public t82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
