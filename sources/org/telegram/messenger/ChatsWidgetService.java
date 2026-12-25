package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        cl2 cl2Var = new cl2();
        cl2Var.a = new ArrayList();
        cl2Var.g = new jv6();
        cl2Var.h = new jv6();
        cl2Var.b = applicationContext;
        d7c.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        cl2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            cl2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        cl2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || cl2Var.d == null;
        return cl2Var;
    }
}
