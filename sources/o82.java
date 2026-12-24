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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o82 extends ai9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public o82(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        di3 di3Var = new di3();
        di3Var.a = wi6.M0(2131743648, null);
        di3Var.b = wi6.M0(2131743640, null);
        di3Var.c = (byte) 0;
        di3Var.d = (byte) 0;
        di3Var.e = true;
        di3Var.f = false;
        di3Var.g = (byte) 0;
        di3Var.h = currentTimeMillis;
        di3Var.i = false;
        di3Var.j = false;
        di3Var.k = 2;
        arrayList.add(di3Var);
        di3 di3Var2 = new di3();
        di3Var2.a = wi6.M0(2131743647, null);
        di3Var2.b = wi6.M0(2131743639, null);
        di3Var2.c = (byte) 1;
        di3Var2.d = (byte) 2;
        di3Var2.e = false;
        di3Var2.f = false;
        di3Var2.g = (byte) 0;
        di3Var2.h = currentTimeMillis - 3600;
        di3Var2.i = false;
        di3Var2.j = false;
        di3Var2.k = -1;
        arrayList.add(di3Var2);
        di3 di3Var3 = new di3();
        di3Var3.a = wi6.M0(2131743646, null);
        di3Var3.b = wi6.M0(2131743638, null);
        di3Var3.c = (byte) 2;
        di3Var3.d = (byte) 3;
        di3Var3.e = false;
        di3Var3.f = true;
        di3Var3.g = (byte) 0;
        di3Var3.h = currentTimeMillis - 7200;
        di3Var3.i = false;
        di3Var3.j = true;
        di3Var3.k = -1;
        arrayList.add(di3Var3);
        di3 di3Var4 = new di3();
        di3Var4.a = wi6.M0(2131743645, null);
        di3Var4.b = wi6.M0(2131743637, null);
        di3Var4.c = (byte) 3;
        di3Var4.d = (byte) 0;
        di3Var4.e = false;
        di3Var4.f = false;
        di3Var4.g = (byte) 2;
        di3Var4.h = currentTimeMillis - 10800;
        di3Var4.i = false;
        di3Var4.j = false;
        di3Var4.k = -1;
        arrayList.add(di3Var4);
        di3 di3Var5 = new di3();
        di3Var5.a = wi6.M0(2131743644, null);
        di3Var5.b = wi6.M0(2131743636, null);
        di3Var5.c = (byte) 4;
        di3Var5.d = (byte) 0;
        di3Var5.e = false;
        di3Var5.f = false;
        di3Var5.g = (byte) 1;
        di3Var5.h = currentTimeMillis - 14400;
        di3Var5.i = false;
        di3Var5.j = false;
        di3Var5.k = 2;
        arrayList.add(di3Var5);
        di3 di3Var6 = new di3();
        di3Var6.a = wi6.M0(2131743643, null);
        di3Var6.b = wi6.M0(2131743635, null);
        di3Var6.c = (byte) 5;
        di3Var6.d = (byte) 0;
        di3Var6.e = false;
        di3Var6.f = false;
        di3Var6.g = (byte) 0;
        di3Var6.h = currentTimeMillis - 18000;
        di3Var6.i = false;
        di3Var6.j = false;
        di3Var6.k = -1;
        arrayList.add(di3Var6);
        di3 di3Var7 = new di3();
        di3Var7.a = wi6.M0(2131743642, null);
        di3Var7.b = wi6.M0(2131743634, null);
        di3Var7.c = (byte) 6;
        di3Var7.d = (byte) 0;
        di3Var7.e = false;
        di3Var7.f = false;
        di3Var7.g = (byte) 0;
        di3Var7.h = currentTimeMillis - 21600;
        di3Var7.i = true;
        di3Var7.j = false;
        di3Var7.k = -1;
        arrayList.add(di3Var7);
        di3 di3Var8 = new di3();
        di3Var8.a = wi6.M0(2131743641, null);
        di3Var8.b = wi6.M0(2131743633, null);
        di3Var8.c = (byte) 0;
        di3Var8.d = (byte) 0;
        di3Var8.e = false;
        di3Var8.f = false;
        di3Var8.g = (byte) 0;
        di3Var8.h = currentTimeMillis - 25200;
        di3Var8.i = true;
        di3Var8.j = false;
        di3Var8.k = -1;
        arrayList.add(di3Var8);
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
    private final void G(cj9 cj9Var, int i) {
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
        int i31 = cj9Var.f;
        if (i31 == 0) {
            jm5 jm5Var = (jm5) cj9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                jm5Var.setText(wi6.M0(2131747502, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                jm5Var.setText(wi6.M0(2131748891, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                jm5Var.setText(wi6.M0(2131750841, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                jm5Var.setText(wi6.M0(2131747484, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                jm5Var.setText(wi6.M0(2131745707, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                jm5Var.setText(wi6.M0(2131742752, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                jm5Var.setText(wi6.M0(2131753719, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    jm5Var.setText(wi6.M0(2131744920, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            kxb kxbVar = (kxb) cj9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = pk7.u1(i2).Z3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                kxbVar.f(wi6.M0(2131748887, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                kxbVar.f(wi6.M0(2131748886, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                kxbVar.f(wi6.M0(2131748888, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                kxbVar.g(wi6.M0(2131748890, null), wi6.M0(2131748889, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                kxbVar.f(wi6.M0(2131751746, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                kxbVar.f(wi6.M0(2131746820, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                kxbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                kxbVar.g(wi6.M0(2131747469, "NotificationsService"), wi6.M0(2131747466, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.N3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                kxbVar.g(wi6.M0(2131747468, "NotificationsServiceConnection"), wi6.M0(2131747467, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.O3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                kxbVar.f(wi6.M0(2131753717, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                kxbVar.f(wi6.M0(2131753718, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                kxbVar.f(wi6.M0(2131753716, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                kxbVar.f(wi6.M0(2131748885, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                kxbVar.f(wi6.M0(2131743091, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                kxbVar.f(wi6.M0(2131754287, "AllAccounts"), pk7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            rxb rxbVar = (rxb) cj9Var.a;
            rxbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                rxbVar.a(wi6.M0(2131745701, "ResetAllNotifications"), wi6.M0(2131743363, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    wxb wxbVar = (wxb) cj9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        wxbVar.setText(wi6.M0(2131744919, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            fzb fzbVar = (fzb) cj9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = pk7.u1(i30).Z3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", wi6.M0(2131751555, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = wi6.M0(2131747748, "NoSound");
                }
                fzbVar.c(wi6.M0(2131742714, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    fzbVar.c(wi6.M0(2131745865, "RepeatNotifications"), i32 == 0 ? wi6.M0(2131745864, "RepeatNotificationsNever") : i32 < 60 ? wi6.G(i32, "Minutes", new Object[0]) : wi6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                fzbVar.c(wi6.M0(2131743091, "Vibrate"), wi6.M0(2131743090, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                fzbVar.c(wi6.M0(2131743091, "Vibrate"), wi6.M0(2131744950, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                fzbVar.c(wi6.M0(2131743091, "Vibrate"), wi6.M0(2131743089, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                fzbVar.c(wi6.M0(2131743091, "Vibrate"), wi6.M0(2131748392, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                fzbVar.c(wi6.M0(2131743091, "Vibrate"), wi6.M0(2131747414, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        iy7 iy7Var = (iy7) cj9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = pk7.u1(i15).Z3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = wi6.M0(2131747471, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = wi6.M0(2131747525, null);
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
                        M0 = wi6.M0(2131747529, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = wi6.M0(2131747514, null);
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
                            sb.append(wi6.M0(2131747485, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(wi6.M0(2131747487, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = wi6.e1(i21);
                            sb.append(wi6.a0("NotificationsOffUntil", null, 2131747486, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(wi6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(wi6.M0(2131743738, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(wi6.M0(2131747487, "NotificationsOff"));
                        } else {
                            sb.append(wi6.M0(2131747485, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(wi6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(wi6.M0(2131747487, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(wi6.M0(2131747528, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(wi6.M0(2131747527, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                iy7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = wi6.M0(2131747500, null);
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
        iy7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(cj9 cj9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = true;
        if (i9 == 0) {
            kxb kxbVar = (kxb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                kxbVar.f(wi6.M0(2131743350, null), hqa.B, false);
                return;
            }
            if (i == passcodeActivity.O) {
                kxbVar.f(wi6.M0(2131745431, null), hqa.y, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = wi6.M0(2131742636, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    kxbVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = wi6.M0(2131742637, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            kxbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            fzb fzbVar = (fzb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                fzbVar.b(wi6.M0(2131752519, null), true);
                if (hqa.q.isEmpty()) {
                    int i10 = p0c.y6;
                    fzbVar.setTag(Integer.valueOf(i10));
                    r1c.X(fzbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = p0c.A6;
                    fzbVar.setTag(Integer.valueOf(i11));
                    r1c.X(fzbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = hqa.w;
                fzbVar.c(wi6.M0(2131753786, null), i12 == 0 ? wi6.a0("AutoLockDisabled", null, 2131753785, new Object[0]) : i12 < 3600 ? wi6.a0("AutoLockInTime", null, 2131753784, wi6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? wi6.a0("AutoLockInTime", null, 2131753784, wi6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : wi6.a0("AutoLockInTime", null, 2131753784, wi6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = p0c.A6;
                fzbVar.setTag(Integer.valueOf(i13));
                r1c.X(fzbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                fzbVar.b(wi6.M0(2131751389, null), false);
                int i14 = p0c.k7;
                fzbVar.setTag(Integer.valueOf(i14));
                r1c.X(fzbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    a98 a98Var = (a98) view;
                    a98Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    a98Var.a.d();
                    return;
                }
                return;
            }
            jm5 jm5Var = (jm5) view;
            jm5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                jm5Var.setText(wi6.M0(2131745433, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    jm5Var.setText(wi6.M0(2131742549, null));
                    return;
                }
                return;
            }
        }
        wxb wxbVar = (wxb) view;
        if (i == passcodeActivity.H) {
            wxbVar.setText(wi6.M0(2131747248, null));
            wxbVar.setBackground(null);
            wxbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            wxbVar.setText(wi6.M0(2131753783, null));
            wxbVar.getTextView().setGravity(wi6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            wxbVar.setText(wi6.M0(2131742548, null));
            wxbVar.getTextView().setGravity(wi6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            wxbVar.setText(wi6.M0(2131745432, null));
            wxbVar.getTextView().setGravity(wi6.a0 ? 5 : 3);
        }
    }

    private final void I(cj9 cj9Var, int i) {
        jj8 jj8Var = (jj8) this.e;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ti8 ti8Var = (ti8) view;
                ti8Var.setTag(Integer.valueOf(i));
                if (i == jj8Var.E) {
                    ti8Var.a(jj8Var.O, wi6.M0(2131743589, null));
                    return;
                } else {
                    if (i == jj8Var.F) {
                        ti8Var.a(jj8Var.P, wi6.M0(2131743590, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ui8 ui8Var = (ui8) view;
        ui8Var.setTag(Integer.valueOf(i));
        if (i == jj8Var.b) {
            ui8Var.a(wi6.M0(2131751082, null), 0, jj8Var.H);
            return;
        }
        if (i == jj8Var.r) {
            ui8Var.a(wi6.M0(2131748974, null), -100, jj8Var.Q);
            return;
        }
        if (i == jj8Var.d) {
            ui8Var.a(wi6.M0(2131751725, null), -100, jj8Var.J);
            return;
        }
        if (i == jj8Var.c) {
            ui8Var.a(wi6.M0(2131750813, null), -100, jj8Var.I);
            return;
        }
        if (i == jj8Var.f) {
            ui8Var.a(wi6.M0(2131742323, null), -100, jj8Var.K);
            return;
        }
        if (i == jj8Var.e) {
            ui8Var.a(wi6.M0(2131745537, null), -100, jj8Var.L);
            return;
        }
        if (i == jj8Var.w) {
            ui8Var.a(wi6.M0(2131742998, null), 0, jj8Var.S);
            return;
        }
        if (i == jj8Var.s) {
            ui8Var.a(wi6.M0(2131745049, null), -100, jj8Var.R);
            return;
        }
        if (i == jj8Var.x) {
            ui8Var.a(wi6.M0(2131749213, null), 0, jj8Var.T);
            return;
        }
        if (i == jj8Var.y) {
            ui8Var.a(wi6.M0(2131744951, null), 0, jj8Var.V);
        } else if (i == jj8Var.h) {
            ui8Var.a(wi6.M0(2131750802, null), 0, jj8Var.M);
        } else if (i == jj8Var.n) {
            ui8Var.a(wi6.M0(2131744848, null), 0, jj8Var.N);
        }
    }

    private final void J(cj9 cj9Var, int i) {
        boolean R0;
        rj8 rj8Var = (rj8) this.e;
        mv6 mv6Var = rj8Var.K;
        ArrayList arrayList = rj8Var.n;
        ArrayList arrayList2 = rj8Var.c;
        HashMap hashMap = rj8Var.b;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            li8 li8Var = (li8) view;
            li8Var.setItemSize(rj8Var.S);
            li8Var.setUnderColor(p0c.v0(null, rj8Var.v0, false));
            mf0 imageView = li8Var.getImageView();
            li8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (mv6Var != null) {
                xv6 xv6Var = (xv6) mv6Var.e.get(i);
                li8Var.h(xv6Var, arrayList2.size() > 1, true, false, false);
                int i3 = xv6Var.C;
                li8Var.e(rj8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                R0 = PhotoViewer.R0(xv6Var.I);
            } else {
                bw6 bw6Var = (bw6) rj8Var.f.get(i);
                li8Var.i(bw6Var);
                li8Var.getVideoInfoContainer().setVisibility(4);
                li8Var.e(rj8Var.e ? arrayList2.indexOf(bw6Var.B) : -1, hashMap.containsKey(bw6Var.B), false);
                R0 = PhotoViewer.R0(bw6Var.g());
            }
            imageView.getImageReceiver().t0(!R0, true);
            li8Var.getCheckBox().setVisibility((rj8Var.U != 0 || R0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = rj8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            xv6 xv6Var2 = (xv6) mv6Var.e.get(i);
            jqa jqaVar = (jqa) view;
            jqaVar.setPhotoEntry(xv6Var2);
            jqaVar.b(hashMap.containsKey(Integer.valueOf(xv6Var2.C)), false);
            jqaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            gxb gxbVar = (gxb) view;
            if (i < arrayList.size()) {
                gxbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                gxbVar.o(R.drawable.msg_clear_recent, wi6.M0(2131752023, null), false);
            }
        }
    }

    private final void K(cj9 cj9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        wj8 wj8Var = (wj8) cj9Var.a;
        int M = bm.M(85.0f);
        int M2 = i != 0 ? bm.M(6.0f) : 0;
        wj8Var.f = M;
        yi2 yi2Var = wj8Var.c;
        mf0 mf0Var = wj8Var.a;
        vj8 vj8Var = wj8Var.e;
        wj8Var.h = M2;
        ((FrameLayout.LayoutParams) wj8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) mf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) vj8Var.getLayoutParams()).rightMargin = M2;
        mf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof xv6)) {
            if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                wj8Var.setTag(bw6Var);
                wj8Var.setImage(bw6Var);
                vj8Var.setVisibility(4);
                yi2Var.a.f(-1, true, false);
                yi2Var.setVisibility(0);
                return;
            }
            return;
        }
        xv6 xv6Var = (xv6) obj;
        int i2 = xv6Var.C;
        wj8Var.setTag(xv6Var);
        vj8Var.setVisibility(4);
        String str = xv6Var.c;
        if (str != null) {
            mf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (xv6Var.I != null) {
            mf0Var.s(xv6Var.J, xv6Var.K, true);
            if (!xv6Var.b || xv6Var.d()) {
                StringBuilder m = nu9.m(i2, "thumb://", ":");
                m.append(xv6Var.I);
                mf0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                vj8Var.setVisibility(0);
                wj8Var.d.setText(bm.h0(xv6Var.E, false, false));
                mf0Var.p("vthumb://" + i2 + ":" + xv6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            mf0Var.setImageResource(R.drawable.nophotos);
        }
        yi2Var.a.f(-1, true, false);
        yi2Var.setVisibility(0);
    }

    private final void L(cj9 cj9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        switch (i4) {
            case 1:
                fzb fzbVar = (fzb) view;
                r1c.X(fzbVar.getTextView(), p0c.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    fzbVar.b(wi6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    r1c.X(fzbVar.getTextView(), p0c.j7, null);
                    fzbVar.b(wi6.M0(2131751536, null), false);
                    break;
                }
                break;
            case 2:
                jm5 jm5Var = (jm5) view;
                if (i == proxyListActivity.h) {
                    jm5Var.setText(wi6.M0(2131746197, null));
                    break;
                }
                break;
            case 3:
                kxb kxbVar = (kxb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    kxbVar.f(wi6.M0(2131743260, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    kxbVar.f(wi6.M0(2131743262, null), hqa.X0, true);
                    break;
                }
                break;
            case 4:
                wxb wxbVar = (wxb) view;
                if (i == proxyListActivity.y) {
                    wxbVar.setText(wi6.M0(2131746195, null));
                    break;
                }
                break;
            case 5:
                j89 j89Var = (j89) view;
                gqa gqaVar = (gqa) arrayList2.get(i - proxyListActivity.n);
                j89Var.setProxy(gqaVar);
                j89Var.setChecked(hqa.y1 == gqaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                j89Var.h = contains;
                j89Var.f.a(contains, false);
                j89Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    rya ryaVar = (rya) view;
                    ArrayList arrayList3 = new ArrayList(k89.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = wi6.a0(null, null, 2131746194, arrayList3.get(i5));
                    }
                    ryaVar.setCallback(new ze8((byte) 14));
                    ryaVar.b(hqa.Y0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(cj9 cj9Var, int i) {
        mrb mrbVar = (mrb) cj9Var.a;
        nrb nrbVar = (nrb) this.d;
        ArrayList arrayList = nrbVar.x;
        String str = arrayList == null ? null : ((qz6) arrayList.get(i)).a;
        int direction = nrbVar.getDirection();
        int i2 = mrb.h;
        mrbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            mrbVar.setImageDrawable(sy3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = mrbVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    mrbVar.setImageDrawable(qm.m(znc.t0, parseLong, null, mrbVar.f.d()));
                }
            } catch (Exception unused) {
                mrbVar.setImageDrawable(null);
            }
        }
        if (mrbVar.d != direction) {
            mrbVar.d = direction;
            mrbVar.requestLayout();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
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
                int b2 = cj9Var.b();
                q82 q82Var = (q82) obj;
                if (b2 == q82Var.G0 || b2 == q82Var.S0 || b2 == q82Var.N0 || b2 == q82Var.R0 || b2 == q82Var.O0 || b2 == q82Var.T0 || b2 == q82Var.P0 || b2 == q82Var.Q0 || b2 == q82Var.U0 || b2 == q82Var.V0 || b2 == q82Var.Z0.b || b2 == q82Var.Y0.b || b2 == q82Var.X0) {
                    break;
                }
                break;
            case 1:
                int b3 = cj9Var.b();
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
                int b4 = cj9Var.b();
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
                if (vu8.G(3)[cj9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = cj9Var.b();
                fp6 fp6Var = (fp6) obj;
                if (b5 == fp6Var.c || b5 == fp6Var.d || b5 == fp6Var.e || b5 == fp6Var.f || b5 == fp6Var.h || b5 == fp6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = cj9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.E && b6 != notificationsSettingsActivity.F && b6 != notificationsSettingsActivity.L && b6 != notificationsSettingsActivity.N && b6 != notificationsSettingsActivity.T && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.M && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.G && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.U && b6 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 8:
                int b7 = cj9Var.b();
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
                rj8 rj8Var = (rj8) obj;
                if (rj8Var.K == null) {
                    if (TextUtils.isEmpty(rj8Var.w)) {
                        if (cj9Var.f != 3) {
                        }
                    } else if (cj9Var.b() >= rj8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = cj9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (cj9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (cj9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        dxa dxaVar;
        dxa dxaVar2;
        dxa dxaVar3;
        dxa dxaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        dxaVar = ((e) proxyListActivity).simpleActionBar;
        boolean L = dxaVar.L();
        if (size <= 0) {
            if (L) {
                dxaVar2 = ((e) proxyListActivity).simpleActionBar;
                dxaVar2.K();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        dxaVar3 = ((e) proxyListActivity).simpleActionBar;
        dxaVar3.X(size, L);
        if (L) {
            return;
        }
        dxaVar4 = ((e) proxyListActivity).simpleActionBar;
        dxaVar4.e0();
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
        gqa gqaVar = (gqa) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(gqaVar)) {
            arrayList.remove(gqaVar);
        } else {
            arrayList.add(gqaVar);
        }
        h(i, 1);
        E();
    }

    @Override // gi9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((q82) obj).c1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).U;
            case 3:
                return ((ck4) obj).h.size();
            case 4:
                int size = ((yk4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((hp4) obj).F.size();
            case 6:
                return ((fp6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                if (((ei8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((jj8) obj).G;
            case 11:
                rj8 rj8Var = (rj8) obj;
                ArrayList arrayList = rj8Var.n;
                ArrayList arrayList2 = rj8Var.f;
                mv6 mv6Var = rj8Var.K;
                if (mv6Var != null) {
                    return mv6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!rj8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(rj8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                qn8 qn8Var = photoViewer.d;
                if (qn8Var == null || qn8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return qk6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((nrb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((nwc) obj).h.size();
        }
    }

    @Override // gi9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((ck4) obj).m0.get(i);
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
                return ((gqa) proxyListActivity.G.get(i - r2)).hashCode();
            case 15:
                if (((nrb) this.d).x == null) {
                    return 0L;
                }
                return ((qz6) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((kwc) ((nwc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // gi9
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
                q82 q82Var = (q82) obj;
                if (i == q82Var.N0 || i == q82Var.R0 || i == q82Var.S0 || i == q82Var.O0 || i == q82Var.P0 || i == q82Var.Q0 || i == q82Var.T0 || i == q82Var.Y0.b || i == q82Var.Z0.b) {
                    return 10;
                }
                if (i == q82Var.x0 || i == q82Var.E0 || i == q82Var.I0 || i == q82Var.A0) {
                    return 0;
                }
                if (i == q82Var.D0) {
                    return 1;
                }
                if (i == q82Var.H0 || i == q82Var.J0 || i == q82Var.C0 || i == q82Var.W0) {
                    return 2;
                }
                if (i == q82Var.G0 || i == q82Var.U0 || i == q82Var.X0) {
                    return 3;
                }
                if (i == q82Var.y0) {
                    return 4;
                }
                if (i == q82Var.z0) {
                    return 11;
                }
                if (i == q82Var.B0) {
                    return 7;
                }
                if (i == q82Var.K0 || i == q82Var.L0 || i == q82Var.V0) {
                    return 6;
                }
                if (i == q82Var.M0) {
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
                return vu8.F(((zo4) ((hp4) obj).F.get(i)).b);
            case 6:
                fp6 fp6Var = (fp6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == fp6Var.c || i == fp6Var.d || i == fp6Var.e || i == fp6Var.f || i == fp6Var.h) {
                    return 1;
                }
                if (i == fp6Var.n) {
                    return 2;
                }
                return i != fp6Var.r ? 4 : 3;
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
                jj8 jj8Var = (jj8) obj;
                return (i == jj8Var.E || i == jj8Var.F) ? 1 : 0;
            case 11:
                rj8 rj8Var = (rj8) obj;
                ArrayList arrayList = rj8Var.f;
                if (rj8Var.Z) {
                    return 2;
                }
                if (rj8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i == rj8Var.n.size() ? 4 : 3;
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        nt3 o;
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
        nt3 o2;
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
        gxb gxbVar;
        int i32;
        TextView textView;
        mwc mwcVar;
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
                q82 q82Var = (q82) obj2;
                boolean z8 = q82Var.q0;
                pqc pqcVar = q82Var.Y0;
                pqc pqcVar2 = q82Var.Z0;
                k0c k0cVar = q82Var.c;
                boolean z9 = q82Var.J;
                int i35 = cj9Var.f;
                View view = cj9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        ks8 ks8Var = (ks8) view;
                                        ks8Var.setDivider(false);
                                        if (i == q82Var.N0) {
                                            ks8Var.a(wi6.M0(2131746716, null), wi6.M0(2131746715, null), ms5.c, R.drawable.filled_poll_view_24, !q82Var.m0);
                                        } else {
                                            if (i == q82Var.R0) {
                                                ks8Var.a(wi6.M0(2131746741, null), wi6.M0(2131746740, null), ms5.f, R.drawable.filled_poll_multiple_24, q82Var.n0);
                                            } else if (i == q82Var.P0) {
                                                ks8Var.a(wi6.M0(2131746739, null), wi6.M0(2131746738, null), ms5.w, R.drawable.filled_poll_revote_24, q82Var.g0);
                                            } else if (i == q82Var.O0) {
                                                ks8Var.a(wi6.M0(2131746743, null), wi6.M0(2131746742, null), ms5.s, R.drawable.filled_poll_add_24, q82Var.i0);
                                            } else if (i == q82Var.Q0) {
                                                ks8Var.a(wi6.M0(2131746714, null), wi6.M0(2131746713, null), ms5.h, R.drawable.filled_poll_shuffle_24, q82Var.h0);
                                            } else if (i == q82Var.S0) {
                                                ks8Var.a(wi6.M0(2131746718, null), wi6.M0(2131746717, null), ms5.n, R.drawable.filled_poll_correct_24, q82Var.o0);
                                            } else if (i == pqcVar2.b) {
                                                ks8Var.a(wi6.M0(2131746729, null), wi6.M0(2131746728, null), ms5.e, R.drawable.filled_location, pqcVar2.a);
                                            } else if (i == pqcVar.b) {
                                                ks8Var.a(wi6.M0(2131746721, null), wi6.M0(2131746720, null), ms5.d, R.drawable.msg_folders_groups, pqcVar.a);
                                            } else if (i == q82Var.T0) {
                                                ks8Var.a(wi6.M0(2131746727, null), wi6.M0(2131746726, null), ms5.r, R.drawable.filled_poll_deadline_24, (q82Var.j0 == 0 && q82Var.k0 == 0) ? false : true);
                                                ks8Var = ks8Var;
                                                ks8Var.setDivider((q82Var.j0 == 0 && q82Var.k0 == 0) ? false : true);
                                            }
                                            ks8Var = ks8Var;
                                        }
                                        if (i == q82Var.S0) {
                                            ks8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == q82Var.O0) {
                                            Switch checkBox = ks8Var.getCheckBox();
                                            if (!q82Var.o0 && !q82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            ks8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                gxb gxbVar2 = (gxb) view;
                                if (i == q82Var.X0) {
                                    String M04 = wi6.M0(2131746737, null);
                                    ArrayList arrayList = q82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        i0 = wi6.M0(2131745401, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? wi6.i0(2131750472, (String) arrayList.get(0)) : wi6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    gxbVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == q82Var.U0) {
                                    q82Var.i0(gxbVar2, false);
                                    break;
                                } else {
                                    gxbVar2.g(-1, p0c.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = p0c.u0(p0c.H6, k0cVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.e7, k0cVar), mode));
                                    q82Var.A1 = drawable;
                                    q82Var.B1 = drawable2;
                                    gxbVar2.p(wi6.M0(z9 ? 2131743543 : 2131754464, null), new jp2(drawable, drawable2), false);
                                    gxbVar2.y = 20;
                                    gxbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            wxb wxbVar = (wxb) view;
                            wxbVar.setFixedSize(0);
                            new jp2(new ColorDrawable(p0c.u0(p0c.U6, k0cVar)), p0c.X0(context, R.drawable.greydivider_bottom, p0c.V6)).x = true;
                            if (i == q82Var.C0) {
                                wxbVar.setText(wi6.M0(2131754465, null));
                                break;
                            } else if (i == q82Var.J0) {
                                wxbVar.setFixedSize(12);
                                wxbVar.setText(null);
                                break;
                            } else {
                                int i36 = q82Var.V - q82Var.b0;
                                if (i36 <= 0) {
                                    wxbVar.setText(wi6.M0(z9 ? 2131743583 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    wxbVar.setText(wi6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == q82Var.W0) {
                                    wxbVar.setText(wi6.M0(2131746730, null));
                                    break;
                                } else {
                                    wxbVar.setText(wi6.a0(null, null, 2131754463, wi6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        kxb kxbVar = (kxb) view;
                        if (i == q82Var.K0) {
                            kxbVar.f(wi6.M0(2131743568, null), q82Var.r0, q82Var.L0 != -1);
                            kxbVar.e(null, true);
                            break;
                        } else if (i == q82Var.L0) {
                            kxbVar.f(wi6.M0(2131743567, null), q82Var.s0, false);
                            kxbVar.e(null, true);
                            break;
                        } else if (i == q82Var.V0) {
                            kxbVar.f(wi6.M0(2131746731, null), q82Var.l0, false);
                            kxbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    jm5 jm5Var = (jm5) view;
                    if (i == q82Var.x0) {
                        jm5Var.getTextView().setGravity(19);
                        jm5Var.setText(wi6.M0(z9 ? 2131743529 : 2131746757, null));
                        break;
                    } else if (i == q82Var.A0) {
                        jm5Var.getTextView().setGravity(19);
                        jm5Var.setText(wi6.M0(2131754466, null));
                        break;
                    } else {
                        jm5Var.getTextView().setGravity((wi6.a0 ? 5 : 3) | 16);
                        if (i == q82Var.E0) {
                            if (z8) {
                                jm5Var.setText(wi6.M0(2131746039, null));
                                break;
                            } else {
                                jm5Var.setText(wi6.M0(z9 ? 2131743547 : 2131754231, null));
                                break;
                            }
                        } else if (i == q82Var.I0) {
                            jm5Var.setText(wi6.M0(2131745079, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                nt3 nt3Var = dataAutoDownloadActivity.H;
                int i38 = cj9Var.f;
                View view2 = cj9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    wxb wxbVar2 = (wxb) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        wxbVar2.setText(wi6.M0(2131753829, null));
                                        wxbVar2.setFixedSize(0);
                                        wxbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                wxbVar2.setText(wi6.M0(2131753809, null));
                                            } else if (i37 == 1) {
                                                wxbVar2.setText(wi6.M0(2131753804, null));
                                            } else if (i37 == 2) {
                                                wxbVar2.setText(wi6.M0(2131753807, null));
                                            }
                                            wxbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            wxbVar2.setText(null);
                                            wxbVar2.setFixedSize(12);
                                            wxbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                iy7 iy7Var = (iy7) view2;
                                iy7Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = wi6.M0(2131753803, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = wi6.M0(2131753792, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = wi6.M0(2131753795, null);
                                            iy7Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = wi6.M0(2131753824, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ot3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ot3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ot3.q(i7).o();
                                }
                                long j = o.b[ot3.x(i6)];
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
                                                    sb.append(wi6.M0(2131753827, null));
                                                } else if (i39 == 1) {
                                                    sb.append(wi6.M0(2131753800, null));
                                                } else if (i39 == 2) {
                                                    sb.append(wi6.M0(2131753821, null));
                                                } else if (i39 == 3) {
                                                    sb.append(wi6.M0(2131753828, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(wi6.M0(2131753812, null));
                                            } else {
                                                sb.append(wi6.a0("AutoDownloadUpToOnAllChats", null, 2131753793, bm.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(wi6.M0(2131753814, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(wi6.a0("AutoDownloadOnFor", null, 2131753811, sb.toString())) : new StringBuilder(wi6.a0("AutoDownloadOnUpToFor", null, 2131753806, bm.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(wi6.a0("AutoDownloadOn", null, 2131753813, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(wi6.a0("AutoDownloadOff", null, 2131753814, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    iy7Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                iy7Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.s0((rya) view2);
                            break;
                        }
                    } else {
                        jm5 jm5Var2 = (jm5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            jm5Var2.setText(wi6.M0(2131753825, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            jm5Var2.setText(wi6.M0(2131753794, null));
                            break;
                        }
                    }
                } else {
                    kxb kxbVar2 = (kxb) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        kxbVar2.setDrawCheckRipple(true);
                        kxbVar2.f(wi6.M0(2131753816, null), nt3Var.g, false);
                        kxbVar2.setTag(Integer.valueOf(nt3Var.g ? p0c.Z5 : p0c.Y5));
                        r1c.h(nt3Var.g ? p0c.Z5 : p0c.Y5, null, kxbVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = cj9Var.f;
                View view3 = cj9Var.a;
                switch (i40) {
                    case 1:
                        fzb fzbVar = (fzb) view3;
                        fzbVar.setCanDisable(false);
                        r1c.X(fzbVar.getTextView(), p0c.A6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            fzbVar.setIcon(0);
                            int i41 = pk7.e1().getInt("VoipDataSaving", syc.c());
                            fzbVar.c(wi6.M0(2131742702, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : wi6.M0(2131743270, null) : wi6.M0(2131743273, null) : wi6.M0(2131743271, null) : wi6.M0(2131743272, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                fzbVar.setIcon(0);
                                fzbVar.b(wi6.M0(2131746193, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    fzbVar.setIcon(0);
                                    fzbVar.setCanDisable(true);
                                    r1c.X(fzbVar.getTextView(), p0c.j7, null);
                                    fzbVar.b(wi6.M0(2131745700, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        fzbVar.setIcon(0);
                                        fzbVar.b(wi6.M0(2131746435, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        jm5 jm5Var3 = (jm5) view3;
                        if (i == dataSettingsActivity.d) {
                            jm5Var3.setText(wi6.M0(2131753753, null));
                            break;
                        } else if (i == 0) {
                            jm5Var3.setText(wi6.M0(2131751632, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            jm5Var3.setText(wi6.M0(2131752571, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            jm5Var3.setText(wi6.M0(2131746203, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            jm5Var3.setText(wi6.M0(2131743915, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            jm5Var3.setText(wi6.M0(2131753750, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            jm5Var3.setText(wi6.M0(2131745508, null));
                            break;
                        }
                        break;
                    case 3:
                        kxb kxbVar3 = (kxb) view3;
                        if (i == dataSettingsActivity.E) {
                            kxbVar3.f(wi6.M0(2131751100, null), hqa.v0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                kxbVar3.f("(beta only) Show MKV as Video", hqa.x0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                kxbVar3.f("(beta only) Stream All Videos", hqa.w0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = wi6.M0(2131753751, null);
                                boolean z11 = hqa.a;
                                kxbVar3.f(M05, nf6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = wi6.M0(2131753749, null);
                                boolean z12 = hqa.a;
                                kxbVar3.f(M06, nf6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        wxb wxbVar3 = (wxb) view3;
                        if (i == dataSettingsActivity.I) {
                            wxbVar3.setText(wi6.M0(2131751114, null));
                            break;
                        }
                        break;
                    case 5:
                        iy7 iy7Var2 = (iy7) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = wi6.M0(2131745509, null);
                            d4a d4aVar = ycf.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = d4aVar.c(i31);
                            a = ycf.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = wi6.M0(2131745516, null);
                                d4a d4aVar2 = ycf.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = d4aVar2.c(i30);
                                a = ycf.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = wi6.M0(2131745518, null);
                                    d4a d4aVar3 = ycf.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = d4aVar3.c(i29);
                                    z3 = ycf.c.a();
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
                                                    sb2.append(wi6.M0(2131747794, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(wi6.M0(2131753802, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(wi6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", bm.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(wi6.M0(2131753823, null));
                                                        sb2.append(String.format(" (%1$s)", bm.j0(jArr[ot3.x(8)], true, false)));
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
                                    iy7Var2.setAnimationsEnabled(true);
                                    iy7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = wi6.M0(2131742258, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ot3.q(i27).N.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ot3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = wi6.M0(2131742260, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ot3.q(i25).O.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ot3.q(i26).p();
                                    } else {
                                        M02 = wi6.M0(2131742259, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = ot3.q(i22).P.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ot3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        iy7Var2.setAnimationsEnabled(true);
                                        iy7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    iy7Var2.setAnimationsEnabled(true);
                                    iy7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        iy7Var2.setAnimationsEnabled(true);
                        iy7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        gxb gxbVar3 = (gxb) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                gxbVar3.r(wi6.M0(2131744297, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                gxbVar = gxbVar3;
                                gxbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                gxbVar = gxbVar3;
                                String M07 = wi6.M0(2131744297, null);
                                long j2 = dataSettingsActivity.Y;
                                gxbVar.r(M07, j2 <= 0 ? "" : bm.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                gxbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            gxbVar = gxbVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                tdb c4 = tdb.c(i32);
                                gxbVar.r(wi6.M0(2131747960, null), bm.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(hqa.c0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(hqa.c0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    gxbVar.r(wi6.M0(2131744301, null), wi6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748860 : 2131745430, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                gxbVar = gxbVar;
                            }
                        }
                        gxbVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                ak4 ak4Var = (ak4) cj9Var.a;
                int id = ak4Var.b != null ? ak4Var.getId() : -1;
                yj4 yj4Var = (yj4) ((ck4) obj2).h.get(i);
                ak4Var.b = yj4Var;
                ak4Var.e = i;
                ak4Var.setContentDescription(yj4Var.b);
                ak4Var.requestLayout();
                boolean z18 = ak4Var.n;
                yj4 yj4Var2 = ak4Var.b;
                if (z18 != (yj4Var2 != null && yj4Var2.g)) {
                    bn.release(ak4Var, ak4Var.r);
                    bn.release(ak4Var, ak4Var.P);
                    bn.release(ak4Var, ak4Var.R);
                    bn.release(ak4Var, ak4Var.T);
                    if (ak4Var.m0) {
                        ak4Var.r = bn.update(ak4Var.b.g ? 26 : 0, ak4Var, ak4Var.r, ak4Var.s);
                        ak4Var.P = bn.update(ak4Var.b.g ? 26 : 0, ak4Var, ak4Var.P, ak4Var.Q);
                        ak4Var.R = bn.update(ak4Var.b.g ? 26 : 0, ak4Var, ak4Var.R, ak4Var.S);
                        ak4Var.T = bn.update(ak4Var.b.g ? 26 : 0, ak4Var, ak4Var.T, ak4Var.U);
                    }
                    ak4Var.n = ak4Var.b.g;
                }
                if (id != ak4Var.getId()) {
                    ak4Var.l0 = ak4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                ly0 ly0Var = (ly0) cj9Var.a;
                yk4 yk4Var = (yk4) obj2;
                ArrayList arrayList2 = yk4Var.r1;
                ArrayList arrayList3 = yk4Var.q1;
                if (i < arrayList3.size()) {
                    r1c.s(ly0Var.getImageView(), p0c.D5, null, PorterDuff.Mode.MULTIPLY);
                    vj7 vj7Var = (vj7) arrayList3.get(i);
                    r1c.X(ly0Var.getTextView(), p0c.d5, null);
                    int i44 = vj7Var.g;
                    int i45 = pk7.x5;
                    int i46 = i44 & 31;
                    ly0Var.a(fc7.M5(sy3.m(vj7Var.b, ly0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), vj7Var.c, ly0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new nr4(yk4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, vj7Var.m), false);
                    ly0Var.getTextView().setEmojiColor(p0c.u0(p0c.xi, yk4Var.H0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!vj7Var.a(k5.a(yk4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
                            z7 = false;
                        }
                    }
                    ly0Var.setChecked(z7);
                    break;
                } else {
                    ly0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = ly0Var.getImageView();
                    int i48 = p0c.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    r1c.x(imageView, drawable3, i48, null, mode2);
                    r1c.x(ly0Var.getImageView(), drawable4, p0c.e7, null, mode2);
                    jp2 jp2Var = new jp2(drawable3, drawable4);
                    r1c.X(ly0Var.getTextView(), p0c.k6, null);
                    ly0Var.a(wi6.M0(2131751672, null), 0, jp2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = cj9Var.a;
                zo4 zo4Var = (zo4) ((hp4) obj2).F.get(i);
                int i49 = zo4Var.b;
                so soVar = zo4Var.f;
                String str2 = zo4Var.a;
                int F = vu8.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            gp4 gp4Var = (gp4) view4;
                            gp4Var.f = str2.toString();
                            gp4Var.d = ((Float) soVar.get(null)).floatValue();
                            gp4Var.b = zo4Var.d;
                            gp4Var.c = zo4Var.e;
                            gp4Var.e = soVar;
                            gp4Var.invalidate();
                            break;
                        }
                    } else {
                        jm5 jm5Var4 = (jm5) view4;
                        jm5Var4.setTextColor(p0c.v0(null, p0c.F6, false));
                        jm5Var4.setText(str2);
                        break;
                    }
                } else {
                    md mdVar = (md) view4;
                    mdVar.setTextColor(p0c.v0(null, p0c.d5, false));
                    mdVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                fp6 fp6Var = (fp6) obj2;
                int i50 = cj9Var.f;
                View view5 = cj9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                wxb wxbVar4 = (wxb) view5;
                                if (i == fp6Var.s) {
                                    wxbVar4.setText(wi6.M0(2131748411, null));
                                    break;
                                }
                            }
                        } else {
                            fzb fzbVar2 = (fzb) view5;
                            if (i == fp6Var.r) {
                                r1c.X(fzbVar2.getTextView(), p0c.j7, null);
                                fzbVar2.b(wi6.M0(2131748410, null), false);
                                break;
                            }
                        }
                    } else {
                        rxb rxbVar = (rxb) view5;
                        if (i == fp6Var.c) {
                            rxbVar.b(R.drawable.msg_contact_add, wi6.M0(2131754461, null), wi6.M0(2131754460, null), true);
                            break;
                        } else if (i == fp6Var.d) {
                            rxbVar.b(R.drawable.msg_permissions, wi6.M0(2131745105, null), wi6.M0(2131745104, null), true);
                            break;
                        } else if (i == fp6Var.e) {
                            rxbVar.b(R.drawable.msg_clearcache, wi6.M0(2131752054, null), wi6.M0(2131752050, null), true);
                            break;
                        } else if (i == fp6Var.f) {
                            rxbVar.b(R.drawable.msg_newphone, wi6.M0(2131752512, null), wi6.M0(2131752511, null), true);
                            break;
                        } else if (i == fp6Var.h) {
                            rxbVar.b(R.drawable.msg_help, wi6.M0(2131751739, null), wi6.M0(2131751738, null), false);
                            break;
                        }
                    }
                } else {
                    jm5 jm5Var5 = (jm5) view5;
                    if (i == 0) {
                        jm5Var5.setText(wi6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 7:
                G(cj9Var, i);
                break;
            case 8:
                H(cj9Var, i);
                break;
            case 9:
                uj8 uj8Var = (uj8) cj9Var.a;
                ei8 ei8Var = (ei8) obj2;
                uj8Var.setAlbumsCount(ei8Var.n);
                while (true) {
                    byte b2 = ei8Var.n;
                    if (i33 >= b2) {
                        uj8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < ei8Var.d.size()) {
                            uj8Var.a(i33, (mv6) ei8Var.d.get(i51));
                        } else {
                            uj8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(cj9Var, i);
                break;
            case 11:
                J(cj9Var, i);
                break;
            case 12:
                K(cj9Var, i);
                break;
            case 13:
                L(cj9Var, i);
                break;
            case 14:
                hva hvaVar = (hva) obj2;
                int i52 = cj9Var.f;
                if (i52 == 0) {
                    ((eva) cj9Var.a).setDialog(hva.z0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = hvaVar.k1) != null) {
                    textView.setText(wi6.a0("SharingLiveLocationTitle", null, 2131744976, wi6.G(qk6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(cj9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (cj9Var.f == 0) {
                    ii3 ii3Var = (ii3) cj9Var.a;
                    ii3Var.s2 = i != arrayList4.size() - 1;
                    ii3Var.setDialog((di3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                lwc lwcVar = (lwc) cj9Var.a;
                nwc nwcVar = (nwc) obj2;
                kwc kwcVar = (kwc) nwcVar.h.get(i);
                lwcVar.a = kwcVar;
                lwcVar.setContentDescription(kwcVar.b);
                lwcVar.setAlpha(1.0f);
                lwcVar.requestLayout();
                if (nwcVar.n0 && (mwcVar = nwcVar.E) != null && mwcVar.t(i)) {
                    z5 = true;
                }
                lwcVar.setReordering(z5);
                break;
        }
    }

    @Override // gi9
    public final void w(cj9 cj9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = cj9Var.f;
                View view = cj9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    j89 j89Var = (j89) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != j89Var.h) {
                        j89Var.h = contains;
                        j89Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        j89Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (cj9Var.f != 3 || !list.contains(0)) {
                    t(cj9Var, i);
                    break;
                } else {
                    kxb kxbVar = (kxb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            kxbVar.setChecked(hqa.X0);
                            break;
                        }
                    } else {
                        kxbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(cj9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [j82] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View jm5Var;
        View view;
        FrameLayout frameLayout;
        View view2;
        View jm5Var2;
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        k0c k0cVar4;
        k0c k0cVar5;
        View kxbVar;
        ti8 ti8Var;
        ViewGroup viewGroup2;
        View aoaVar;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 17;
        byte b3 = 7;
        byte b4 = 6;
        byte b5 = 4;
        Object obj = this.e;
        final byte b6 = 0;
        final byte b7 = 2;
        final byte b8 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                q82 q82Var = (q82) obj;
                boolean z = q82Var.J;
                k0c k0cVar6 = q82Var.c;
                switch (i) {
                    case 0:
                        jm5Var = new jm5((Context) obj2, p0c.F6, 21, 15, false, q82Var.c);
                        break;
                    case 1:
                        View aoaVar2 = new aoa(context, (nu9) null);
                        new jp2(new ColorDrawable(p0c.u0(p0c.U6, k0cVar6)), p0c.X0(context, R.drawable.greydivider, p0c.V6)).x = true;
                        jm5Var = aoaVar2;
                        break;
                    case 2:
                        jm5Var = new wxb(context, k0cVar6);
                        break;
                    case 3:
                        jm5Var = new gxb(context, k0cVar6);
                        break;
                    case 4:
                    case 11:
                        k82 k82Var = new k82(this, (Context) obj2, q82Var.U ? 1 : 0, q82Var.c, i);
                        if (i == 11 && !z) {
                            k82Var.setTextRight(98);
                            k82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: j82
                                public final /* synthetic */ o82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b9 = b6;
                                    o82 o82Var = this.b;
                                    switch (b9) {
                                        case 0:
                                            ((q82) o82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((q82) o82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((q82) o82Var.e).l0(view3, (ms8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        k82Var.e();
                        k82Var.setIconsColor(p0c.i7);
                        k82Var.c(new l82(this, k82Var, i));
                        jm5Var = k82Var;
                        break;
                    case 5:
                    default:
                        n82 n82Var = new n82(this, (Context) obj2, q82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: j82
                            public final /* synthetic */ o82 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b9 = b7;
                                o82 o82Var = this.b;
                                switch (b9) {
                                    case 0:
                                        ((q82) o82Var.e).t0(-2);
                                        break;
                                    case 1:
                                        ((q82) o82Var.e).t0(-3);
                                        break;
                                    default:
                                        ((q82) o82Var.e).l0(view3, (ms8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, q82Var.c);
                        if (!z) {
                            n82Var.setTextRight(xw7.V1);
                            n82Var.b().setOnClickListener(new cd1((Object) this, (Object) n82Var, (byte) 12));
                        }
                        int i2 = p0c.i7;
                        n82Var.setIconsColor(i2);
                        yi2 yi2Var = n82Var.r;
                        if (yi2Var != null) {
                            yi2Var.getCheckBoxBase().i(bm.M(6.0f));
                            CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
                            float f = n82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        n82Var.getCheckBox().b(-1, i2, p0c.e7);
                        n82Var.c(new c00(this, n82Var, b7));
                        n82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = n82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, n82Var, b7));
                        textView.setOnKeyListener(new y6(n82Var, b7));
                        jm5Var = n82Var;
                        break;
                    case 6:
                        jm5Var = new kxb(context, k0cVar6);
                        break;
                    case 7:
                        m82 m82Var = new m82(this, context, q82Var.U ? 1 : 0);
                        m82Var.e();
                        if (!z) {
                            m82Var.setTextRight(98);
                            m82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: j82
                                public final /* synthetic */ o82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b9 = b8;
                                    o82 o82Var = this.b;
                                    switch (b9) {
                                        case 0:
                                            ((q82) o82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((q82) o82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((q82) o82Var.e).l0(view3, (ms8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        m82Var.setIconsColor(p0c.i7);
                        m82Var.c(new c00(this, m82Var, b8));
                        jm5Var = m82Var;
                        break;
                    case 8:
                        View i82Var = new i82(context, b6);
                        i82Var.setTag(-33024);
                        jm5Var = i82Var;
                        break;
                    case 9:
                        View wbVar = new wb(b4, context, this);
                        wbVar.setTag(-33024);
                        jm5Var = wbVar;
                        break;
                    case 10:
                        ks8 ks8Var = new ks8(context, k0cVar6);
                        ks8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        jm5Var = ks8Var;
                        break;
                }
                return j47.h(jm5Var, jm5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    kxb kxbVar2 = new kxb(context2);
                    kxbVar2.d(p0c.a6, p0c.I6, p0c.J6, p0c.K6, p0c.L6);
                    kxbVar2.setTypeface(bm.o());
                    kxbVar2.setHeight(56);
                    view = kxbVar2;
                } else if (i == 1) {
                    view = new aoa(context2, (nu9) null);
                } else if (i == 2) {
                    view = new jm5(context2);
                } else if (i != 3) {
                    view = i != 4 ? new wxb(context2) : new iy7(context2);
                } else {
                    rya ryaVar = new rya(context2, null);
                    ryaVar.setCallback(new uv2(this, (byte) 14));
                    view = ryaVar;
                }
                return j47.h(view, view, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View gxbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new gxb(context3) : new iy7(context3) : new wxb(context3) : new kxb(context3) : new jm5(context3, 22) : new fzb(context3) : new aoa(context3, (nu9) null);
                return j47.h(gxbVar, gxbVar, -1, -2);
            case 3:
                return new lh9(new ak4((ck4) obj, (Context) obj2));
            case 4:
                ly0 ly0Var = new ly0(0, null, (Activity) obj2);
                ly0Var.setBackground(null);
                ly0Var.setLayoutParams(new oi9(-1, -2));
                return new lh9(ly0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = vu8.F(vu8.G(3)[i]);
                if (F == 1) {
                    frameLayout = new jm5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new md(launchActivity, null);
                } else {
                    gp4 gp4Var = new gp4(launchActivity);
                    gp4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    gp4Var.h = textPaint;
                    textPaint.setTextSize(bm.M(16.0f));
                    q9a q9aVar = new q9a(launchActivity);
                    gp4Var.a = q9aVar;
                    q9aVar.setReportChanges(true);
                    q9aVar.setDelegate(new gm3(gp4Var, b5));
                    q9aVar.setImportantForAccessibility(2);
                    gp4Var.addView(q9aVar, n6f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = gp4Var;
                }
                frameLayout.setLayoutParams(new oi9(-1, -2));
                return new lh9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View jm5Var3 = new jm5(context4);
                    r1c.h(p0c.X5, null, jm5Var3);
                    view2 = jm5Var3;
                } else if (i == 1) {
                    rxb rxbVar = new rxb(context4);
                    rxbVar.setMultilineDetail(true);
                    r1c.h(p0c.X5, null, rxbVar);
                    view2 = rxbVar;
                } else if (i == 2) {
                    view2 = new aoa(context4, (nu9) null);
                } else if (i != 3) {
                    view2 = new wxb(context4);
                } else {
                    View fzbVar = new fzb(context4);
                    r1c.h(p0c.X5, null, fzbVar);
                    view2 = fzbVar;
                }
                return j47.h(view2, view2, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    k0cVar = ((e) notificationsSettingsActivity).resourceProvider;
                    jm5Var2 = new jm5(context5, k0cVar);
                } else if (i == 1) {
                    k0cVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    jm5Var2 = new kxb(context5, k0cVar2);
                } else if (i == 2) {
                    jm5Var2 = new rxb(context5);
                } else if (i == 3) {
                    k0cVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    jm5Var2 = new iy7(21, 64, k0cVar3, (Context) obj2, true);
                } else if (i == 4) {
                    jm5Var2 = new aoa(context5, (nu9) null);
                } else if (i != 5) {
                    k0cVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    jm5Var2 = new wxb(context5, k0cVar5);
                } else {
                    k0cVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    jm5Var2 = new fzb(0, k0cVar4, context5);
                }
                return new lh9(jm5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    kxbVar = new kxb(context6);
                } else if (i == 1) {
                    kxbVar = new fzb(context6);
                } else if (i == 3) {
                    kxbVar = new jm5(context6);
                } else if (i != 4) {
                    kxbVar = new wxb(context6);
                } else {
                    kxbVar = new a98(context6);
                    kxbVar.setTag(-33024);
                }
                return new lh9(kxbVar);
            case 9:
                Context context7 = (Context) obj2;
                uj8 uj8Var = new uj8(context7);
                uj8Var.e = new Paint();
                uj8Var.b = new mv6[4];
                uj8Var.a = new sj8[4];
                while (b6 < 4) {
                    uj8Var.a[b6] = new sj8(uj8Var, context7);
                    uj8Var.addView(uj8Var.a[b6]);
                    uj8Var.a[b6].setVisibility(4);
                    uj8Var.a[b6].setTag(Integer.valueOf(b6));
                    uj8Var.a[b6].setOnClickListener(new v17(uj8Var, (byte) 19));
                    b6++;
                }
                uj8Var.setDelegate(new e78(this, b4));
                return new lh9(uj8Var);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    k0c k0cVar7 = ((jj8) obj).J0;
                    ui8 ui8Var = new ui8(context8);
                    ui8Var.e = new ke7(ui8Var, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    ui8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    ui8Var.addView(textView2, n6f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    ui8Var.b = textView3;
                    r1c.X(textView3, p0c.ig, k0cVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    ui8Var.addView(textView3, n6f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    wi8 wi8Var = new wi8(context8);
                    Paint paint = new Paint();
                    wi8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    wi8Var.b = paint2;
                    wi8Var.c = bm.M(16.0f);
                    wi8Var.d = 0;
                    wi8Var.e = 0.0f;
                    wi8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    ui8Var.c = wi8Var;
                    ui8Var.addView(wi8Var, n6f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    ui8Var.setSeekBarDelegate(new e78(this, b3));
                    ti8Var = ui8Var;
                } else {
                    ti8 ti8Var2 = new ti8(context8);
                    ti8Var2.setOnClickListener(new v17(this, b2));
                    ti8Var = ti8Var2;
                }
                return new lh9(ti8Var);
            case 11:
                rj8 rj8Var = (rj8) obj;
                boolean z2 = rj8Var.s0;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    li8 li8Var = new li8(context9, null);
                    li8Var.setDelegate(new oj8(this));
                    li8Var.getCheckFrame().setVisibility(rj8Var.U != 0 ? 8 : 0);
                    viewGroup2 = li8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context9);
                    frameLayout3.setLayoutParams(new oi9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, n6f.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new jqa(1, null, context9);
                } else if (i != 3) {
                    ks3 ks3Var = new ks3(context9, null);
                    ks3Var.setForceDarkTheme(z2);
                    viewGroup2 = ks3Var;
                } else {
                    gxb gxbVar2 = new gxb(23, context9, true);
                    gxbVar2.setLayoutParams(new oi9(-1, -2));
                    viewGroup2 = gxbVar2;
                    if (z2) {
                        r1c.W(gxbVar2.a, rj8Var.w0, null);
                        r1c.s(gxbVar2.e, p0c.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = gxbVar2;
                    }
                }
                return new lh9(viewGroup2);
            case 12:
                Context context10 = (Context) obj2;
                wj8 wj8Var = new wj8(context10);
                wj8Var.setWillNotDraw(false);
                mf0 mf0Var = new mf0(context10);
                wj8Var.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(4.0f));
                wj8Var.addView(mf0Var, n6f.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context10);
                wj8Var.b = frameLayout4;
                wj8Var.addView(frameLayout4, n6f.e(42, 42, 53));
                vj8 vj8Var = new vj8(context10);
                wj8Var.e = vj8Var;
                vj8Var.setWillNotDraw(false);
                vj8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                wj8Var.addView(vj8Var, n6f.e(-1, 16, 83));
                vj8Var.addView(ho4.k(context10, R.drawable.ic_video), n6f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                wj8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                vj8Var.addView(textView4, n6f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yi2 yi2Var2 = new yi2(24, null, context10);
                wj8Var.c = yi2Var2;
                yi2Var2.setDrawBackgroundAsArc(11);
                yi2Var2.b(p0c.Q9, p0c.R9, p0c.P9);
                wj8Var.addView(yi2Var2, n6f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yi2Var2.setVisibility(0);
                wj8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new v17(this, (byte) 21));
                return new lh9(wj8Var);
            case 13:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    aoaVar = new aoa(context11, (nu9) null);
                } else if (i == 1) {
                    aoaVar = new fzb(context11);
                    r1c.h(p0c.X5, null, aoaVar);
                } else if (i == 2) {
                    aoaVar = new jm5(context11);
                    r1c.h(p0c.X5, null, aoaVar);
                } else if (i == 3) {
                    aoaVar = new kxb(context11);
                    r1c.h(p0c.X5, null, aoaVar);
                } else if (i == 4) {
                    aoaVar = new wxb(context11);
                } else if (i != 6) {
                    aoaVar = new j89((ProxyListActivity) obj, context11);
                    r1c.h(p0c.X5, null, aoaVar);
                } else {
                    aoaVar = new rya(context11, null);
                    r1c.h(p0c.X5, null, aoaVar);
                }
                return j47.h(aoaVar, aoaVar, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                hva hvaVar = (hva) obj;
                if (i != 0) {
                    FrameLayout y19Var = new y19(context12, (byte) 7);
                    y19Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    hvaVar.k1 = textView5;
                    r1c.X(textView5, p0c.D5, hvaVar.H0);
                    hvaVar.k1.setTextSize(1, 14.0f);
                    hvaVar.k1.setGravity(17);
                    hvaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    y19Var.addView(hvaVar.k1, n6f.c(40.0f, -1));
                    frameLayout2 = y19Var;
                } else {
                    frameLayout2 = new eva(54, hvaVar.H0, context12, false);
                }
                return new lh9(frameLayout2);
            case 15:
                return new lh9(new mrb((nrb) obj, ((nrb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                View ii3Var = i == 0 ? new ii3(context13, false) : new bi6(context13);
                ii3Var.setLayoutParams(new oi9(-1, -2));
                return new lh9(ii3Var);
            default:
                return new lh9(new lwc((nwc) obj, (Context) obj2));
        }
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                q82 q82Var = (q82) obj;
                vr8 vr8Var = q82Var.z1;
                boolean z = q82Var.J;
                int i2 = cj9Var.f;
                View view = cj9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                ms8 ms8Var = (ms8) view;
                                ms8Var.setTag(1);
                                CharSequence charSequence = q82Var.e0;
                                ms8Var.o(charSequence != null ? charSequence : "", wi6.M0(2131754467, null), false);
                                ms8Var.setTag(null);
                                if (!z) {
                                    ms8Var.e.a(vr8Var.b(-3), false);
                                }
                                q82Var.x0(cj9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = cj9Var.b();
                            ms8 ms8Var2 = (ms8) view;
                            ms8Var2.setTag(1);
                            ms8Var2.a.a(q82Var.n0, false);
                            int i3 = b2 - q82Var.F0;
                            ms8Var2.o(q82Var.W[i3], wi6.M0(z ? 2131743530 : 2131747367, null), true);
                            ms8Var2.setTag(null);
                            if (q82Var.w0 == b2) {
                                EditTextBoldCursor textView = ms8Var2.getTextView();
                                textView.requestFocus();
                                q82Var.d.v(textView);
                                q82Var.w0 = -1;
                            }
                            if (!z) {
                                ms8Var2.e.a(vr8Var.b(i3), false);
                            }
                            q82Var.x0(b2, view);
                            break;
                        }
                    } else {
                        ms8 ms8Var3 = (ms8) view;
                        ms8Var3.setTag(1);
                        CharSequence charSequence2 = q82Var.d0;
                        ms8Var3.o(charSequence2 != null ? charSequence2 : "", wi6.M0(2131746041, null), false);
                        ms8Var3.setTag(null);
                        ms8Var3.e.a(vr8Var.b(-2), false);
                        q82Var.x0(cj9Var.b(), view);
                        break;
                    }
                } else {
                    ms8 ms8Var4 = (ms8) view;
                    ms8Var4.setTag(1);
                    CharSequence charSequence3 = q82Var.c0;
                    ms8Var4.o(charSequence3 != null ? charSequence3 : "", wi6.M0(z ? 2131743528 : 2131746040, null), true);
                    ms8Var4.setTag(null);
                    q82Var.x0(cj9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (cj9Var.f == 3) {
                    kxb kxbVar = (kxb) cj9Var.a;
                    int b3 = cj9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = hqa.a;
                                            kxbVar.setChecked(nf6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = hqa.a;
                                        kxbVar.setChecked(nf6.e(2048));
                                        break;
                                    }
                                } else {
                                    kxbVar.setChecked(hqa.x0);
                                    break;
                                }
                            } else {
                                kxbVar.setChecked(hqa.w0);
                                break;
                            }
                        } else {
                            kxbVar.setChecked(hqa.v0);
                            break;
                        }
                    } else {
                        kxbVar.setChecked(hqa.y0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (cj9Var.f == 3) {
                    kxb kxbVar2 = (kxb) cj9Var.a;
                    int b4 = cj9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            kxbVar2.setChecked(hqa.X0);
                            break;
                        }
                    } else {
                        kxbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // gi9
    public final void z(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                q82 q82Var = (q82) this.e;
                int i = cj9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((ms8) cj9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (q82Var.U) {
                            h82 h82Var = q82Var.O;
                            if (h82Var != null) {
                                h82Var.f();
                            }
                            q82Var.n0(true);
                        }
                        q82Var.s1 = null;
                        textView.clearFocus();
                        q82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public o82(hp4 hp4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = hp4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ o82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public o82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
