package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        xi2 xi2Var = new xi2();
        xi2Var.a = new ArrayList();
        xi2Var.g = new ro6();
        xi2Var.h = new ro6();
        xi2Var.b = applicationContext;
        vxb.P(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        xi2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            xi2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        xi2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || xi2Var.d == null;
        return xi2Var;
    }
}
