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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p30 extends kc9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public p30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        hh3 hh3Var = new hh3();
        hh3Var.a = of6.M0(2131743810, null);
        hh3Var.b = of6.M0(2131743802, null);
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
        hh3Var2.a = of6.M0(2131743809, null);
        hh3Var2.b = of6.M0(2131743801, null);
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
        hh3Var3.a = of6.M0(2131743808, null);
        hh3Var3.b = of6.M0(2131743800, null);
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
        hh3Var4.a = of6.M0(2131743807, null);
        hh3Var4.b = of6.M0(2131743799, null);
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
        hh3Var5.a = of6.M0(2131743806, null);
        hh3Var5.b = of6.M0(2131743798, null);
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
        hh3Var6.a = of6.M0(2131743805, null);
        hh3Var6.b = of6.M0(2131743797, null);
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
        hh3Var7.a = of6.M0(2131743804, null);
        hh3Var7.b = of6.M0(2131743796, null);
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
        hh3Var8.a = of6.M0(2131743803, null);
        hh3Var8.b = of6.M0(2131743795, null);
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
    private final void G(od9 od9Var, int i) {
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
        int i31 = od9Var.f;
        if (i31 == 0) {
            fj5 fj5Var = (fj5) od9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                fj5Var.setText(of6.M0(2131747623, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                fj5Var.setText(of6.M0(2131748965, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                fj5Var.setText(of6.M0(2131750842, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                fj5Var.setText(of6.M0(2131747605, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                fj5Var.setText(of6.M0(2131745832, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                fj5Var.setText(of6.M0(2131742917, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                fj5Var.setText(of6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    fj5Var.setText(of6.M0(2131745051, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            tqb tqbVar = (tqb) od9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = yg7.s1(i2).X3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                tqbVar.f(of6.M0(2131748961, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                tqbVar.f(of6.M0(2131748960, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                tqbVar.f(of6.M0(2131748962, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                tqbVar.g(of6.M0(2131748964, null), of6.M0(2131748963, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                tqbVar.f(of6.M0(2131751747, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                tqbVar.f(of6.M0(2131746942, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                tqbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                tqbVar.g(of6.M0(2131747590, "NotificationsService"), of6.M0(2131747587, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.I3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                tqbVar.g(of6.M0(2131747589, "NotificationsServiceConnection"), of6.M0(2131747588, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.J3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                tqbVar.f(of6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                tqbVar.f(of6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                tqbVar.f(of6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                tqbVar.f(of6.M0(2131748959, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                tqbVar.f(of6.M0(2131743255, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                tqbVar.f(of6.M0(2131754287, "AllAccounts"), yg7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            arb arbVar = (arb) od9Var.a;
            arbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                arbVar.a(of6.M0(2131745826, "ResetAllNotifications"), of6.M0(2131743527, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    frb frbVar = (frb) od9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        frbVar.setText(of6.M0(2131745050, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            nsb nsbVar = (nsb) od9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = yg7.s1(i30).X3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", of6.M0(2131751556, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = of6.M0(2131747869, "NoSound");
                }
                nsbVar.c(of6.M0(2131742879, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    nsbVar.c(of6.M0(2131745989, "RepeatNotifications"), i32 == 0 ? of6.M0(2131745988, "RepeatNotificationsNever") : i32 < 60 ? of6.G(i32, "Minutes", new Object[0]) : of6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                nsbVar.c(of6.M0(2131743255, "Vibrate"), of6.M0(2131743254, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                nsbVar.c(of6.M0(2131743255, "Vibrate"), of6.M0(2131745081, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                nsbVar.c(of6.M0(2131743255, "Vibrate"), of6.M0(2131743253, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                nsbVar.c(of6.M0(2131743255, "Vibrate"), of6.M0(2131748466, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                nsbVar.c(of6.M0(2131743255, "Vibrate"), of6.M0(2131747535, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        pt7 pt7Var = (pt7) od9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = yg7.s1(i15).X3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = of6.M0(2131747592, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = of6.M0(2131747646, null);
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
                        M0 = of6.M0(2131747650, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = of6.M0(2131747635, null);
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
                            sb.append(of6.M0(2131747606, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(of6.M0(2131747608, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = of6.e1(i21);
                            sb.append(of6.a0("NotificationsOffUntil", null, 2131747607, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(of6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(of6.M0(2131743900, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(of6.M0(2131747608, "NotificationsOff"));
                        } else {
                            sb.append(of6.M0(2131747606, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(of6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(of6.M0(2131747608, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(of6.M0(2131747649, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(of6.M0(2131747648, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                pt7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = of6.M0(2131747621, null);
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
        pt7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(od9 od9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = od9Var.f;
        View view = od9Var.a;
        boolean z = true;
        if (i9 == 0) {
            tqb tqbVar = (tqb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                tqbVar.f(of6.M0(2131743514, null), lka.B, false);
                return;
            }
            if (i == passcodeActivity.O) {
                tqbVar.f(of6.M0(2131745556, null), lka.y, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = of6.M0(2131742802, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    tqbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = of6.M0(2131742803, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            tqbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            nsb nsbVar = (nsb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                nsbVar.b(of6.M0(2131752517, null), true);
                if (lka.q.isEmpty()) {
                    int i10 = wtb.E6;
                    nsbVar.setTag(Integer.valueOf(i10));
                    uub.X(nsbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = wtb.G6;
                    nsbVar.setTag(Integer.valueOf(i11));
                    uub.X(nsbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = lka.w;
                nsbVar.c(of6.M0(2131753785, null), i12 == 0 ? of6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? of6.a0("AutoLockInTime", null, 2131753783, of6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? of6.a0("AutoLockInTime", null, 2131753783, of6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : of6.a0("AutoLockInTime", null, 2131753783, of6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = wtb.G6;
                nsbVar.setTag(Integer.valueOf(i13));
                uub.X(nsbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                nsbVar.b(of6.M0(2131751390, null), false);
                int i14 = wtb.q7;
                nsbVar.setTag(Integer.valueOf(i14));
                uub.X(nsbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    q38 q38Var = (q38) view;
                    q38Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    q38Var.a.d();
                    return;
                }
                return;
            }
            fj5 fj5Var = (fj5) view;
            fj5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                fj5Var.setText(of6.M0(2131745558, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    fj5Var.setText(of6.M0(2131742715, null));
                    return;
                }
                return;
            }
        }
        frb frbVar = (frb) view;
        if (i == passcodeActivity.H) {
            frbVar.setText(of6.M0(2131747369, null));
            frbVar.setBackground(null);
            frbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            frbVar.setText(of6.M0(2131753782, null));
            frbVar.getTextView().setGravity(of6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            frbVar.setText(of6.M0(2131742714, null));
            frbVar.getTextView().setGravity(of6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            frbVar.setText(of6.M0(2131745557, null));
            frbVar.getTextView().setGravity(of6.a0 ? 5 : 3);
        }
    }

    private final void I(od9 od9Var, int i) {
        be8 be8Var = (be8) this.e;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                kd8 kd8Var = (kd8) view;
                kd8Var.setTag(Integer.valueOf(i));
                if (i == be8Var.E) {
                    kd8Var.a(be8Var.O, of6.M0(2131743753, null));
                    return;
                } else {
                    if (i == be8Var.F) {
                        kd8Var.a(be8Var.P, of6.M0(2131743754, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        md8 md8Var = (md8) view;
        md8Var.setTag(Integer.valueOf(i));
        if (i == be8Var.b) {
            md8Var.a(of6.M0(2131751083, null), 0, be8Var.H);
            return;
        }
        if (i == be8Var.r) {
            md8Var.a(of6.M0(2131749048, null), -100, be8Var.Q);
            return;
        }
        if (i == be8Var.d) {
            md8Var.a(of6.M0(2131751726, null), -100, be8Var.J);
            return;
        }
        if (i == be8Var.c) {
            md8Var.a(of6.M0(2131750814, null), -100, be8Var.I);
            return;
        }
        if (i == be8Var.f) {
            md8Var.a(of6.M0(2131742493, null), -100, be8Var.K);
            return;
        }
        if (i == be8Var.e) {
            md8Var.a(of6.M0(2131745662, null), -100, be8Var.L);
            return;
        }
        if (i == be8Var.w) {
            md8Var.a(of6.M0(2131743162, null), 0, be8Var.S);
            return;
        }
        if (i == be8Var.s) {
            md8Var.a(of6.M0(2131745180, null), -100, be8Var.R);
            return;
        }
        if (i == be8Var.x) {
            md8Var.a(of6.M0(2131749287, null), 0, be8Var.T);
            return;
        }
        if (i == be8Var.y) {
            md8Var.a(of6.M0(2131745082, null), 0, be8Var.V);
        } else if (i == be8Var.h) {
            md8Var.a(of6.M0(2131750803, null), 0, be8Var.M);
        } else if (i == be8Var.n) {
            md8Var.a(of6.M0(2131745008, null), 0, be8Var.N);
        }
    }

    private final void J(od9 od9Var, int i) {
        boolean Q0;
        je8 je8Var = (je8) this.e;
        as6 as6Var = je8Var.K;
        ArrayList arrayList = je8Var.n;
        ArrayList arrayList2 = je8Var.c;
        HashMap hashMap = je8Var.b;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            cd8 cd8Var = (cd8) view;
            cd8Var.setItemSize(je8Var.S);
            af0 imageView = cd8Var.getImageView();
            cd8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (as6Var != null) {
                ks6 ks6Var = (ks6) as6Var.e.get(i);
                cd8Var.e(ks6Var, arrayList2.size() > 1, true, false, false);
                int i3 = ks6Var.C;
                cd8Var.c(je8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(ks6Var.I);
            } else {
                os6 os6Var = (os6) je8Var.f.get(i);
                cd8Var.f(os6Var);
                cd8Var.getVideoInfoContainer().setVisibility(4);
                cd8Var.c(je8Var.e ? arrayList2.indexOf(os6Var.B) : -1, hashMap.containsKey(os6Var.B), false);
                Q0 = PhotoViewer.Q0(os6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            cd8Var.getCheckBox().setVisibility((je8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = je8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            ks6 ks6Var2 = (ks6) as6Var.e.get(i);
            nka nkaVar = (nka) view;
            nkaVar.setPhotoEntry(ks6Var2);
            nkaVar.b(hashMap.containsKey(Integer.valueOf(ks6Var2.C)), false);
            nkaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            pqb pqbVar = (pqb) view;
            if (i < arrayList.size()) {
                pqbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                pqbVar.o(R.drawable.msg_clear_recent, of6.M0(2131752024, null), false);
            }
        }
    }

    private final void K(od9 od9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        oe8 oe8Var = (oe8) od9Var.a;
        int M = ol.M(85.0f);
        int M2 = i != 0 ? ol.M(6.0f) : 0;
        oe8Var.f = M;
        di2 di2Var = oe8Var.c;
        af0 af0Var = oe8Var.a;
        ne8 ne8Var = oe8Var.e;
        oe8Var.h = M2;
        ((FrameLayout.LayoutParams) oe8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) af0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) ne8Var.getLayoutParams()).rightMargin = M2;
        af0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof ks6)) {
            if (obj instanceof os6) {
                os6 os6Var = (os6) obj;
                oe8Var.setTag(os6Var);
                oe8Var.setImage(os6Var);
                ne8Var.setVisibility(4);
                di2Var.a.f(-1, true, false);
                di2Var.setVisibility(0);
                return;
            }
            return;
        }
        ks6 ks6Var = (ks6) obj;
        int i2 = ks6Var.C;
        oe8Var.setTag(ks6Var);
        ne8Var.setVisibility(4);
        String str = ks6Var.c;
        if (str != null) {
            af0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (ks6Var.I != null) {
            af0Var.s(ks6Var.J, ks6Var.K, true);
            if (!ks6Var.b || ks6Var.d()) {
                StringBuilder m = cn9.m(i2, "thumb://", ":");
                m.append(ks6Var.I);
                af0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                ne8Var.setVisibility(0);
                oe8Var.d.setText(ol.h0(ks6Var.E, false, false));
                af0Var.p("vthumb://" + i2 + ":" + ks6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            af0Var.setImageResource(R.drawable.nophotos);
        }
        di2Var.a.f(-1, true, false);
        di2Var.setVisibility(0);
    }

    private final void L(od9 od9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = od9Var.f;
        View view = od9Var.a;
        switch (i4) {
            case 1:
                nsb nsbVar = (nsb) view;
                uub.X(nsbVar.getTextView(), wtb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    nsbVar.b(of6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    uub.X(nsbVar.getTextView(), wtb.p7, null);
                    nsbVar.b(of6.M0(2131751537, null), false);
                    break;
                }
                break;
            case 2:
                fj5 fj5Var = (fj5) view;
                if (i == proxyListActivity.h) {
                    fj5Var.setText(of6.M0(2131746319, null));
                    break;
                }
                break;
            case 3:
                tqb tqbVar = (tqb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    tqbVar.f(of6.M0(2131743424, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    tqbVar.f(of6.M0(2131743426, null), lka.V0, true);
                    break;
                }
                break;
            case 4:
                frb frbVar = (frb) view;
                if (i == proxyListActivity.y) {
                    frbVar.setText(of6.M0(2131746317, null));
                    break;
                }
                break;
            case 5:
                q29 q29Var = (q29) view;
                kka kkaVar = (kka) arrayList2.get(i - proxyListActivity.n);
                q29Var.setProxy(kkaVar);
                q29Var.setChecked(lka.w1 == kkaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                q29Var.h = contains;
                q29Var.f.a(contains, false);
                q29Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    rsa rsaVar = (rsa) view;
                    ArrayList arrayList3 = new ArrayList(r29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = of6.a0(null, null, 2131746316, arrayList3.get(i5));
                    }
                    rsaVar.setCallback(new yf8((byte) 9));
                    rsaVar.b(lka.W0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(od9 od9Var, int i) {
        TextView textView;
        spa spaVar = (spa) this.e;
        int i2 = od9Var.f;
        if (i2 == 0) {
            ((ppa) od9Var.a).setDialog(spa.y0(i - 1));
        } else {
            if (i2 != 1 || (textView = spaVar.k1) == null) {
                return;
            }
            textView.setText(of6.a0("SharingLiveLocationTitle", null, 2131745107, of6.G(ih6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(od9 od9Var, int i) {
        ukb ukbVar = (ukb) od9Var.a;
        vkb vkbVar = (vkb) this.d;
        ArrayList arrayList = vkbVar.x;
        String str = arrayList == null ? null : ((cw6) arrayList.get(i)).a;
        int direction = vkbVar.getDirection();
        int i2 = ukb.h;
        ukbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            ukbVar.setImageDrawable(sx3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = ukbVar.b;
                if (!(drawable instanceof dm) || ((dm) drawable).h() != parseLong) {
                    ukbVar.setImageDrawable(dm.m(xgc.t0, parseLong, null, ukbVar.f.d()));
                }
            } catch (Exception unused) {
                ukbVar.setImageDrawable(null);
            }
        }
        if (ukbVar.d != direction) {
            ukbVar.d = direction;
            ukbVar.requestLayout();
        }
    }

    private final void O(od9 od9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (od9Var.f == 0) {
            mh3 mh3Var = (mh3) od9Var.a;
            mh3Var.t2 = i != arrayList.size() - 1;
            mh3Var.setDialog((hh3) arrayList.get(i));
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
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
                int b2 = od9Var.b();
                if (b2 != 1) {
                    i = ((e) ((tu9) obj)).currentAccount;
                    if (!MediaController.u0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = od9Var.b();
                o82 o82Var = (o82) obj;
                if (b3 == o82Var.G0 || b3 == o82Var.S0 || b3 == o82Var.N0 || b3 == o82Var.R0 || b3 == o82Var.O0 || b3 == o82Var.T0 || b3 == o82Var.P0 || b3 == o82Var.Q0 || b3 == o82Var.U0 || b3 == o82Var.V0 || b3 == o82Var.Z0.b || b3 == o82Var.Y0.b || b3 == o82Var.X0) {
                    break;
                }
                break;
            case 2:
                int b4 = od9Var.b();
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
                int b5 = od9Var.b();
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
                if (np8.G(3)[od9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = od9Var.b();
                ul6 ul6Var = (ul6) obj;
                if (b6 == ul6Var.c || b6 == ul6Var.d || b6 == ul6Var.e || b6 == ul6Var.f || b6 == ul6Var.h || b6 == ul6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = od9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = od9Var.b();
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
                je8 je8Var = (je8) obj;
                if (je8Var.K == null) {
                    if (TextUtils.isEmpty(je8Var.w)) {
                        if (od9Var.f != 3) {
                        }
                    } else if (od9Var.b() >= je8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = od9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (od9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (od9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        ara araVar;
        ara araVar2;
        ara araVar3;
        ara araVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        araVar = ((e) proxyListActivity).simpleActionBar;
        boolean N = araVar.N();
        if (size <= 0) {
            if (N) {
                araVar2 = ((e) proxyListActivity).simpleActionBar;
                araVar2.M();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        araVar3 = ((e) proxyListActivity).simpleActionBar;
        araVar3.Z(size, N);
        if (N) {
            return;
        }
        araVar4 = ((e) proxyListActivity).simpleActionBar;
        araVar4.g0();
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
        kka kkaVar = (kka) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(kkaVar)) {
            arrayList.remove(kkaVar);
        } else {
            arrayList.add(kkaVar);
        }
        h(i, 1);
        E();
    }

    @Override // rc9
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
                return ((zi4) obj).h.size();
            case 5:
                int size = ((vj4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((do4) obj).F.size();
            case 7:
                return ((ul6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((vc8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((be8) obj).G;
            case 12:
                je8 je8Var = (je8) obj;
                ArrayList arrayList = je8Var.n;
                ArrayList arrayList2 = je8Var.f;
                as6 as6Var = je8Var.K;
                if (as6Var != null) {
                    return as6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!je8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(je8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                gi8 gi8Var = photoViewer.d;
                if (gi8Var == null || gi8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return ih6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((vkb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((uoc) obj).h.size();
        }
    }

    @Override // rc9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((zi4) obj).m0.get(i);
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
                return ((kka) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((vkb) this.d).x == null) {
                    return 0L;
                }
                return ((cw6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((roc) ((uoc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // rc9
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
                return np8.F(((un4) ((do4) obj).F.get(i)).b);
            case 7:
                ul6 ul6Var = (ul6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == ul6Var.c || i == ul6Var.d || i == ul6Var.e || i == ul6Var.f || i == ul6Var.h) {
                    return 1;
                }
                if (i == ul6Var.n) {
                    return 2;
                }
                return i == ul6Var.r ? 3 : 4;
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
                be8 be8Var = (be8) obj;
                return (i == be8Var.E || i == be8Var.F) ? 1 : 0;
            case 12:
                je8 je8Var = (je8) obj;
                ArrayList arrayList = je8Var.f;
                if (je8Var.Z) {
                    return 2;
                }
                if (je8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != je8Var.n.size() ? 3 : 4;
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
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
        ls3 o;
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
        ls3 o2;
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
        pqb pqbVar;
        int i33;
        toc tocVar;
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
                i2 = ((e) ((tu9) obj2)).currentAccount;
                boolean u0 = MediaController.u0(i2);
                int i36 = od9Var.f;
                View view = od9Var.a;
                if (i36 == 0) {
                    ((fj5) view).setText(of6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((tqb) view).f(of6.M0(2131753903, null), u0, false);
                    break;
                } else if (i36 == 2) {
                    nsb nsbVar = (nsb) view;
                    nsbVar.setEnabled(u0);
                    nsbVar.c(of6.M0(2131753907, null), of6.M0(((b40) kod.c.a()) == b40.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((frb) view).setText(of6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                o82 o82Var = (o82) obj2;
                boolean z8 = o82Var.q0;
                cjc cjcVar = o82Var.Y0;
                cjc cjcVar2 = o82Var.Z0;
                rtb rtbVar = o82Var.c;
                boolean z9 = o82Var.J;
                int i37 = od9Var.f;
                View view2 = od9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        cn8 cn8Var = (cn8) view2;
                                        cn8Var.setDivider(false);
                                        if (i == o82Var.N0) {
                                            cn8Var.a(of6.M0(2131746838, null), of6.M0(2131746837, null), ip5.c, R.drawable.filled_poll_view_24, !o82Var.m0);
                                        } else {
                                            if (i == o82Var.R0) {
                                                cn8Var.a(of6.M0(2131746863, null), of6.M0(2131746862, null), ip5.f, R.drawable.filled_poll_multiple_24, o82Var.n0);
                                            } else if (i == o82Var.P0) {
                                                cn8Var.a(of6.M0(2131746861, null), of6.M0(2131746860, null), ip5.w, R.drawable.filled_poll_revote_24, o82Var.g0);
                                            } else if (i == o82Var.O0) {
                                                cn8Var.a(of6.M0(2131746865, null), of6.M0(2131746864, null), ip5.s, R.drawable.filled_poll_add_24, o82Var.i0);
                                            } else if (i == o82Var.Q0) {
                                                cn8Var.a(of6.M0(2131746836, null), of6.M0(2131746835, null), ip5.h, R.drawable.filled_poll_shuffle_24, o82Var.h0);
                                            } else if (i == o82Var.S0) {
                                                cn8Var.a(of6.M0(2131746840, null), of6.M0(2131746839, null), ip5.n, R.drawable.filled_poll_correct_24, o82Var.o0);
                                            } else if (i == cjcVar2.b) {
                                                cn8Var.a(of6.M0(2131746851, null), of6.M0(2131746850, null), ip5.e, R.drawable.filled_location, cjcVar2.a);
                                            } else if (i == cjcVar.b) {
                                                cn8Var.a(of6.M0(2131746843, null), of6.M0(2131746842, null), ip5.d, R.drawable.msg_folders_groups, cjcVar.a);
                                            } else if (i == o82Var.T0) {
                                                cn8Var.a(of6.M0(2131746849, null), of6.M0(2131746848, null), ip5.r, R.drawable.filled_poll_deadline_24, (o82Var.j0 == 0 && o82Var.k0 == 0) ? false : true);
                                                cn8Var = cn8Var;
                                                cn8Var.setDivider((o82Var.j0 == 0 && o82Var.k0 == 0) ? false : true);
                                            }
                                            cn8Var = cn8Var;
                                        }
                                        if (i == o82Var.S0) {
                                            cn8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == o82Var.O0) {
                                            Switch checkBox = cn8Var.getCheckBox();
                                            if (!o82Var.o0 && !o82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            cn8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                pqb pqbVar2 = (pqb) view2;
                                if (i == o82Var.X0) {
                                    String M04 = of6.M0(2131746859, null);
                                    ArrayList arrayList = o82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        G = of6.M0(2131745526, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = of6.i0(2131750473, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = of6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    pqbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == o82Var.U0) {
                                    o82Var.i0(pqbVar2, false);
                                    break;
                                } else {
                                    pqbVar2.g(-1, wtb.Zl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int v0 = wtb.v0(wtb.N6, rtbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.k7, rtbVar), mode));
                                    o82Var.A1 = drawable;
                                    o82Var.B1 = drawable2;
                                    pqbVar2.p(of6.M0(z9 ? 2131743707 : 2131754464, null), new po2(drawable, drawable2), false);
                                    pqbVar2.x = 20;
                                    pqbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            frb frbVar = (frb) view2;
                            frbVar.setFixedSize(0);
                            new po2(new ColorDrawable(wtb.v0(wtb.a7, rtbVar)), wtb.W0(context, R.drawable.greydivider_bottom, wtb.b7)).x = true;
                            if (i == o82Var.C0) {
                                frbVar.setText(of6.M0(2131754465, null));
                                break;
                            } else if (i == o82Var.J0) {
                                frbVar.setFixedSize(12);
                                frbVar.setText(null);
                                break;
                            } else {
                                int i38 = o82Var.V - o82Var.b0;
                                if (i38 <= 0) {
                                    frbVar.setText(of6.M0(z9 ? 2131743747 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    frbVar.setText(of6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == o82Var.W0) {
                                    frbVar.setText(of6.M0(2131746852, null));
                                    break;
                                } else {
                                    frbVar.setText(of6.a0(null, null, 2131754463, of6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        tqb tqbVar = (tqb) view2;
                        if (i == o82Var.K0) {
                            tqbVar.f(of6.M0(2131743732, null), o82Var.r0, o82Var.L0 != -1);
                            tqbVar.e(null, true);
                            break;
                        } else if (i == o82Var.L0) {
                            tqbVar.f(of6.M0(2131743731, null), o82Var.s0, false);
                            tqbVar.e(null, true);
                            break;
                        } else if (i == o82Var.V0) {
                            tqbVar.f(of6.M0(2131746853, null), o82Var.l0, false);
                            tqbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    fj5 fj5Var = (fj5) view2;
                    if (i == o82Var.x0) {
                        fj5Var.getTextView().setGravity(19);
                        fj5Var.setText(of6.M0(z9 ? 2131743693 : 2131746879, null));
                        break;
                    } else if (i == o82Var.A0) {
                        fj5Var.getTextView().setGravity(19);
                        fj5Var.setText(of6.M0(2131754466, null));
                        break;
                    } else {
                        fj5Var.getTextView().setGravity((of6.a0 ? 5 : 3) | 16);
                        if (i == o82Var.E0) {
                            if (z8) {
                                fj5Var.setText(of6.M0(2131746161, null));
                                break;
                            } else {
                                fj5Var.setText(of6.M0(z9 ? 2131743711 : 2131754231, null));
                                break;
                            }
                        } else if (i == o82Var.I0) {
                            fj5Var.setText(of6.M0(2131745210, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                ls3 ls3Var = dataAutoDownloadActivity.H;
                int i40 = od9Var.f;
                View view3 = od9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    frb frbVar2 = (frb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        frbVar2.setText(of6.M0(2131753828, null));
                                        frbVar2.setFixedSize(0);
                                        frbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                frbVar2.setText(of6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                frbVar2.setText(of6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                frbVar2.setText(of6.M0(2131753806, null));
                                            }
                                            frbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            frbVar2.setText(null);
                                            frbVar2.setFixedSize(12);
                                            frbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                pt7 pt7Var = (pt7) view3;
                                pt7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = of6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = of6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = of6.M0(2131753794, null);
                                            pt7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = of6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ms3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ms3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = ms3.q(i8).o();
                                }
                                long j = o.b[ms3.x(i7)];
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
                                                    sb.append(of6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(of6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(of6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(of6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(of6.M0(2131753811, null));
                                            } else {
                                                sb.append(of6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, ol.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(of6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(of6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(of6.a0("AutoDownloadOnUpToFor", null, 2131753805, ol.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(of6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(of6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    pt7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                pt7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.r0((rsa) view3);
                            break;
                        }
                    } else {
                        fj5 fj5Var2 = (fj5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            fj5Var2.setText(of6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            fj5Var2.setText(of6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    tqb tqbVar2 = (tqb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        tqbVar2.setDrawCheckRipple(true);
                        tqbVar2.f(of6.M0(2131753815, null), ls3Var.g, false);
                        tqbVar2.setTag(Integer.valueOf(ls3Var.g ? wtb.f6 : wtb.e6));
                        uub.h(ls3Var.g ? wtb.f6 : wtb.e6, null, tqbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = od9Var.f;
                View view4 = od9Var.a;
                switch (i42) {
                    case 1:
                        nsb nsbVar2 = (nsb) view4;
                        nsbVar2.setCanDisable(false);
                        uub.X(nsbVar2.getTextView(), wtb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            nsbVar2.setIcon(0);
                            int i43 = yg7.e1().getInt("VoipDataSaving", arc.c());
                            nsbVar2.c(of6.M0(2131742867, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : of6.M0(2131743434, null) : of6.M0(2131743437, null) : of6.M0(2131743435, null) : of6.M0(2131743436, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                nsbVar2.setIcon(0);
                                nsbVar2.b(of6.M0(2131746315, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    nsbVar2.setIcon(0);
                                    nsbVar2.setCanDisable(true);
                                    uub.X(nsbVar2.getTextView(), wtb.p7, null);
                                    nsbVar2.b(of6.M0(2131745825, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        nsbVar2.setIcon(0);
                                        nsbVar2.b(of6.M0(2131746557, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        fj5 fj5Var3 = (fj5) view4;
                        if (i == dataSettingsActivity.d) {
                            fj5Var3.setText(of6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            fj5Var3.setText(of6.M0(2131751633, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            fj5Var3.setText(of6.M0(2131752569, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            fj5Var3.setText(of6.M0(2131746325, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            fj5Var3.setText(of6.M0(2131744077, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            fj5Var3.setText(of6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            fj5Var3.setText(of6.M0(2131745633, null));
                            break;
                        }
                        break;
                    case 3:
                        tqb tqbVar3 = (tqb) view4;
                        if (i == dataSettingsActivity.E) {
                            tqbVar3.f(of6.M0(2131751101, null), lka.w0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                tqbVar3.f("(beta only) Show MKV as Video", lka.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                tqbVar3.f("(beta only) Stream All Videos", lka.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = of6.M0(2131753750, null);
                                boolean z11 = lka.a;
                                tqbVar3.f(M05, fc6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = of6.M0(2131753748, null);
                                boolean z12 = lka.a;
                                tqbVar3.f(M06, fc6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        frb frbVar3 = (frb) view4;
                        if (i == dataSettingsActivity.I) {
                            frbVar3.setText(of6.M0(2131751115, null));
                            break;
                        }
                        break;
                    case 5:
                        pt7 pt7Var2 = (pt7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = of6.M0(2131745634, null);
                            ty9 ty9Var = z4f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = ty9Var.c(i32);
                            a = z4f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = of6.M0(2131745641, null);
                                ty9 ty9Var2 = z4f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = ty9Var2.c(i31);
                                a = z4f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = of6.M0(2131745643, null);
                                    ty9 ty9Var3 = z4f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = ty9Var3.c(i30);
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
                                                    sb2.append(of6.M0(2131747915, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(of6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(of6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", ol.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(of6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", ol.j0(jArr[ms3.x(8)], true, false)));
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
                                    pt7Var2.setAnimationsEnabled(true);
                                    pt7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = of6.M0(2131742428, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ms3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ms3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = of6.M0(2131742430, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = ms3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ms3.q(i27).p();
                                    } else {
                                        M02 = of6.M0(2131742429, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = ms3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = ms3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        pt7Var2.setAnimationsEnabled(true);
                                        pt7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    pt7Var2.setAnimationsEnabled(true);
                                    pt7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        pt7Var2.setAnimationsEnabled(true);
                        pt7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        pqb pqbVar3 = (pqb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                pqbVar3.r(of6.M0(2131744459, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                pqbVar = pqbVar3;
                                pqbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                pqbVar = pqbVar3;
                                String M07 = of6.M0(2131744459, null);
                                long j2 = dataSettingsActivity.Y;
                                pqbVar.r(M07, j2 <= 0 ? "" : ol.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                pqbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            pqbVar = pqbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                s7b c4 = s7b.c(i33);
                                pqbVar.r(of6.M0(2131748041, null), ol.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(lka.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(lka.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    pqbVar.r(of6.M0(2131744463, null), of6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748934 : 2131745555, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                pqbVar = pqbVar;
                            }
                        }
                        pqbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                xi4 xi4Var = (xi4) od9Var.a;
                int id = xi4Var.b != null ? xi4Var.getId() : -1;
                vi4 vi4Var = (vi4) ((zi4) obj2).h.get(i);
                xi4Var.b = vi4Var;
                xi4Var.e = i;
                xi4Var.setContentDescription(vi4Var.b);
                xi4Var.requestLayout();
                boolean z18 = xi4Var.n;
                vi4 vi4Var2 = xi4Var.b;
                if (z18 != (vi4Var2 != null && vi4Var2.g)) {
                    om.release(xi4Var, xi4Var.r);
                    om.release(xi4Var, xi4Var.P);
                    om.release(xi4Var, xi4Var.R);
                    om.release(xi4Var, xi4Var.T);
                    if (xi4Var.m0) {
                        xi4Var.r = om.update(xi4Var.b.g ? 26 : 0, xi4Var, xi4Var.r, xi4Var.s);
                        xi4Var.P = om.update(xi4Var.b.g ? 26 : 0, xi4Var, xi4Var.P, xi4Var.Q);
                        xi4Var.R = om.update(xi4Var.b.g ? 26 : 0, xi4Var, xi4Var.R, xi4Var.S);
                        xi4Var.T = om.update(xi4Var.b.g ? 26 : 0, xi4Var, xi4Var.T, xi4Var.U);
                    }
                    xi4Var.n = xi4Var.b.g;
                }
                if (id != xi4Var.getId()) {
                    xi4Var.l0 = xi4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                ey0 ey0Var = (ey0) od9Var.a;
                vj4 vj4Var = (vj4) obj2;
                ArrayList arrayList2 = vj4Var.r1;
                ArrayList arrayList3 = vj4Var.q1;
                if (i < arrayList3.size()) {
                    uub.s(ey0Var.getImageView(), wtb.J5, null, PorterDuff.Mode.MULTIPLY);
                    eg7 eg7Var = (eg7) arrayList3.get(i);
                    uub.X(ey0Var.getTextView(), wtb.j5, null);
                    int i46 = eg7Var.g;
                    int i47 = yg7.t5;
                    int i48 = i46 & 31;
                    ey0Var.a(s87.B5(sx3.m(eg7Var.b, ey0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), eg7Var.c, ey0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new iq4(vj4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, eg7Var.m), false);
                    ey0Var.getTextView().setEmojiColor(wtb.v0(wtb.Fi, vj4Var.H0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!eg7Var.a(k5.a(vj4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    ey0Var.setChecked(z7);
                    break;
                } else {
                    ey0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = ey0Var.getImageView();
                    int i50 = wtb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    uub.x(imageView, drawable3, i50, null, mode2);
                    uub.x(ey0Var.getImageView(), drawable4, wtb.k7, null, mode2);
                    po2 po2Var = new po2(drawable3, drawable4);
                    uub.X(ey0Var.getTextView(), wtb.q6, null);
                    ey0Var.a(of6.M0(2131751673, null), 0, po2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = od9Var.a;
                un4 un4Var = (un4) ((do4) obj2).F.get(i);
                int i51 = un4Var.b;
                eo eoVar = un4Var.f;
                String str2 = un4Var.a;
                int F = np8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            co4 co4Var = (co4) view5;
                            co4Var.f = str2.toString();
                            co4Var.d = ((Float) eoVar.get(null)).floatValue();
                            co4Var.b = un4Var.d;
                            co4Var.c = un4Var.e;
                            co4Var.e = eoVar;
                            co4Var.invalidate();
                            break;
                        }
                    } else {
                        fj5 fj5Var4 = (fj5) view5;
                        fj5Var4.setTextColor(wtb.w0(null, wtb.L6, false));
                        fj5Var4.setText(str2);
                        break;
                    }
                } else {
                    id idVar = (id) view5;
                    idVar.setTextColor(wtb.w0(null, wtb.j5, false));
                    idVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                ul6 ul6Var = (ul6) obj2;
                int i52 = od9Var.f;
                View view6 = od9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                frb frbVar4 = (frb) view6;
                                if (i == ul6Var.s) {
                                    frbVar4.setText(of6.M0(2131748485, null));
                                    break;
                                }
                            }
                        } else {
                            nsb nsbVar3 = (nsb) view6;
                            if (i == ul6Var.r) {
                                uub.X(nsbVar3.getTextView(), wtb.p7, null);
                                nsbVar3.b(of6.M0(2131748484, null), false);
                                break;
                            }
                        }
                    } else {
                        arb arbVar = (arb) view6;
                        if (i == ul6Var.c) {
                            arbVar.b(R.drawable.msg_contact_add, of6.M0(2131754461, null), of6.M0(2131754460, null), true);
                            break;
                        } else if (i == ul6Var.d) {
                            arbVar.b(R.drawable.msg_permissions, of6.M0(2131745236, null), of6.M0(2131745235, null), true);
                            break;
                        } else if (i == ul6Var.e) {
                            arbVar.b(R.drawable.msg_clearcache, of6.M0(2131752055, null), of6.M0(2131752051, null), true);
                            break;
                        } else if (i == ul6Var.f) {
                            arbVar.b(R.drawable.msg_newphone, of6.M0(2131752510, null), of6.M0(2131752509, null), true);
                            break;
                        } else if (i == ul6Var.h) {
                            arbVar.b(R.drawable.msg_help, of6.M0(2131751740, null), of6.M0(2131751739, null), false);
                            break;
                        }
                    }
                } else {
                    fj5 fj5Var5 = (fj5) view6;
                    if (i == 0) {
                        fj5Var5.setText(of6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(od9Var, i);
                break;
            case 9:
                H(od9Var, i);
                break;
            case 10:
                me8 me8Var = (me8) od9Var.a;
                vc8 vc8Var = (vc8) obj2;
                me8Var.setAlbumsCount(vc8Var.n);
                while (true) {
                    byte b2 = vc8Var.n;
                    if (i34 >= b2) {
                        me8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < vc8Var.d.size()) {
                            me8Var.a(i34, (as6) vc8Var.d.get(i53));
                        } else {
                            me8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(od9Var, i);
                break;
            case 12:
                J(od9Var, i);
                break;
            case 13:
                K(od9Var, i);
                break;
            case 14:
                L(od9Var, i);
                break;
            case 15:
                M(od9Var, i);
                break;
            case 16:
                N(od9Var, i);
                break;
            case 17:
                O(od9Var, i);
                break;
            default:
                soc socVar = (soc) od9Var.a;
                uoc uocVar = (uoc) obj2;
                roc rocVar = (roc) uocVar.h.get(i);
                socVar.a = rocVar;
                socVar.setContentDescription(rocVar.b);
                socVar.setAlpha(1.0f);
                socVar.requestLayout();
                if (uocVar.n0 && (tocVar = uocVar.E) != null && tocVar.B(i)) {
                    z5 = true;
                }
                socVar.setReordering(z5);
                break;
        }
    }

    @Override // rc9
    public final void w(od9 od9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = od9Var.f;
                View view = od9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    q29 q29Var = (q29) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != q29Var.h) {
                        q29Var.h = contains;
                        q29Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        q29Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (od9Var.f != 3 || !list.contains(0)) {
                    t(od9Var, i);
                    break;
                } else {
                    tqb tqbVar = (tqb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            tqbVar.setChecked(lka.V0);
                            break;
                        }
                    } else {
                        tqbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(od9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [i82] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        View fj5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        View fj5Var2;
        rtb rtbVar;
        rtb rtbVar2;
        rtb rtbVar3;
        rtb rtbVar4;
        rtb rtbVar5;
        View tqbVar;
        kd8 kd8Var;
        ViewGroup viewGroup2;
        View eiaVar;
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
                    frameLayout = new fj5(context);
                } else if (i == 1) {
                    frameLayout = new tqb(context);
                } else if (i == 2) {
                    nsb nsbVar = new nsb(context);
                    nsbVar.setCanDisable(true);
                    frameLayout = nsbVar;
                } else {
                    frameLayout = new frb(context);
                }
                frameLayout.setLayoutParams(new ad9(-1, -2));
                return new vb9(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                o82 o82Var = (o82) obj;
                boolean z = o82Var.J;
                rtb rtbVar6 = o82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        fj5Var = new fj5((Context) obj2, wtb.L6, 21, 15, false, o82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View eiaVar2 = new eia(context2, (cn9) null);
                        new po2(new ColorDrawable(wtb.v0(wtb.a7, rtbVar6)), wtb.W0(context2, R.drawable.greydivider, wtb.b7)).x = true;
                        fj5Var = eiaVar2;
                        break;
                    case 2:
                        i2 = -2;
                        fj5Var = new frb(context2, rtbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        fj5Var = new pqb(context2, rtbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        j82 j82Var = new j82(this, (Context) obj2, o82Var.U ? 1 : 0, o82Var.c, i);
                        if (i == 11 && !z) {
                            j82Var.setTextRight(98);
                            dm8 b7 = j82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b7.setOnClickListener(new View.OnClickListener(this) { // from class: i82
                                public final /* synthetic */ p30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b8 = z2;
                                    p30 p30Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((o82) p30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((o82) p30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((o82) p30Var.e).l0(view4, (en8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        j82Var.e();
                        j82Var.setIconsColor(wtb.o7);
                        j82Var.c(new k82(this, j82Var, i));
                        fj5Var = j82Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        m82 m82Var = new m82(this, (Context) obj2, o82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: i82
                            public final /* synthetic */ p30 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b8 = b5;
                                p30 p30Var = this.b;
                                switch (b8) {
                                    case 0:
                                        ((o82) p30Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((o82) p30Var.e).s0(-3);
                                        break;
                                    default:
                                        ((o82) p30Var.e).l0(view4, (en8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, o82Var.c);
                        if (!z) {
                            m82Var.setTextRight(ds7.V1);
                            m82Var.b().setOnClickListener(new rc1((Object) this, (Object) m82Var, (byte) 12));
                        }
                        int i4 = wtb.o7;
                        m82Var.setIconsColor(i4);
                        di2 di2Var = m82Var.r;
                        if (di2Var != null) {
                            di2Var.getCheckBoxBase().i(ol.M(6.0f));
                            CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
                            float f = m82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        m82Var.getCheckBox().b(-1, i4, wtb.k7);
                        m82Var.c(new pz(this, m82Var, b5));
                        m82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = m82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new pf(this, m82Var, b5));
                        textView.setOnKeyListener(new w6(m82Var, b5));
                        view = m82Var;
                        i2 = i3;
                        fj5Var = view;
                        break;
                    case 6:
                        i2 = -2;
                        fj5Var = new tqb(context2, rtbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        l82 l82Var = new l82(this, context2, o82Var.U ? 1 : 0);
                        l82Var.e();
                        if (!z) {
                            l82Var.setTextRight(98);
                            l82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: i82
                                public final /* synthetic */ p30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b8 = b6;
                                    p30 p30Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((o82) p30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((o82) p30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((o82) p30Var.e).l0(view4, (en8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        l82Var.setIconsColor(wtb.o7);
                        l82Var.c(new pz(this, l82Var, b6));
                        fj5Var = l82Var;
                        break;
                    case 8:
                        i3 = -2;
                        View h82Var = new h82(context2, false ? 1 : 0);
                        h82Var.setTag(-33024);
                        view = h82Var;
                        i2 = i3;
                        fj5Var = view;
                        break;
                    case 9:
                        i3 = -2;
                        View tbVar = new tb(b2, context2, this);
                        tbVar.setTag(-33024);
                        view = tbVar;
                        i2 = i3;
                        fj5Var = view;
                        break;
                    case 10:
                        i3 = -2;
                        cn8 cn8Var = new cn8(context2, rtbVar6);
                        cn8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = cn8Var;
                        i2 = i3;
                        fj5Var = view;
                        break;
                }
                return my6.h(fj5Var, fj5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    tqb tqbVar2 = new tqb(context3);
                    tqbVar2.d(wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
                    tqbVar2.setTypeface(ol.o());
                    tqbVar2.setHeight(56);
                    view2 = tqbVar2;
                } else if (i == 1) {
                    view2 = new eia(context3, (cn9) null);
                } else if (i == 2) {
                    view2 = new fj5(context3);
                } else if (i != 3) {
                    view2 = i != 4 ? new frb(context3) : new pt7(context3);
                } else {
                    rsa rsaVar = new rsa(context3, null);
                    rsaVar.setCallback(new dv2(this, (byte) 14));
                    view2 = rsaVar;
                }
                return my6.h(view2, view2, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View pqbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new pqb(context4) : new pt7(context4) : new frb(context4) : new tqb(context4) : new fj5(context4, 22) : new nsb(context4) : new eia(context4, (cn9) null);
                return my6.h(pqbVar, pqbVar, -1, -2);
            case 4:
                return new vb9(new xi4((zi4) obj, (Context) obj2));
            case 5:
                ey0 ey0Var = new ey0(0, null, (Activity) obj2);
                ey0Var.setBackground(null);
                ey0Var.setLayoutParams(new ad9(-1, -2));
                return new vb9(ey0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = np8.F(np8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new fj5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new id(launchActivity, null);
                } else {
                    co4 co4Var = new co4(launchActivity);
                    co4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    co4Var.h = textPaint;
                    textPaint.setTextSize(ol.M(16.0f));
                    e4a e4aVar = new e4a(launchActivity);
                    co4Var.a = e4aVar;
                    e4aVar.setReportChanges(true);
                    e4aVar.setDelegate(new bo4((Object) co4Var, (byte) (false ? 1 : 0)));
                    e4aVar.setImportantForAccessibility(2);
                    co4Var.addView(e4aVar, sye.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = co4Var;
                }
                frameLayout2.setLayoutParams(new ad9(-1, -2));
                return new vb9(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View fj5Var3 = new fj5(context5);
                    uub.h(wtb.d6, null, fj5Var3);
                    view3 = fj5Var3;
                } else if (i == 1) {
                    arb arbVar = new arb(context5);
                    arbVar.setMultilineDetail(true);
                    uub.h(wtb.d6, null, arbVar);
                    view3 = arbVar;
                } else if (i == 2) {
                    view3 = new eia(context5, (cn9) null);
                } else if (i != 3) {
                    view3 = new frb(context5);
                } else {
                    View nsbVar2 = new nsb(context5);
                    uub.h(wtb.d6, null, nsbVar2);
                    view3 = nsbVar2;
                }
                return my6.h(view3, view3, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    rtbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    fj5Var2 = new fj5(context6, rtbVar);
                } else if (i == 1) {
                    rtbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    fj5Var2 = new tqb(context6, rtbVar2);
                } else if (i == 2) {
                    fj5Var2 = new arb(context6);
                } else if (i == 3) {
                    rtbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    fj5Var2 = new pt7((Context) obj2, 21, 64, true, rtbVar3);
                } else if (i == 4) {
                    fj5Var2 = new eia(context6, (cn9) null);
                } else if (i != 5) {
                    rtbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    fj5Var2 = new frb(context6, rtbVar5);
                } else {
                    rtbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    fj5Var2 = new nsb(0, rtbVar4, context6);
                }
                return new vb9(fj5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    tqbVar = new tqb(context7);
                } else if (i == 1) {
                    tqbVar = new nsb(context7);
                } else if (i == 3) {
                    tqbVar = new fj5(context7);
                } else if (i != 4) {
                    tqbVar = new frb(context7);
                } else {
                    tqbVar = new q38(context7);
                    tqbVar.setTag(-33024);
                }
                return new vb9(tqbVar);
            case 10:
                Context context8 = (Context) obj2;
                me8 me8Var = new me8(context8);
                me8Var.e = new Paint();
                me8Var.b = new as6[4];
                me8Var.a = new ke8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    me8Var.a[i5] = new ke8(me8Var, context8);
                    me8Var.addView(me8Var.a[i5]);
                    me8Var.a[i5].setVisibility(4);
                    me8Var.a[i5].setTag(Integer.valueOf(i5));
                    me8Var.a[i5].setOnClickListener(new nv7(me8Var, (byte) 14));
                }
                me8Var.setDelegate(new h48(this, b4));
                return new vb9(me8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    rtb rtbVar7 = ((be8) obj).J0;
                    md8 md8Var = new md8(context9);
                    md8Var.e = new y87(md8Var, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    md8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    md8Var.addView(textView2, sye.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    md8Var.b = textView3;
                    uub.X(textView3, wtb.qg, rtbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    md8Var.addView(textView3, sye.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    od8 od8Var = new od8(context9);
                    Paint paint = new Paint();
                    od8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    od8Var.b = paint2;
                    od8Var.c = ol.M(16.0f);
                    od8Var.d = 0;
                    od8Var.e = 0.0f;
                    od8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    md8Var.c = od8Var;
                    md8Var.addView(od8Var, sye.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    md8Var.setSeekBarDelegate(new h48(this, b3));
                    kd8Var = md8Var;
                } else {
                    kd8 kd8Var2 = new kd8(context9);
                    kd8Var2.setOnClickListener(new nv7(this, (byte) 12));
                    kd8Var = kd8Var2;
                }
                return new vb9(kd8Var);
            case 12:
                je8 je8Var = (je8) obj;
                boolean z3 = je8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    cd8 cd8Var = new cd8(context10, null);
                    cd8Var.setDelegate(new ge8(this));
                    cd8Var.getCheckFrame().setVisibility(je8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = cd8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new ad9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, sye.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new nka(1, null, context10);
                } else if (i != 3) {
                    ir3 ir3Var = new ir3(context10, null);
                    ir3Var.setForceDarkTheme(z3);
                    viewGroup2 = ir3Var;
                } else {
                    pqb pqbVar2 = new pqb(23, context10, true);
                    pqbVar2.setLayoutParams(new ad9(-1, -2));
                    viewGroup2 = pqbVar2;
                    if (z3) {
                        uub.W(pqbVar2.a, je8Var.w0, null);
                        uub.s(pqbVar2.e, wtb.ih, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = pqbVar2;
                    }
                }
                return new vb9(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                oe8 oe8Var = new oe8(context11);
                oe8Var.setWillNotDraw(false);
                af0 af0Var = new af0(context11);
                oe8Var.a = af0Var;
                af0Var.setRoundRadius(ol.M(4.0f));
                oe8Var.addView(af0Var, sye.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                oe8Var.b = frameLayout5;
                oe8Var.addView(frameLayout5, sye.e(42, 42, 53));
                ne8 ne8Var = new ne8(context11);
                oe8Var.e = ne8Var;
                ne8Var.setWillNotDraw(false);
                ne8Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
                oe8Var.addView(ne8Var, sye.e(-1, 16, 83));
                ne8Var.addView(ig4.k(context11, R.drawable.ic_video), sye.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                oe8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                ne8Var.addView(textView4, sye.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                di2 di2Var2 = new di2(24, null, context11);
                oe8Var.c = di2Var2;
                di2Var2.setDrawBackgroundAsArc(11);
                di2Var2.b(wtb.W9, wtb.X9, wtb.V9);
                oe8Var.addView(di2Var2, sye.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                di2Var2.setVisibility(0);
                oe8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new nv7(this, (byte) 16));
                return new vb9(oe8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    eiaVar = new eia(context12, (cn9) null);
                } else if (i == 1) {
                    eiaVar = new nsb(context12);
                    uub.h(wtb.d6, null, eiaVar);
                } else if (i == 2) {
                    eiaVar = new fj5(context12);
                    uub.h(wtb.d6, null, eiaVar);
                } else if (i == 3) {
                    eiaVar = new tqb(context12);
                    uub.h(wtb.d6, null, eiaVar);
                } else if (i == 4) {
                    eiaVar = new frb(context12);
                } else if (i != 6) {
                    eiaVar = new q29((ProxyListActivity) obj, context12);
                    uub.h(wtb.d6, null, eiaVar);
                } else {
                    eiaVar = new rsa(context12, null);
                    uub.h(wtb.d6, null, eiaVar);
                }
                return my6.h(eiaVar, eiaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                spa spaVar = (spa) obj;
                if (i != 0) {
                    FrameLayout rw8Var = new rw8(context13, r11);
                    rw8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    spaVar.k1 = textView5;
                    uub.X(textView5, wtb.J5, spaVar.H0);
                    spaVar.k1.setTextSize(1, 14.0f);
                    spaVar.k1.setGravity(17);
                    spaVar.k1.setPadding(0, 0, 0, ol.M(8.0f));
                    rw8Var.addView(spaVar.k1, sye.c(40.0f, -1));
                    frameLayout3 = rw8Var;
                } else {
                    frameLayout3 = new ppa(54, spaVar.H0, context13, false);
                }
                return new vb9(frameLayout3);
            case 16:
                return new vb9(new ukb((vkb) obj, ((vkb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View mh3Var = i == 0 ? new mh3(context14, false) : new te6(context14);
                mh3Var.setLayoutParams(new ad9(-1, -2));
                return new vb9(mh3Var);
            default:
                return new vb9(new soc((uoc) obj, (Context) obj2));
        }
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                o82 o82Var = (o82) obj;
                nm8 nm8Var = o82Var.z1;
                boolean z = o82Var.J;
                int i2 = od9Var.f;
                View view = od9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                en8 en8Var = (en8) view;
                                en8Var.setTag(1);
                                CharSequence charSequence = o82Var.e0;
                                en8Var.o(charSequence != null ? charSequence : "", of6.M0(2131754467, null), false);
                                en8Var.setTag(null);
                                if (!z) {
                                    en8Var.e.a(nm8Var.b(-3), false);
                                }
                                o82Var.w0(od9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = od9Var.b();
                            en8 en8Var2 = (en8) view;
                            en8Var2.setTag(1);
                            en8Var2.a.a(o82Var.n0, false);
                            int i3 = b2 - o82Var.F0;
                            en8Var2.o(o82Var.W[i3], of6.M0(z ? 2131743694 : 2131747488, null), true);
                            en8Var2.setTag(null);
                            if (o82Var.w0 == b2) {
                                EditTextBoldCursor textView = en8Var2.getTextView();
                                textView.requestFocus();
                                o82Var.d.v(textView);
                                o82Var.w0 = -1;
                            }
                            if (!z) {
                                en8Var2.e.a(nm8Var.b(i3), false);
                            }
                            o82Var.w0(b2, view);
                            break;
                        }
                    } else {
                        en8 en8Var3 = (en8) view;
                        en8Var3.setTag(1);
                        CharSequence charSequence2 = o82Var.d0;
                        en8Var3.o(charSequence2 != null ? charSequence2 : "", of6.M0(2131746163, null), false);
                        en8Var3.setTag(null);
                        en8Var3.e.a(nm8Var.b(-2), false);
                        o82Var.w0(od9Var.b(), view);
                        break;
                    }
                } else {
                    en8 en8Var4 = (en8) view;
                    en8Var4.setTag(1);
                    CharSequence charSequence3 = o82Var.c0;
                    en8Var4.o(charSequence3 != null ? charSequence3 : "", of6.M0(z ? 2131743692 : 2131746162, null), true);
                    en8Var4.setTag(null);
                    o82Var.w0(od9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (od9Var.f == 3) {
                    tqb tqbVar = (tqb) od9Var.a;
                    int b3 = od9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = lka.a;
                                            tqbVar.setChecked(fc6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = lka.a;
                                        tqbVar.setChecked(fc6.e(2048));
                                        break;
                                    }
                                } else {
                                    tqbVar.setChecked(lka.y0);
                                    break;
                                }
                            } else {
                                tqbVar.setChecked(lka.x0);
                                break;
                            }
                        } else {
                            tqbVar.setChecked(lka.w0);
                            break;
                        }
                    } else {
                        tqbVar.setChecked(lka.z0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (od9Var.f == 3) {
                    tqb tqbVar2 = (tqb) od9Var.a;
                    int b4 = od9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            tqbVar2.setChecked(lka.V0);
                            break;
                        }
                    } else {
                        tqbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // rc9
    public final void z(od9 od9Var) {
        switch (this.c) {
            case 1:
                o82 o82Var = (o82) this.e;
                int i = od9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((en8) od9Var.a).getTextView();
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

    public p30(do4 do4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = do4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ p30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public p30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
