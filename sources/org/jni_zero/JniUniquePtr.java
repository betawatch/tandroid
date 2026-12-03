package org.jni_zero;

import org.jni_zero.JniTypeToken;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public interface JniUniquePtr<T extends JniTypeToken> extends JniPtr<T> {
    void destroy();
}
