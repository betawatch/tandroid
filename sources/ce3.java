// default package

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.Window;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ce3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ce3(j4f j4fVar) {
        this.a = (byte) 3;
        this.c = j4fVar;
        Context context = j4fVar.a.getContext();
        CharSequence charSequence = j4fVar.h;
        y8 y8Var = new y8();
        y8Var.e = TLObject.FLAG_12;
        y8Var.g = TLObject.FLAG_12;
        y8Var.l = null;
        y8Var.m = null;
        y8Var.n = false;
        y8Var.o = false;
        y8Var.p = 16;
        y8Var.i = context;
        y8Var.a = charSequence;
        this.b = y8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0247  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        byte b;
        xj5 xj5Var;
        int i;
        final byte b2 = 1;
        final byte b3 = 0;
        switch (this.a) {
            case 0:
                if (!jl3.I4) {
                    jl3.I4 = true;
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                    String str = "Blue";
                    String string = sharedPreferences.getString("lastDayTheme", "Blue");
                    if (ave.Q0(string) == null || ave.Q0(string).o()) {
                        string = "Blue";
                    }
                    String str2 = "Dark Blue";
                    String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                    if (ave.Q0(string2) == null || !ave.Q0(string2).o()) {
                        string2 = "Dark Blue";
                    }
                    zue zueVar = ave.I;
                    if (!string.equals(string2)) {
                        str2 = string2;
                    } else if (zueVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        boolean o = ave.I.o();
                        boolean z = !o;
                        zue Q0 = o ? ave.Q0(str2) : ave.Q0(str);
                        a79 a79Var = ((ee3) this.c).d;
                        a79Var.L(o ? a79Var.e[0] - 1 : 0);
                        ((ee3) this.c).e.getImageView().d();
                        int[] iArr = {(((ee3) this.c).e.getImageView().getMeasuredWidth() / 2) + r12, dd8.v(3.0f, ((ee3) this.c).e.getImageView().getMeasuredHeight() / 2, r12)};
                        ((ee3) this.c).e.getImageView().getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        int i3 = iArr[1];
                        ws7.e().k(ws7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), ((ee3) this.c).e.getImageView(), ((ee3) this.c).e, new kv2((Object) this, this.b, (byte) 28));
                        break;
                    }
                    str = string;
                    boolean o2 = ave.I.o();
                    boolean z2 = !o2;
                    if (o2) {
                    }
                    a79 a79Var2 = ((ee3) this.c).d;
                    a79Var2.L(o2 ? a79Var2.e[0] - 1 : 0);
                    ((ee3) this.c).e.getImageView().d();
                    int[] iArr2 = {(((ee3) this.c).e.getImageView().getMeasuredWidth() / 2) + i2, dd8.v(3.0f, ((ee3) this.c).e.getImageView().getMeasuredHeight() / 2, i3)};
                    ((ee3) this.c).e.getImageView().getLocationInWindow(iArr2);
                    int i22 = iArr2[0];
                    int i32 = iArr2[1];
                    ws7.e().k(ws7.C4, Q0, Boolean.FALSE, iArr2, -1, Boolean.valueOf(z2), ((ee3) this.c).e.getImageView(), ((ee3) this.c).e, new kv2((Object) this, this.b, (byte) 28));
                }
                break;
            case 1:
                rd5 rd5Var = (rd5) this.c;
                aj1 aj1Var = rd5Var.v1;
                kvf kvfVar = rd5Var.u1;
                l5 l5Var = rd5Var.m1;
                a79 a79Var3 = rd5Var.D2;
                if (rd5Var.S2 != null && (b = rd5Var.y3) != 3) {
                    if (b == 5) {
                        if (!rd5Var.z3) {
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            rd5Var.z3 = true;
                            uke ukeVar = new uke();
                            ed2 ed2Var = rd5Var.S2;
                            ukeVar.call = ed2Var.h(ed2Var.a);
                            ConnectionsManager.getInstance(l5Var.a).sendRequest(ukeVar, new RequestDelegate(this) { // from class: ac5
                                public final /* synthetic */ ce3 b;

                                {
                                    this.b = this;
                                }

                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject, jxb jxbVar) {
                                    byte b4 = b3;
                                    ce3 ce3Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (tLObject != null) {
                                                gg7.w1(((rd5) ce3Var.c).m1.a).d4((g8d) tLObject, false);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (tLObject != null) {
                                                gg7.w1(((rd5) ce3Var.c).m1.a).d4((g8d) tLObject, false);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else if (b == 7 || b == 6) {
                        if (b == 6 && (xj5Var = rd5Var.f2) != null) {
                            xj5Var.a();
                        }
                        xke xkeVar = new xke();
                        ed2 ed2Var2 = rd5Var.S2;
                        xkeVar.call = ed2Var2.h(ed2Var2.a);
                        tyb tybVar = rd5Var.S2.b;
                        boolean z3 = !tybVar.schedule_start_subscribed;
                        tybVar.schedule_start_subscribed = z3;
                        xkeVar.subscribed = z3;
                        ConnectionsManager.getInstance(l5Var.a).sendRequest(xkeVar, new RequestDelegate(this) { // from class: ac5
                            public final /* synthetic */ ce3 b;

                            {
                                this.b = this;
                            }

                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, jxb jxbVar) {
                                byte b4 = b2;
                                ce3 ce3Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (tLObject != null) {
                                            gg7.w1(((rd5) ce3Var.c).m1.a).d4((g8d) tLObject, false);
                                            break;
                                        }
                                        break;
                                    default:
                                        if (tLObject != null) {
                                            gg7.w1(((rd5) ce3Var.c).m1.a).d4((g8d) tLObject, false);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        rd5Var.D1(rd5Var.S2.b.schedule_start_subscribed ? 7 : 6, true);
                        break;
                    } else if (VoIPService.getSharedInstance() != null && (i = rd5Var.L3) != 1 && i != 2 && i != 6 && i != 5) {
                        byte b4 = rd5Var.y3;
                        if (b4 != 2 && b4 != 4) {
                            try {
                                if (b4 == 0) {
                                    LaunchActivity launchActivity = rd5Var.a2;
                                    if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                        l6i.c(R.raw.permission_request_microphone, 2131742691, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new un0((byte) 15));
                                        break;
                                    } else {
                                        rd5Var.D1(1, true);
                                        VoIPService.getSharedInstance().setMicMute(false, false, true);
                                        kvfVar.performHapticFeedback(3, 2);
                                    }
                                } else {
                                    rd5Var.D1(0, true);
                                    VoIPService.getSharedInstance().setMicMute(true, false, true);
                                    kvfVar.performHapticFeedback(3, 2);
                                }
                                break;
                            } catch (Exception unused2) {
                                return;
                            }
                        } else if (!rd5Var.c1() && !rd5Var.E2) {
                            rd5Var.E2 = true;
                            pm.E3(kvfVar.getTextView());
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            int nextInt = Utilities.b.nextInt(100);
                            byte b5 = 120;
                            if (nextInt >= 32) {
                                b3 = 240;
                                if (nextInt >= 64) {
                                    b5 = 420;
                                    if (nextInt >= 97) {
                                        b3 = 540;
                                        if (nextInt != 98) {
                                            b5 = 720;
                                        }
                                    }
                                }
                                byte b6 = b3;
                                b3 = b5;
                                b5 = b6;
                            }
                            a79Var3.L(b5);
                            a79Var3.O(b5 - 1, (bt3) this.b);
                            aj1Var.setAnimation(a79Var3);
                            a79Var3.I(b3);
                            aj1Var.d();
                            if (rd5Var.y3 == 2) {
                                long G1 = z77.G1(((xyb) rd5Var.S2.d.f(z77.G1(rd5Var.t2))).peer);
                                VoIPService.getSharedInstance().editCallMember(nth.D(G1) ? gg7.w1(l5Var.a).b2(Long.valueOf(G1)) : gg7.w1(l5Var.a).O0(Long.valueOf(-G1)), null, null, null, Boolean.TRUE, null);
                                rd5Var.D1(4, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                yy6 yy6Var = (yy6) this.c;
                az6 az6Var = yy6Var.z.r;
                xz6 xz6Var = (xz6) this.b;
                az6Var.H = xz6Var;
                xz6Var.l();
                yy6Var.w.setVisibility(4);
                yy6Var.x.setVisibility(0);
                break;
            case 3:
                j4f j4fVar = (j4f) this.c;
                Window.Callback callback = j4fVar.k;
                if (callback != null && j4fVar.l) {
                    callback.onMenuItemSelected(0, (y8) this.b);
                    break;
                }
                break;
            default:
                try {
                    ((Context) this.b).startActivity((Intent) this.c);
                    break;
                } catch (ActivityNotFoundException e) {
                    Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
                    return;
                }
        }
    }

    public /* synthetic */ ce3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ce3(Context context, Intent intent) {
        this.a = (byte) 4;
        this.b = context;
        this.c = intent;
    }

    public ce3(rd5 rd5Var) {
        this.a = (byte) 1;
        this.c = rd5Var;
        this.b = new bt3(this, (byte) 14);
    }
}
