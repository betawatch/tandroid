package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        th2 th2Var = new th2();
        th2Var.a = new ArrayList();
        th2Var.g = new zj6();
        th2Var.h = new zj6();
        th2Var.b = applicationContext;
        brb.S(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        th2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            th2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        th2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || th2Var.d == null;
        return th2Var;
    }
}
