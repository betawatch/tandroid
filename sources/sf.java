// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj b;

    public /* synthetic */ sf(wj wjVar, byte b) {
        this.a = b;
        this.b = wjVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        wj wjVar = this.b;
        switch (b) {
            case 0:
                wjVar.requestFocus();
                ul.G3(wjVar);
                break;
            case 1:
                wjVar.requestFocus();
                ul.G3(wjVar);
                break;
            default:
                ul.e3(new c1(wjVar, (byte) 10));
                break;
        }
    }
}
