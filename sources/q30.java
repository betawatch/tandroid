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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q30 extends sd9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public q30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        hh3 hh3Var = new hh3();
        hh3Var.a = ag6.M0(2131743765, null);
        hh3Var.b = ag6.M0(2131743757, null);
        hh3Var.c = (byte) 0;
        hh3Var.d = (byte) 0;
        hh3Var.e = true;
        hh3Var.f = false;
        hh3Var.g = (byte) 0;
        hh3Var.h = currentTimeMillis;
        hh3Var.i = false;
        hh3Var.j = false;
        hh3Var.k = 2;
        arrayList.add(hh3Var);
        hh3 hh3Var2 = new hh3();
        hh3Var2.a = ag6.M0(2131743764, null);
        hh3Var2.b = ag6.M0(2131743756, null);
        hh3Var2.c = (byte) 1;
        hh3Var2.d = (byte) 2;
        hh3Var2.e = false;
        hh3Var2.f = false;
        hh3Var2.g = (byte) 0;
        hh3Var2.h = currentTimeMillis - 3600;
        hh3Var2.i = false;
        hh3Var2.j = false;
        hh3Var2.k = -1;
        arrayList.add(hh3Var2);
        hh3 hh3Var3 = new hh3();
        hh3Var3.a = ag6.M0(2131743763, null);
        hh3Var3.b = ag6.M0(2131743755, null);
        hh3Var3.c = (byte) 2;
        hh3Var3.d = (byte) 3;
        hh3Var3.e = false;
        hh3Var3.f = true;
        hh3Var3.g = (byte) 0;
        hh3Var3.h = currentTimeMillis - 7200;
        hh3Var3.i = false;
        hh3Var3.j = true;
        hh3Var3.k = -1;
        arrayList.add(hh3Var3);
        hh3 hh3Var4 = new hh3();
        hh3Var4.a = ag6.M0(2131743762, null);
        hh3Var4.b = ag6.M0(2131743754, null);
        hh3Var4.c = (byte) 3;
        hh3Var4.d = (byte) 0;
        hh3Var4.e = false;
        hh3Var4.f = false;
        hh3Var4.g = (byte) 2;
        hh3Var4.h = currentTimeMillis - 10800;
        hh3Var4.i = false;
        hh3Var4.j = false;
        hh3Var4.k = -1;
        arrayList.add(hh3Var4);
        hh3 hh3Var5 = new hh3();
        hh3Var5.a = ag6.M0(2131743761, null);
        hh3Var5.b = ag6.M0(2131743753, null);
        hh3Var5.c = (byte) 4;
        hh3Var5.d = (byte) 0;
        hh3Var5.e = false;
        hh3Var5.f = false;
        hh3Var5.g = (byte) 1;
        hh3Var5.h = currentTimeMillis - 14400;
        hh3Var5.i = false;
        hh3Var5.j = false;
        hh3Var5.k = 2;
        arrayList.add(hh3Var5);
        hh3 hh3Var6 = new hh3();
        hh3Var6.a = ag6.M0(2131743760, null);
        hh3Var6.b = ag6.M0(2131743752, null);
        hh3Var6.c = (byte) 5;
        hh3Var6.d = (byte) 0;
        hh3Var6.e = false;
        hh3Var6.f = false;
        hh3Var6.g = (byte) 0;
        hh3Var6.h = currentTimeMillis - 18000;
        hh3Var6.i = false;
        hh3Var6.j = false;
        hh3Var6.k = -1;
        arrayList.add(hh3Var6);
        hh3 hh3Var7 = new hh3();
        hh3Var7.a = ag6.M0(2131743759, null);
        hh3Var7.b = ag6.M0(2131743751, null);
        hh3Var7.c = (byte) 6;
        hh3Var7.d = (byte) 0;
        hh3Var7.e = false;
        hh3Var7.f = false;
        hh3Var7.g = (byte) 0;
        hh3Var7.h = currentTimeMillis - 21600;
        hh3Var7.i = true;
        hh3Var7.j = false;
        hh3Var7.k = -1;
        arrayList.add(hh3Var7);
        hh3 hh3Var8 = new hh3();
        hh3Var8.a = ag6.M0(2131743758, null);
        hh3Var8.b = ag6.M0(2131743750, null);
        hh3Var8.c = (byte) 0;
        hh3Var8.d = (byte) 0;
        hh3Var8.e = false;
        hh3Var8.f = false;
        hh3Var8.g = (byte) 0;
        hh3Var8.h = currentTimeMillis - 25200;
        hh3Var8.i = true;
        hh3Var8.j = false;
        hh3Var8.k = -1;
        arrayList.add(hh3Var8);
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
    private final void G(ue9 ue9Var, int i) {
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
        int i31 = ue9Var.f;
        if (i31 == 0) {
            pj5 pj5Var = (pj5) ue9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                pj5Var.setText(ag6.M0(2131747583, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                pj5Var.setText(ag6.M0(2131748965, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                pj5Var.setText(ag6.M0(2131750842, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                pj5Var.setText(ag6.M0(2131747565, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                pj5Var.setText(ag6.M0(2131745789, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                pj5Var.setText(ag6.M0(2131742872, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                pj5Var.setText(ag6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    pj5Var.setText(ag6.M0(2131745008, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            hsb hsbVar = (hsb) ue9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = kh7.s1(i2).Z3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                hsbVar.f(ag6.M0(2131748961, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                hsbVar.f(ag6.M0(2131748960, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                hsbVar.f(ag6.M0(2131748962, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                hsbVar.g(ag6.M0(2131748964, null), ag6.M0(2131748963, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                hsbVar.f(ag6.M0(2131751747, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                hsbVar.f(ag6.M0(2131746902, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                hsbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                hsbVar.g(ag6.M0(2131747550, "NotificationsService"), ag6.M0(2131747547, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.J3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                hsbVar.g(ag6.M0(2131747549, "NotificationsServiceConnection"), ag6.M0(2131747548, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.K3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                hsbVar.f(ag6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                hsbVar.f(ag6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                hsbVar.f(ag6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                hsbVar.f(ag6.M0(2131748959, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                hsbVar.f(ag6.M0(2131743210, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                hsbVar.f(ag6.M0(2131754287, "AllAccounts"), kh7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            osb osbVar = (osb) ue9Var.a;
            osbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                osbVar.a(ag6.M0(2131745783, "ResetAllNotifications"), ag6.M0(2131743482, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    tsb tsbVar = (tsb) ue9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        tsbVar.setText(ag6.M0(2131745007, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            bub bubVar = (bub) ue9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = kh7.s1(i30).Z3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", ag6.M0(2131751556, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = ag6.M0(2131747829, "NoSound");
                }
                bubVar.c(ag6.M0(2131742834, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    bubVar.c(ag6.M0(2131745947, "RepeatNotifications"), i32 == 0 ? ag6.M0(2131745946, "RepeatNotificationsNever") : i32 < 60 ? ag6.G(i32, "Minutes", new Object[0]) : ag6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                bubVar.c(ag6.M0(2131743210, "Vibrate"), ag6.M0(2131743209, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                bubVar.c(ag6.M0(2131743210, "Vibrate"), ag6.M0(2131745038, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                bubVar.c(ag6.M0(2131743210, "Vibrate"), ag6.M0(2131743208, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                bubVar.c(ag6.M0(2131743210, "Vibrate"), ag6.M0(2131748466, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                bubVar.c(ag6.M0(2131743210, "Vibrate"), ag6.M0(2131747495, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        cv7 cv7Var = (cv7) ue9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = kh7.s1(i15).Z3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = ag6.M0(2131747552, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = ag6.M0(2131747606, null);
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
                        M0 = ag6.M0(2131747610, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = ag6.M0(2131747595, null);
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
                            sb.append(ag6.M0(2131747566, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(ag6.M0(2131747568, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = ag6.e1(i21);
                            sb.append(ag6.a0("NotificationsOffUntil", null, 2131747567, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(ag6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(ag6.M0(2131743855, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(ag6.M0(2131747568, "NotificationsOff"));
                        } else {
                            sb.append(ag6.M0(2131747566, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(ag6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(ag6.M0(2131747568, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(ag6.M0(2131747609, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ag6.M0(2131747608, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                cv7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = ag6.M0(2131747581, null);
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
        cv7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(ue9 ue9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = ue9Var.f;
        View view = ue9Var.a;
        boolean z = true;
        if (i9 == 0) {
            hsb hsbVar = (hsb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                hsbVar.f(ag6.M0(2131743469, null), tla.B, false);
                return;
            }
            if (i == passcodeActivity.O) {
                hsbVar.f(ag6.M0(2131745513, null), tla.y, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = ag6.M0(2131742757, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    hsbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = ag6.M0(2131742758, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            hsbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            bub bubVar = (bub) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                bubVar.b(ag6.M0(2131752517, null), true);
                if (tla.q.isEmpty()) {
                    int i10 = lvb.E6;
                    bubVar.setTag(Integer.valueOf(i10));
                    jwb.X(bubVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = lvb.G6;
                    bubVar.setTag(Integer.valueOf(i11));
                    jwb.X(bubVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = tla.w;
                bubVar.c(ag6.M0(2131753785, null), i12 == 0 ? ag6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? ag6.a0("AutoLockInTime", null, 2131753783, ag6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? ag6.a0("AutoLockInTime", null, 2131753783, ag6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : ag6.a0("AutoLockInTime", null, 2131753783, ag6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = lvb.G6;
                bubVar.setTag(Integer.valueOf(i13));
                jwb.X(bubVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                bubVar.b(ag6.M0(2131751390, null), false);
                int i14 = lvb.q7;
                bubVar.setTag(Integer.valueOf(i14));
                jwb.X(bubVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    z48 z48Var = (z48) view;
                    z48Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    z48Var.a.d();
                    return;
                }
                return;
            }
            pj5 pj5Var = (pj5) view;
            pj5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                pj5Var.setText(ag6.M0(2131745515, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    pj5Var.setText(ag6.M0(2131742670, null));
                    return;
                }
                return;
            }
        }
        tsb tsbVar = (tsb) view;
        if (i == passcodeActivity.H) {
            tsbVar.setText(ag6.M0(2131747329, null));
            tsbVar.setBackground(null);
            tsbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            tsbVar.setText(ag6.M0(2131753782, null));
            tsbVar.getTextView().setGravity(ag6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            tsbVar.setText(ag6.M0(2131742669, null));
            tsbVar.getTextView().setGravity(ag6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            tsbVar.setText(ag6.M0(2131745514, null));
            tsbVar.getTextView().setGravity(ag6.a0 ? 5 : 3);
        }
    }

    private final void I(ue9 ue9Var, int i) {
        kf8 kf8Var = (kf8) this.e;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                te8 te8Var = (te8) view;
                te8Var.setTag(Integer.valueOf(i));
                if (i == kf8Var.E) {
                    te8Var.a(kf8Var.O, ag6.M0(2131743708, null));
                    return;
                } else {
                    if (i == kf8Var.F) {
                        te8Var.a(kf8Var.P, ag6.M0(2131743709, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ve8 ve8Var = (ve8) view;
        ve8Var.setTag(Integer.valueOf(i));
        if (i == kf8Var.b) {
            ve8Var.a(ag6.M0(2131751083, null), 0, kf8Var.H);
            return;
        }
        if (i == kf8Var.r) {
            ve8Var.a(ag6.M0(2131749048, null), -100, kf8Var.Q);
            return;
        }
        if (i == kf8Var.d) {
            ve8Var.a(ag6.M0(2131751726, null), -100, kf8Var.J);
            return;
        }
        if (i == kf8Var.c) {
            ve8Var.a(ag6.M0(2131750814, null), -100, kf8Var.I);
            return;
        }
        if (i == kf8Var.f) {
            ve8Var.a(ag6.M0(2131742448, null), -100, kf8Var.K);
            return;
        }
        if (i == kf8Var.e) {
            ve8Var.a(ag6.M0(2131745619, null), -100, kf8Var.L);
            return;
        }
        if (i == kf8Var.w) {
            ve8Var.a(ag6.M0(2131743117, null), 0, kf8Var.S);
            return;
        }
        if (i == kf8Var.s) {
            ve8Var.a(ag6.M0(2131745137, null), -100, kf8Var.R);
            return;
        }
        if (i == kf8Var.x) {
            ve8Var.a(ag6.M0(2131749287, null), 0, kf8Var.T);
            return;
        }
        if (i == kf8Var.y) {
            ve8Var.a(ag6.M0(2131745039, null), 0, kf8Var.V);
        } else if (i == kf8Var.h) {
            ve8Var.a(ag6.M0(2131750803, null), 0, kf8Var.M);
        } else if (i == kf8Var.n) {
            ve8Var.a(ag6.M0(2131744965, null), 0, kf8Var.N);
        }
    }

    private final void J(ue9 ue9Var, int i) {
        boolean Q0;
        sf8 sf8Var = (sf8) this.e;
        ms6 ms6Var = sf8Var.K;
        ArrayList arrayList = sf8Var.n;
        ArrayList arrayList2 = sf8Var.c;
        HashMap hashMap = sf8Var.b;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            le8 le8Var = (le8) view;
            le8Var.setItemSize(sf8Var.S);
            bf0 imageView = le8Var.getImageView();
            le8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (ms6Var != null) {
                ws6 ws6Var = (ws6) ms6Var.e.get(i);
                le8Var.e(ws6Var, arrayList2.size() > 1, true, false, false);
                int i3 = ws6Var.C;
                le8Var.c(sf8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(ws6Var.I);
            } else {
                at6 at6Var = (at6) sf8Var.f.get(i);
                le8Var.f(at6Var);
                le8Var.getVideoInfoContainer().setVisibility(4);
                le8Var.c(sf8Var.e ? arrayList2.indexOf(at6Var.B) : -1, hashMap.containsKey(at6Var.B), false);
                Q0 = PhotoViewer.Q0(at6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            le8Var.getCheckBox().setVisibility((sf8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = sf8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            ws6 ws6Var2 = (ws6) ms6Var.e.get(i);
            vla vlaVar = (vla) view;
            vlaVar.setPhotoEntry(ws6Var2);
            vlaVar.b(hashMap.containsKey(Integer.valueOf(ws6Var2.C)), false);
            vlaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            dsb dsbVar = (dsb) view;
            if (i < arrayList.size()) {
                dsbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                dsbVar.o(R.drawable.msg_clear_recent, ag6.M0(2131752024, null), false);
            }
        }
    }

    private final void K(ue9 ue9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        xf8 xf8Var = (xf8) ue9Var.a;
        int M = pl.M(85.0f);
        int M2 = i != 0 ? pl.M(6.0f) : 0;
        xf8Var.f = M;
        di2 di2Var = xf8Var.c;
        bf0 bf0Var = xf8Var.a;
        wf8 wf8Var = xf8Var.e;
        xf8Var.h = M2;
        ((FrameLayout.LayoutParams) xf8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) bf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) wf8Var.getLayoutParams()).rightMargin = M2;
        bf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof ws6)) {
            if (obj instanceof at6) {
                at6 at6Var = (at6) obj;
                xf8Var.setTag(at6Var);
                xf8Var.setImage(at6Var);
                wf8Var.setVisibility(4);
                di2Var.a.f(-1, true, false);
                di2Var.setVisibility(0);
                return;
            }
            return;
        }
        ws6 ws6Var = (ws6) obj;
        int i2 = ws6Var.C;
        xf8Var.setTag(ws6Var);
        wf8Var.setVisibility(4);
        String str = ws6Var.c;
        if (str != null) {
            bf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (ws6Var.I != null) {
            bf0Var.s(ws6Var.J, ws6Var.K, true);
            if (!ws6Var.b || ws6Var.d()) {
                StringBuilder l = io9.l(i2, "thumb://", ":");
                l.append(ws6Var.I);
                bf0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                wf8Var.setVisibility(0);
                xf8Var.d.setText(pl.h0(ws6Var.E, false, false));
                bf0Var.p("vthumb://" + i2 + ":" + ws6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            bf0Var.setImageResource(R.drawable.nophotos);
        }
        di2Var.a.f(-1, true, false);
        di2Var.setVisibility(0);
    }

    private final void L(ue9 ue9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        switch (i4) {
            case 1:
                bub bubVar = (bub) view;
                jwb.X(bubVar.getTextView(), lvb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    bubVar.b(ag6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    jwb.X(bubVar.getTextView(), lvb.p7, null);
                    bubVar.b(ag6.M0(2131751537, null), false);
                    break;
                }
                break;
            case 2:
                pj5 pj5Var = (pj5) view;
                if (i == proxyListActivity.h) {
                    pj5Var.setText(ag6.M0(2131746279, null));
                    break;
                }
                break;
            case 3:
                hsb hsbVar = (hsb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    hsbVar.f(ag6.M0(2131743379, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    hsbVar.f(ag6.M0(2131743381, null), tla.V0, true);
                    break;
                }
                break;
            case 4:
                tsb tsbVar = (tsb) view;
                if (i == proxyListActivity.y) {
                    tsbVar.setText(ag6.M0(2131746277, null));
                    break;
                }
                break;
            case 5:
                z39 z39Var = (z39) view;
                sla slaVar = (sla) arrayList2.get(i - proxyListActivity.n);
                z39Var.setProxy(slaVar);
                z39Var.setChecked(tla.w1 == slaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                z39Var.h = contains;
                z39Var.f.a(contains, false);
                z39Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    eua euaVar = (eua) view;
                    ArrayList arrayList3 = new ArrayList(a49.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = ag6.a0(null, null, 2131746276, arrayList3.get(i5));
                    }
                    euaVar.setCallback(new ab8((byte) 14));
                    euaVar.b(tla.W0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(ue9 ue9Var, int i) {
        TextView textView;
        ara araVar = (ara) this.e;
        int i2 = ue9Var.f;
        if (i2 == 0) {
            ((xqa) ue9Var.a).setDialog(ara.y0(i - 1));
        } else {
            if (i2 != 1 || (textView = araVar.k1) == null) {
                return;
            }
            textView.setText(ag6.a0("SharingLiveLocationTitle", null, 2131745064, ag6.G(uh6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(ue9 ue9Var, int i) {
        imb imbVar = (imb) ue9Var.a;
        jmb jmbVar = (jmb) this.d;
        ArrayList arrayList = jmbVar.x;
        String str = arrayList == null ? null : ((ow6) arrayList.get(i)).a;
        int direction = jmbVar.getDirection();
        int i2 = imb.h;
        imbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            imbVar.setImageDrawable(ux3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = imbVar.b;
                if (!(drawable instanceof em) || ((em) drawable).h() != parseLong) {
                    imbVar.setImageDrawable(em.m(nic.t0, parseLong, null, imbVar.f.d()));
                }
            } catch (Exception unused) {
                imbVar.setImageDrawable(null);
            }
        }
        if (imbVar.d != direction) {
            imbVar.d = direction;
            imbVar.requestLayout();
        }
    }

    private final void O(ue9 ue9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ue9Var.f == 0) {
            mh3 mh3Var = (mh3) ue9Var.a;
            mh3Var.t2 = i != arrayList.size() - 1;
            mh3Var.setDialog((hh3) arrayList.get(i));
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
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
                int b2 = ue9Var.b();
                if (b2 != 1) {
                    i = ((e) ((bw9) obj)).currentAccount;
                    if (!MediaController.v0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = ue9Var.b();
                o82 o82Var = (o82) obj;
                if (b3 == o82Var.G0 || b3 == o82Var.S0 || b3 == o82Var.N0 || b3 == o82Var.R0 || b3 == o82Var.O0 || b3 == o82Var.T0 || b3 == o82Var.P0 || b3 == o82Var.Q0 || b3 == o82Var.U0 || b3 == o82Var.V0 || b3 == o82Var.Z0.b || b3 == o82Var.Y0.b || b3 == o82Var.X0) {
                    break;
                }
                break;
            case 2:
                int b4 = ue9Var.b();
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
                int b5 = ue9Var.b();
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
                if (xq8.G(3)[ue9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = ue9Var.b();
                gm6 gm6Var = (gm6) obj;
                if (b6 == gm6Var.c || b6 == gm6Var.d || b6 == gm6Var.e || b6 == gm6Var.f || b6 == gm6Var.h || b6 == gm6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = ue9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = ue9Var.b();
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
                sf8 sf8Var = (sf8) obj;
                if (sf8Var.K == null) {
                    if (TextUtils.isEmpty(sf8Var.w)) {
                        if (ue9Var.f != 3) {
                        }
                    } else if (ue9Var.b() >= sf8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = ue9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (ue9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (ue9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        nsa nsaVar;
        nsa nsaVar2;
        nsa nsaVar3;
        nsa nsaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        nsaVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = nsaVar.M();
        if (size <= 0) {
            if (M) {
                nsaVar2 = ((e) proxyListActivity).simpleActionBar;
                nsaVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        nsaVar3 = ((e) proxyListActivity).simpleActionBar;
        nsaVar3.Y(size, M);
        if (M) {
            return;
        }
        nsaVar4 = ((e) proxyListActivity).simpleActionBar;
        nsaVar4.f0();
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
        sla slaVar = (sla) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(slaVar)) {
            arrayList.remove(slaVar);
        } else {
            arrayList.add(slaVar);
        }
        h(i, 1);
        E();
    }

    @Override // yd9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((o82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((kj4) obj).h.size();
            case 5:
                int size = ((gk4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((no4) obj).F.size();
            case 7:
                return ((gm6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((ee8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((kf8) obj).G;
            case 12:
                sf8 sf8Var = (sf8) obj;
                ArrayList arrayList = sf8Var.n;
                ArrayList arrayList2 = sf8Var.f;
                ms6 ms6Var = sf8Var.K;
                if (ms6Var != null) {
                    return ms6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!sf8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(sf8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                oj8 oj8Var = photoViewer.d;
                if (oj8Var == null || oj8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return uh6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((jmb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((lqc) obj).h.size();
        }
    }

    @Override // yd9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((kj4) obj).m0.get(i);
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
                return ((sla) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((jmb) this.d).x == null) {
                    return 0L;
                }
                return ((ow6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((iqc) ((lqc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // yd9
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
                o82 o82Var = (o82) obj;
                if (i == o82Var.N0 || i == o82Var.R0 || i == o82Var.S0 || i == o82Var.O0 || i == o82Var.P0 || i == o82Var.Q0 || i == o82Var.T0 || i == o82Var.Y0.b || i == o82Var.Z0.b) {
                    return 10;
                }
                if (i == o82Var.x0 || i == o82Var.E0 || i == o82Var.I0 || i == o82Var.A0) {
                    return 0;
                }
                if (i == o82Var.D0) {
                    return 1;
                }
                if (i == o82Var.H0 || i == o82Var.J0 || i == o82Var.C0 || i == o82Var.W0) {
                    return 2;
                }
                if (i == o82Var.G0 || i == o82Var.U0 || i == o82Var.X0) {
                    return 3;
                }
                if (i == o82Var.y0) {
                    return 4;
                }
                if (i == o82Var.z0) {
                    return 11;
                }
                if (i == o82Var.B0) {
                    return 7;
                }
                if (i == o82Var.K0 || i == o82Var.L0 || i == o82Var.V0) {
                    return 6;
                }
                if (i == o82Var.M0) {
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
                return xq8.F(((fo4) ((no4) obj).F.get(i)).b);
            case 7:
                gm6 gm6Var = (gm6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == gm6Var.c || i == gm6Var.d || i == gm6Var.e || i == gm6Var.f || i == gm6Var.h) {
                    return 1;
                }
                if (i == gm6Var.n) {
                    return 2;
                }
                return i == gm6Var.r ? 3 : 4;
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
                kf8 kf8Var = (kf8) obj;
                return (i == kf8Var.E || i == kf8Var.F) ? 1 : 0;
            case 12:
                sf8 sf8Var = (sf8) obj;
                ArrayList arrayList = sf8Var.f;
                if (sf8Var.Z) {
                    return 2;
                }
                if (sf8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != sf8Var.n.size() ? 3 : 4;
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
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
        ns3 o;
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
        ns3 o2;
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
        dsb dsbVar;
        int i33;
        kqc kqcVar;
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
                i2 = ((e) ((bw9) obj2)).currentAccount;
                boolean v0 = MediaController.v0(i2);
                int i36 = ue9Var.f;
                View view = ue9Var.a;
                if (i36 == 0) {
                    ((pj5) view).setText(ag6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((hsb) view).f(ag6.M0(2131753903, null), v0, false);
                    break;
                } else if (i36 == 2) {
                    bub bubVar = (bub) view;
                    bubVar.setEnabled(v0);
                    bubVar.c(ag6.M0(2131753907, null), ag6.M0(((c40) aqd.c.a()) == c40.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((tsb) view).setText(ag6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                o82 o82Var = (o82) obj2;
                boolean z8 = o82Var.q0;
                skc skcVar = o82Var.Y0;
                skc skcVar2 = o82Var.Z0;
                hvb hvbVar = o82Var.c;
                boolean z9 = o82Var.J;
                int i37 = ue9Var.f;
                View view2 = ue9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        ko8 ko8Var = (ko8) view2;
                                        ko8Var.setDivider(false);
                                        if (i == o82Var.N0) {
                                            ko8Var.a(ag6.M0(2131746798, null), ag6.M0(2131746797, null), rp5.c, R.drawable.filled_poll_view_24, !o82Var.m0);
                                        } else {
                                            if (i == o82Var.R0) {
                                                ko8Var.a(ag6.M0(2131746823, null), ag6.M0(2131746822, null), rp5.f, R.drawable.filled_poll_multiple_24, o82Var.n0);
                                            } else if (i == o82Var.P0) {
                                                ko8Var.a(ag6.M0(2131746821, null), ag6.M0(2131746820, null), rp5.w, R.drawable.filled_poll_revote_24, o82Var.g0);
                                            } else if (i == o82Var.O0) {
                                                ko8Var.a(ag6.M0(2131746825, null), ag6.M0(2131746824, null), rp5.s, R.drawable.filled_poll_add_24, o82Var.i0);
                                            } else if (i == o82Var.Q0) {
                                                ko8Var.a(ag6.M0(2131746796, null), ag6.M0(2131746795, null), rp5.h, R.drawable.filled_poll_shuffle_24, o82Var.h0);
                                            } else if (i == o82Var.S0) {
                                                ko8Var.a(ag6.M0(2131746800, null), ag6.M0(2131746799, null), rp5.n, R.drawable.filled_poll_correct_24, o82Var.o0);
                                            } else if (i == skcVar2.b) {
                                                ko8Var.a(ag6.M0(2131746811, null), ag6.M0(2131746810, null), rp5.e, R.drawable.filled_location, skcVar2.a);
                                            } else if (i == skcVar.b) {
                                                ko8Var.a(ag6.M0(2131746803, null), ag6.M0(2131746802, null), rp5.d, R.drawable.msg_folders_groups, skcVar.a);
                                            } else if (i == o82Var.T0) {
                                                ko8Var.a(ag6.M0(2131746809, null), ag6.M0(2131746808, null), rp5.r, R.drawable.filled_poll_deadline_24, (o82Var.j0 == 0 && o82Var.k0 == 0) ? false : true);
                                                ko8Var = ko8Var;
                                                ko8Var.setDivider((o82Var.j0 == 0 && o82Var.k0 == 0) ? false : true);
                                            }
                                            ko8Var = ko8Var;
                                        }
                                        if (i == o82Var.S0) {
                                            ko8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == o82Var.O0) {
                                            Switch checkBox = ko8Var.getCheckBox();
                                            if (!o82Var.o0 && !o82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            ko8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                dsb dsbVar2 = (dsb) view2;
                                if (i == o82Var.X0) {
                                    String M04 = ag6.M0(2131746819, null);
                                    ArrayList arrayList = o82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        G = ag6.M0(2131745483, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = ag6.i0(2131750473, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = ag6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    dsbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == o82Var.U0) {
                                    o82Var.i0(dsbVar2, false);
                                    break;
                                } else {
                                    dsbVar2.g(-1, lvb.Zl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int v02 = lvb.v0(lvb.N6, hvbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(v02, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.k7, hvbVar), mode));
                                    o82Var.A1 = drawable;
                                    o82Var.B1 = drawable2;
                                    dsbVar2.p(ag6.M0(z9 ? 2131743662 : 2131754464, null), new qo2(drawable, drawable2), false);
                                    dsbVar2.x = 20;
                                    dsbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            tsb tsbVar = (tsb) view2;
                            tsbVar.setFixedSize(0);
                            new qo2(new ColorDrawable(lvb.v0(lvb.a7, hvbVar)), lvb.W0(context, R.drawable.greydivider_bottom, lvb.b7)).x = true;
                            if (i == o82Var.C0) {
                                tsbVar.setText(ag6.M0(2131754465, null));
                                break;
                            } else if (i == o82Var.J0) {
                                tsbVar.setFixedSize(12);
                                tsbVar.setText(null);
                                break;
                            } else {
                                int i38 = o82Var.V - o82Var.b0;
                                if (i38 <= 0) {
                                    tsbVar.setText(ag6.M0(z9 ? 2131743702 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    tsbVar.setText(ag6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == o82Var.W0) {
                                    tsbVar.setText(ag6.M0(2131746812, null));
                                    break;
                                } else {
                                    tsbVar.setText(ag6.a0(null, null, 2131754463, ag6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        hsb hsbVar = (hsb) view2;
                        if (i == o82Var.K0) {
                            hsbVar.f(ag6.M0(2131743687, null), o82Var.r0, o82Var.L0 != -1);
                            hsbVar.e(null, true);
                            break;
                        } else if (i == o82Var.L0) {
                            hsbVar.f(ag6.M0(2131743686, null), o82Var.s0, false);
                            hsbVar.e(null, true);
                            break;
                        } else if (i == o82Var.V0) {
                            hsbVar.f(ag6.M0(2131746813, null), o82Var.l0, false);
                            hsbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    pj5 pj5Var = (pj5) view2;
                    if (i == o82Var.x0) {
                        pj5Var.getTextView().setGravity(19);
                        pj5Var.setText(ag6.M0(z9 ? 2131743648 : 2131746839, null));
                        break;
                    } else if (i == o82Var.A0) {
                        pj5Var.getTextView().setGravity(19);
                        pj5Var.setText(ag6.M0(2131754466, null));
                        break;
                    } else {
                        pj5Var.getTextView().setGravity((ag6.a0 ? 5 : 3) | 16);
                        if (i == o82Var.E0) {
                            if (z8) {
                                pj5Var.setText(ag6.M0(2131746121, null));
                                break;
                            } else {
                                pj5Var.setText(ag6.M0(z9 ? 2131743666 : 2131754231, null));
                                break;
                            }
                        } else if (i == o82Var.I0) {
                            pj5Var.setText(ag6.M0(2131745167, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                ns3 ns3Var = dataAutoDownloadActivity.H;
                int i40 = ue9Var.f;
                View view3 = ue9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    tsb tsbVar2 = (tsb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        tsbVar2.setText(ag6.M0(2131753828, null));
                                        tsbVar2.setFixedSize(0);
                                        tsbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                tsbVar2.setText(ag6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                tsbVar2.setText(ag6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                tsbVar2.setText(ag6.M0(2131753806, null));
                                            }
                                            tsbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            tsbVar2.setText(null);
                                            tsbVar2.setFixedSize(12);
                                            tsbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                cv7 cv7Var = (cv7) view3;
                                cv7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = ag6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = ag6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = ag6.M0(2131753794, null);
                                            cv7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = ag6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = os3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = os3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = os3.q(i8).o();
                                }
                                long j = o.b[os3.x(i7)];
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
                                                    sb.append(ag6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(ag6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(ag6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(ag6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(ag6.M0(2131753811, null));
                                            } else {
                                                sb.append(ag6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, pl.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(ag6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(ag6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(ag6.a0("AutoDownloadOnUpToFor", null, 2131753805, pl.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(ag6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(ag6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    cv7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                cv7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.r0((eua) view3);
                            break;
                        }
                    } else {
                        pj5 pj5Var2 = (pj5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            pj5Var2.setText(ag6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            pj5Var2.setText(ag6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    hsb hsbVar2 = (hsb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        hsbVar2.setDrawCheckRipple(true);
                        hsbVar2.f(ag6.M0(2131753815, null), ns3Var.g, false);
                        hsbVar2.setTag(Integer.valueOf(ns3Var.g ? lvb.f6 : lvb.e6));
                        jwb.h(ns3Var.g ? lvb.f6 : lvb.e6, null, hsbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = ue9Var.f;
                View view4 = ue9Var.a;
                switch (i42) {
                    case 1:
                        bub bubVar2 = (bub) view4;
                        bubVar2.setCanDisable(false);
                        jwb.X(bubVar2.getTextView(), lvb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            bubVar2.setIcon(0);
                            int i43 = kh7.e1().getInt("VoipDataSaving", psc.c());
                            bubVar2.c(ag6.M0(2131742822, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : ag6.M0(2131743389, null) : ag6.M0(2131743392, null) : ag6.M0(2131743390, null) : ag6.M0(2131743391, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                bubVar2.setIcon(0);
                                bubVar2.b(ag6.M0(2131746275, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    bubVar2.setIcon(0);
                                    bubVar2.setCanDisable(true);
                                    jwb.X(bubVar2.getTextView(), lvb.p7, null);
                                    bubVar2.b(ag6.M0(2131745782, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        bubVar2.setIcon(0);
                                        bubVar2.b(ag6.M0(2131746517, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        pj5 pj5Var3 = (pj5) view4;
                        if (i == dataSettingsActivity.d) {
                            pj5Var3.setText(ag6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            pj5Var3.setText(ag6.M0(2131751633, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            pj5Var3.setText(ag6.M0(2131752569, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            pj5Var3.setText(ag6.M0(2131746285, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            pj5Var3.setText(ag6.M0(2131744032, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            pj5Var3.setText(ag6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            pj5Var3.setText(ag6.M0(2131745590, null));
                            break;
                        }
                        break;
                    case 3:
                        hsb hsbVar3 = (hsb) view4;
                        if (i == dataSettingsActivity.E) {
                            hsbVar3.f(ag6.M0(2131751101, null), tla.w0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                hsbVar3.f("(beta only) Show MKV as Video", tla.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                hsbVar3.f("(beta only) Stream All Videos", tla.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = ag6.M0(2131753750, null);
                                boolean z11 = tla.a;
                                hsbVar3.f(M05, rc6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = ag6.M0(2131753748, null);
                                boolean z12 = tla.a;
                                hsbVar3.f(M06, rc6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        tsb tsbVar3 = (tsb) view4;
                        if (i == dataSettingsActivity.I) {
                            tsbVar3.setText(ag6.M0(2131751115, null));
                            break;
                        }
                        break;
                    case 5:
                        cv7 cv7Var2 = (cv7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = ag6.M0(2131745591, null);
                            b0a b0aVar = u6f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = b0aVar.c(i32);
                            a = u6f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = ag6.M0(2131745598, null);
                                b0a b0aVar2 = u6f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = b0aVar2.c(i31);
                                a = u6f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = ag6.M0(2131745600, null);
                                    b0a b0aVar3 = u6f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = b0aVar3.c(i30);
                                    z3 = u6f.c.a();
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
                                                    sb2.append(ag6.M0(2131747875, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(ag6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(ag6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", pl.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(ag6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", pl.j0(jArr[os3.x(8)], true, false)));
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
                                    cv7Var2.setAnimationsEnabled(true);
                                    cv7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = ag6.M0(2131742383, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = os3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = os3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = ag6.M0(2131742385, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = os3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = os3.q(i27).p();
                                    } else {
                                        M02 = ag6.M0(2131742384, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = os3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = os3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        cv7Var2.setAnimationsEnabled(true);
                                        cv7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    cv7Var2.setAnimationsEnabled(true);
                                    cv7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        cv7Var2.setAnimationsEnabled(true);
                        cv7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        dsb dsbVar3 = (dsb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                dsbVar3.r(ag6.M0(2131744414, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                dsbVar = dsbVar3;
                                dsbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                dsbVar = dsbVar3;
                                String M07 = ag6.M0(2131744414, null);
                                long j2 = dataSettingsActivity.Y;
                                dsbVar.r(M07, j2 <= 0 ? "" : pl.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                dsbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            dsbVar = dsbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                g9b c4 = g9b.c(i33);
                                dsbVar.r(ag6.M0(2131748041, null), pl.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(tla.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(tla.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    dsbVar.r(ag6.M0(2131744418, null), ag6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748934 : 2131745512, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                dsbVar = dsbVar;
                            }
                        }
                        dsbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                ij4 ij4Var = (ij4) ue9Var.a;
                int id = ij4Var.b != null ? ij4Var.getId() : -1;
                gj4 gj4Var = (gj4) ((kj4) obj2).h.get(i);
                ij4Var.b = gj4Var;
                ij4Var.e = i;
                ij4Var.setContentDescription(gj4Var.b);
                ij4Var.requestLayout();
                boolean z18 = ij4Var.n;
                gj4 gj4Var2 = ij4Var.b;
                if (z18 != (gj4Var2 != null && gj4Var2.g)) {
                    pm.release(ij4Var, ij4Var.r);
                    pm.release(ij4Var, ij4Var.P);
                    pm.release(ij4Var, ij4Var.R);
                    pm.release(ij4Var, ij4Var.T);
                    if (ij4Var.m0) {
                        ij4Var.r = pm.update(ij4Var.b.g ? 26 : 0, ij4Var, ij4Var.r, ij4Var.s);
                        ij4Var.P = pm.update(ij4Var.b.g ? 26 : 0, ij4Var, ij4Var.P, ij4Var.Q);
                        ij4Var.R = pm.update(ij4Var.b.g ? 26 : 0, ij4Var, ij4Var.R, ij4Var.S);
                        ij4Var.T = pm.update(ij4Var.b.g ? 26 : 0, ij4Var, ij4Var.T, ij4Var.U);
                    }
                    ij4Var.n = ij4Var.b.g;
                }
                if (id != ij4Var.getId()) {
                    ij4Var.l0 = ij4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                fy0 fy0Var = (fy0) ue9Var.a;
                gk4 gk4Var = (gk4) obj2;
                ArrayList arrayList2 = gk4Var.r1;
                ArrayList arrayList3 = gk4Var.q1;
                if (i < arrayList3.size()) {
                    jwb.s(fy0Var.getImageView(), lvb.J5, null, PorterDuff.Mode.MULTIPLY);
                    qg7 qg7Var = (qg7) arrayList3.get(i);
                    jwb.X(fy0Var.getTextView(), lvb.j5, null);
                    int i46 = qg7Var.g;
                    int i47 = kh7.v5;
                    int i48 = i46 & 31;
                    fy0Var.a(e97.C5(ux3.m(qg7Var.b, fy0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), qg7Var.c, fy0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new sq4(gk4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, qg7Var.m), false);
                    fy0Var.getTextView().setEmojiColor(lvb.v0(lvb.Fi, gk4Var.H0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!qg7Var.a(k5.a(gk4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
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
                    int i50 = lvb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    jwb.x(imageView, drawable3, i50, null, mode2);
                    jwb.x(fy0Var.getImageView(), drawable4, lvb.k7, null, mode2);
                    qo2 qo2Var = new qo2(drawable3, drawable4);
                    jwb.X(fy0Var.getTextView(), lvb.q6, null);
                    fy0Var.a(ag6.M0(2131751673, null), 0, qo2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = ue9Var.a;
                fo4 fo4Var = (fo4) ((no4) obj2).F.get(i);
                int i51 = fo4Var.b;
                fo foVar = fo4Var.f;
                String str2 = fo4Var.a;
                int F = xq8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            mo4 mo4Var = (mo4) view5;
                            mo4Var.f = str2.toString();
                            mo4Var.d = ((Float) foVar.get(null)).floatValue();
                            mo4Var.b = fo4Var.d;
                            mo4Var.c = fo4Var.e;
                            mo4Var.e = foVar;
                            mo4Var.invalidate();
                            break;
                        }
                    } else {
                        pj5 pj5Var4 = (pj5) view5;
                        pj5Var4.setTextColor(lvb.w0(null, lvb.L6, false));
                        pj5Var4.setText(str2);
                        break;
                    }
                } else {
                    jd jdVar = (jd) view5;
                    jdVar.setTextColor(lvb.w0(null, lvb.j5, false));
                    jdVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                gm6 gm6Var = (gm6) obj2;
                int i52 = ue9Var.f;
                View view6 = ue9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                tsb tsbVar4 = (tsb) view6;
                                if (i == gm6Var.s) {
                                    tsbVar4.setText(ag6.M0(2131748485, null));
                                    break;
                                }
                            }
                        } else {
                            bub bubVar3 = (bub) view6;
                            if (i == gm6Var.r) {
                                jwb.X(bubVar3.getTextView(), lvb.p7, null);
                                bubVar3.b(ag6.M0(2131748484, null), false);
                                break;
                            }
                        }
                    } else {
                        osb osbVar = (osb) view6;
                        if (i == gm6Var.c) {
                            osbVar.b(R.drawable.msg_contact_add, ag6.M0(2131754461, null), ag6.M0(2131754460, null), true);
                            break;
                        } else if (i == gm6Var.d) {
                            osbVar.b(R.drawable.msg_permissions, ag6.M0(2131745193, null), ag6.M0(2131745192, null), true);
                            break;
                        } else if (i == gm6Var.e) {
                            osbVar.b(R.drawable.msg_clearcache, ag6.M0(2131752055, null), ag6.M0(2131752051, null), true);
                            break;
                        } else if (i == gm6Var.f) {
                            osbVar.b(R.drawable.msg_newphone, ag6.M0(2131752510, null), ag6.M0(2131752509, null), true);
                            break;
                        } else if (i == gm6Var.h) {
                            osbVar.b(R.drawable.msg_help, ag6.M0(2131751740, null), ag6.M0(2131751739, null), false);
                            break;
                        }
                    }
                } else {
                    pj5 pj5Var5 = (pj5) view6;
                    if (i == 0) {
                        pj5Var5.setText(ag6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(ue9Var, i);
                break;
            case 9:
                H(ue9Var, i);
                break;
            case 10:
                vf8 vf8Var = (vf8) ue9Var.a;
                ee8 ee8Var = (ee8) obj2;
                vf8Var.setAlbumsCount(ee8Var.n);
                while (true) {
                    byte b2 = ee8Var.n;
                    if (i34 >= b2) {
                        vf8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < ee8Var.d.size()) {
                            vf8Var.a(i34, (ms6) ee8Var.d.get(i53));
                        } else {
                            vf8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(ue9Var, i);
                break;
            case 12:
                J(ue9Var, i);
                break;
            case 13:
                K(ue9Var, i);
                break;
            case 14:
                L(ue9Var, i);
                break;
            case 15:
                M(ue9Var, i);
                break;
            case 16:
                N(ue9Var, i);
                break;
            case 17:
                O(ue9Var, i);
                break;
            default:
                jqc jqcVar = (jqc) ue9Var.a;
                lqc lqcVar = (lqc) obj2;
                iqc iqcVar = (iqc) lqcVar.h.get(i);
                jqcVar.a = iqcVar;
                jqcVar.setContentDescription(iqcVar.b);
                jqcVar.setAlpha(1.0f);
                jqcVar.requestLayout();
                if (lqcVar.n0 && (kqcVar = lqcVar.E) != null && kqcVar.z(i)) {
                    z5 = true;
                }
                jqcVar.setReordering(z5);
                break;
        }
    }

    @Override // yd9
    public final void w(ue9 ue9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = ue9Var.f;
                View view = ue9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    z39 z39Var = (z39) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != z39Var.h) {
                        z39Var.h = contains;
                        z39Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        z39Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (ue9Var.f != 3 || !list.contains(0)) {
                    t(ue9Var, i);
                    break;
                } else {
                    hsb hsbVar = (hsb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            hsbVar.setChecked(tla.V0);
                            break;
                        }
                    } else {
                        hsbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(ue9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [i82] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        View pj5Var;
        View view;
        FrameLayout frameLayout2;
        View view2;
        View pj5Var2;
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        hvb hvbVar4;
        hvb hvbVar5;
        View hsbVar;
        te8 te8Var;
        ViewGroup viewGroup2;
        View mjaVar;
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
                    frameLayout = new pj5(context);
                } else if (i == 1) {
                    frameLayout = new hsb(context);
                } else if (i == 2) {
                    bub bubVar = new bub(context);
                    bubVar.setCanDisable(true);
                    frameLayout = bubVar;
                } else {
                    frameLayout = new tsb(context);
                }
                frameLayout.setLayoutParams(new ge9(-1, -2));
                return new dd9(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                o82 o82Var = (o82) obj;
                boolean z = o82Var.J;
                hvb hvbVar6 = o82Var.c;
                switch (i) {
                    case 0:
                        i2 = -1;
                        pj5Var = new pj5((Context) obj2, lvb.L6, 21, 15, false, o82Var.c);
                        break;
                    case 1:
                        i2 = -1;
                        View mjaVar2 = new mja(context2, (io9) null);
                        new qo2(new ColorDrawable(lvb.v0(lvb.a7, hvbVar6)), lvb.W0(context2, R.drawable.greydivider, lvb.b7)).x = true;
                        pj5Var = mjaVar2;
                        break;
                    case 2:
                        i2 = -1;
                        pj5Var = new tsb(context2, hvbVar6);
                        break;
                    case 3:
                        i2 = -1;
                        pj5Var = new dsb(context2, hvbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -1;
                        j82 j82Var = new j82(this, (Context) obj2, o82Var.U ? 1 : 0, o82Var.c, i);
                        if (i == 11 && !z) {
                            j82Var.setTextRight(98);
                            ln8 b8 = j82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b8.setOnClickListener(new View.OnClickListener(this) { // from class: i82
                                public final /* synthetic */ q30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b9 = z2;
                                    q30 q30Var = this.b;
                                    switch (b9) {
                                        case 0:
                                            ((o82) q30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((o82) q30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((o82) q30Var.e).l0(view3, (mo8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        j82Var.e();
                        j82Var.setIconsColor(lvb.o7);
                        j82Var.c(new k82(this, j82Var, i));
                        pj5Var = j82Var;
                        break;
                    case 5:
                    default:
                        i2 = -1;
                        m82 m82Var = new m82(this, (Context) obj2, o82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: i82
                            public final /* synthetic */ q30 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b9 = b6;
                                q30 q30Var = this.b;
                                switch (b9) {
                                    case 0:
                                        ((o82) q30Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((o82) q30Var.e).s0(-3);
                                        break;
                                    default:
                                        ((o82) q30Var.e).l0(view3, (mo8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, o82Var.c);
                        if (!z) {
                            m82Var.setTextRight(rt7.V1);
                            m82Var.b().setOnClickListener(new sc1((Object) this, (Object) m82Var, (byte) 12));
                        }
                        int i3 = lvb.o7;
                        m82Var.setIconsColor(i3);
                        di2 di2Var = m82Var.r;
                        if (di2Var != null) {
                            di2Var.getCheckBoxBase().i(pl.M(6.0f));
                            CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
                            float f = m82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        m82Var.getCheckBox().b(-1, i3, lvb.k7);
                        m82Var.c(new qz(this, m82Var, b6));
                        m82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = m82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new qf(this, m82Var, b6));
                        textView.setOnKeyListener(new x6(m82Var, b6));
                        pj5Var = m82Var;
                        break;
                    case 6:
                        i2 = -1;
                        pj5Var = new hsb(context2, hvbVar6);
                        break;
                    case 7:
                        i2 = -1;
                        l82 l82Var = new l82(this, context2, o82Var.U ? 1 : 0);
                        l82Var.e();
                        if (!z) {
                            l82Var.setTextRight(98);
                            l82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: i82
                                public final /* synthetic */ q30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b9 = b7;
                                    q30 q30Var = this.b;
                                    switch (b9) {
                                        case 0:
                                            ((o82) q30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((o82) q30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((o82) q30Var.e).l0(view3, (mo8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        l82Var.setIconsColor(lvb.o7);
                        l82Var.c(new qz(this, l82Var, b7));
                        pj5Var = l82Var;
                        break;
                    case 8:
                        i2 = -1;
                        View h82Var = new h82(context2, false ? 1 : 0);
                        h82Var.setTag(-33024);
                        pj5Var = h82Var;
                        break;
                    case 9:
                        i2 = -1;
                        View tbVar = new tb(b2, context2, this);
                        tbVar.setTag(-33024);
                        pj5Var = tbVar;
                        break;
                    case 10:
                        i2 = -1;
                        ko8 ko8Var = new ko8(context2, hvbVar6);
                        ko8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        pj5Var = ko8Var;
                        break;
                }
                return wx6.h(pj5Var, pj5Var, i2, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    hsb hsbVar2 = new hsb(context3);
                    hsbVar2.d(lvb.g6, lvb.O6, lvb.P6, lvb.Q6, lvb.R6);
                    hsbVar2.setTypeface(pl.o());
                    hsbVar2.setHeight(56);
                    view = hsbVar2;
                } else if (i == 1) {
                    view = new mja(context3, (io9) null);
                } else if (i == 2) {
                    view = new pj5(context3);
                } else if (i != 3) {
                    view = i != 4 ? new tsb(context3) : new cv7(context3);
                } else {
                    eua euaVar = new eua(context3, null);
                    euaVar.setCallback(new dv2(this, (byte) 14));
                    view = euaVar;
                }
                return wx6.h(view, view, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View dsbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new dsb(context4) : new cv7(context4) : new tsb(context4) : new hsb(context4) : new pj5(context4, 22) : new bub(context4) : new mja(context4, (io9) null);
                return wx6.h(dsbVar, dsbVar, -1, -2);
            case 4:
                return new dd9(new ij4((kj4) obj, (Context) obj2));
            case 5:
                fy0 fy0Var = new fy0(0, null, (Activity) obj2);
                fy0Var.setBackground(null);
                fy0Var.setLayoutParams(new ge9(-1, -2));
                return new dd9(fy0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = xq8.F(xq8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new pj5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new jd(launchActivity, null);
                } else {
                    mo4 mo4Var = new mo4(launchActivity);
                    mo4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    mo4Var.h = textPaint;
                    textPaint.setTextSize(pl.M(16.0f));
                    n5a n5aVar = new n5a(launchActivity);
                    mo4Var.a = n5aVar;
                    n5aVar.setReportChanges(true);
                    n5aVar.setDelegate(new yi4(mo4Var, b6));
                    n5aVar.setImportantForAccessibility(2);
                    mo4Var.addView(n5aVar, j0f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = mo4Var;
                }
                frameLayout2.setLayoutParams(new ge9(-1, -2));
                return new dd9(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View pj5Var3 = new pj5(context5);
                    jwb.h(lvb.d6, null, pj5Var3);
                    view2 = pj5Var3;
                } else if (i == 1) {
                    osb osbVar = new osb(context5);
                    osbVar.setMultilineDetail(true);
                    jwb.h(lvb.d6, null, osbVar);
                    view2 = osbVar;
                } else if (i == 2) {
                    view2 = new mja(context5, (io9) null);
                } else if (i != 3) {
                    view2 = new tsb(context5);
                } else {
                    View bubVar2 = new bub(context5);
                    jwb.h(lvb.d6, null, bubVar2);
                    view2 = bubVar2;
                }
                return wx6.h(view2, view2, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    hvbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    pj5Var2 = new pj5(context6, hvbVar);
                } else if (i == 1) {
                    hvbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    pj5Var2 = new hsb(context6, hvbVar2);
                } else if (i == 2) {
                    pj5Var2 = new osb(context6);
                } else if (i == 3) {
                    hvbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    pj5Var2 = new cv7((Context) obj2, 21, 64, true, hvbVar3);
                } else if (i == 4) {
                    pj5Var2 = new mja(context6, (io9) null);
                } else if (i != 5) {
                    hvbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    pj5Var2 = new tsb(context6, hvbVar5);
                } else {
                    hvbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    pj5Var2 = new bub(0, hvbVar4, context6);
                }
                return new dd9(pj5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    hsbVar = new hsb(context7);
                } else if (i == 1) {
                    hsbVar = new bub(context7);
                } else if (i == 3) {
                    hsbVar = new pj5(context7);
                } else if (i != 4) {
                    hsbVar = new tsb(context7);
                } else {
                    hsbVar = new z48(context7);
                    hsbVar.setTag(-33024);
                }
                return new dd9(hsbVar);
            case 10:
                Context context8 = (Context) obj2;
                vf8 vf8Var = new vf8(context8);
                vf8Var.e = new Paint();
                vf8Var.b = new ms6[4];
                vf8Var.a = new tf8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    vf8Var.a[i4] = new tf8(vf8Var, context8);
                    vf8Var.addView(vf8Var.a[i4]);
                    vf8Var.a[i4].setVisibility(4);
                    vf8Var.a[i4].setTag(Integer.valueOf(i4));
                    vf8Var.a[i4].setOnClickListener(new is7(vf8Var, (byte) 15));
                }
                vf8Var.setDelegate(new r58(this, b5));
                return new dd9(vf8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    hvb hvbVar7 = ((kf8) obj).J0;
                    ve8 ve8Var = new ve8(context9);
                    ve8Var.e = new k97(ve8Var, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    ve8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    ve8Var.addView(textView2, j0f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    ve8Var.b = textView3;
                    jwb.X(textView3, lvb.qg, hvbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    ve8Var.addView(textView3, j0f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    xe8 xe8Var = new xe8(context9);
                    Paint paint = new Paint();
                    xe8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    xe8Var.b = paint2;
                    xe8Var.c = pl.M(16.0f);
                    xe8Var.d = 0;
                    xe8Var.e = 0.0f;
                    xe8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    ve8Var.c = xe8Var;
                    ve8Var.addView(xe8Var, j0f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    ve8Var.setSeekBarDelegate(new r58(this, b4));
                    te8Var = ve8Var;
                } else {
                    te8 te8Var2 = new te8(context9);
                    te8Var2.setOnClickListener(new is7(this, (byte) 13));
                    te8Var = te8Var2;
                }
                return new dd9(te8Var);
            case 12:
                sf8 sf8Var = (sf8) obj;
                boolean z3 = sf8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    le8 le8Var = new le8(context10, null);
                    le8Var.setDelegate(new pf8(this));
                    le8Var.getCheckFrame().setVisibility(sf8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = le8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new ge9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, j0f.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new vla(1, null, context10);
                } else if (i != 3) {
                    jr3 jr3Var = new jr3(context10, null);
                    jr3Var.setForceDarkTheme(z3);
                    viewGroup2 = jr3Var;
                } else {
                    dsb dsbVar2 = new dsb(23, context10, true);
                    dsbVar2.setLayoutParams(new ge9(-1, -2));
                    viewGroup2 = dsbVar2;
                    if (z3) {
                        jwb.W(dsbVar2.a, sf8Var.w0, null);
                        jwb.s(dsbVar2.e, lvb.ih, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = dsbVar2;
                    }
                }
                return new dd9(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                xf8 xf8Var = new xf8(context11);
                xf8Var.setWillNotDraw(false);
                bf0 bf0Var = new bf0(context11);
                xf8Var.a = bf0Var;
                bf0Var.setRoundRadius(pl.M(4.0f));
                xf8Var.addView(bf0Var, j0f.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                xf8Var.b = frameLayout5;
                xf8Var.addView(frameLayout5, j0f.e(42, 42, 53));
                wf8 wf8Var = new wf8(context11);
                xf8Var.e = wf8Var;
                wf8Var.setWillNotDraw(false);
                wf8Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
                xf8Var.addView(wf8Var, j0f.e(-1, 16, 83));
                wf8Var.addView(tg4.k(context11, R.drawable.ic_video), j0f.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                xf8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                wf8Var.addView(textView4, j0f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                di2 di2Var2 = new di2(24, null, context11);
                xf8Var.c = di2Var2;
                di2Var2.setDrawBackgroundAsArc(11);
                di2Var2.b(lvb.W9, lvb.X9, lvb.V9);
                xf8Var.addView(di2Var2, j0f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                di2Var2.setVisibility(0);
                xf8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new is7(this, b3));
                return new dd9(xf8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    mjaVar = new mja(context12, (io9) null);
                } else if (i == 1) {
                    mjaVar = new bub(context12);
                    jwb.h(lvb.d6, null, mjaVar);
                } else if (i == 2) {
                    mjaVar = new pj5(context12);
                    jwb.h(lvb.d6, null, mjaVar);
                } else if (i == 3) {
                    mjaVar = new hsb(context12);
                    jwb.h(lvb.d6, null, mjaVar);
                } else if (i == 4) {
                    mjaVar = new tsb(context12);
                } else if (i != 6) {
                    mjaVar = new z39((ProxyListActivity) obj, context12);
                    jwb.h(lvb.d6, null, mjaVar);
                } else {
                    mjaVar = new eua(context12, null);
                    jwb.h(lvb.d6, null, mjaVar);
                }
                return wx6.h(mjaVar, mjaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                ara araVar = (ara) obj;
                if (i != 0) {
                    FrameLayout yx8Var = new yx8(context13, r10);
                    yx8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    araVar.k1 = textView5;
                    jwb.X(textView5, lvb.J5, araVar.H0);
                    araVar.k1.setTextSize(1, 14.0f);
                    araVar.k1.setGravity(17);
                    araVar.k1.setPadding(0, 0, 0, pl.M(8.0f));
                    yx8Var.addView(araVar.k1, j0f.c(40.0f, -1));
                    frameLayout3 = yx8Var;
                } else {
                    frameLayout3 = new xqa(54, araVar.H0, context13, false);
                }
                return new dd9(frameLayout3);
            case 16:
                return new dd9(new imb((jmb) obj, ((jmb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View mh3Var = i == 0 ? new mh3(context14, false) : new ff6(context14);
                mh3Var.setLayoutParams(new ge9(-1, -2));
                return new dd9(mh3Var);
            default:
                return new dd9(new jqc((lqc) obj, (Context) obj2));
        }
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                o82 o82Var = (o82) obj;
                vn8 vn8Var = o82Var.z1;
                boolean z = o82Var.J;
                int i2 = ue9Var.f;
                View view = ue9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                mo8 mo8Var = (mo8) view;
                                mo8Var.setTag(1);
                                CharSequence charSequence = o82Var.e0;
                                mo8Var.o(charSequence != null ? charSequence : "", ag6.M0(2131754467, null), false);
                                mo8Var.setTag(null);
                                if (!z) {
                                    mo8Var.e.a(vn8Var.b(-3), false);
                                }
                                o82Var.w0(ue9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = ue9Var.b();
                            mo8 mo8Var2 = (mo8) view;
                            mo8Var2.setTag(1);
                            mo8Var2.a.a(o82Var.n0, false);
                            int i3 = b2 - o82Var.F0;
                            mo8Var2.o(o82Var.W[i3], ag6.M0(z ? 2131743649 : 2131747448, null), true);
                            mo8Var2.setTag(null);
                            if (o82Var.w0 == b2) {
                                EditTextBoldCursor textView = mo8Var2.getTextView();
                                textView.requestFocus();
                                o82Var.d.v(textView);
                                o82Var.w0 = -1;
                            }
                            if (!z) {
                                mo8Var2.e.a(vn8Var.b(i3), false);
                            }
                            o82Var.w0(b2, view);
                            break;
                        }
                    } else {
                        mo8 mo8Var3 = (mo8) view;
                        mo8Var3.setTag(1);
                        CharSequence charSequence2 = o82Var.d0;
                        mo8Var3.o(charSequence2 != null ? charSequence2 : "", ag6.M0(2131746123, null), false);
                        mo8Var3.setTag(null);
                        mo8Var3.e.a(vn8Var.b(-2), false);
                        o82Var.w0(ue9Var.b(), view);
                        break;
                    }
                } else {
                    mo8 mo8Var4 = (mo8) view;
                    mo8Var4.setTag(1);
                    CharSequence charSequence3 = o82Var.c0;
                    mo8Var4.o(charSequence3 != null ? charSequence3 : "", ag6.M0(z ? 2131743647 : 2131746122, null), true);
                    mo8Var4.setTag(null);
                    o82Var.w0(ue9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (ue9Var.f == 3) {
                    hsb hsbVar = (hsb) ue9Var.a;
                    int b3 = ue9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = tla.a;
                                            hsbVar.setChecked(rc6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = tla.a;
                                        hsbVar.setChecked(rc6.e(2048));
                                        break;
                                    }
                                } else {
                                    hsbVar.setChecked(tla.y0);
                                    break;
                                }
                            } else {
                                hsbVar.setChecked(tla.x0);
                                break;
                            }
                        } else {
                            hsbVar.setChecked(tla.w0);
                            break;
                        }
                    } else {
                        hsbVar.setChecked(tla.z0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ue9Var.f == 3) {
                    hsb hsbVar2 = (hsb) ue9Var.a;
                    int b4 = ue9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            hsbVar2.setChecked(tla.V0);
                            break;
                        }
                    } else {
                        hsbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // yd9
    public final void z(ue9 ue9Var) {
        switch (this.c) {
            case 1:
                o82 o82Var = (o82) this.e;
                int i = ue9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((mo8) ue9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (o82Var.U) {
                            g82 g82Var = o82Var.O;
                            if (g82Var != null) {
                                g82Var.f();
                            }
                            o82Var.n0(true);
                        }
                        o82Var.s1 = null;
                        textView.clearFocus();
                        o82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public q30(no4 no4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = no4Var;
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
