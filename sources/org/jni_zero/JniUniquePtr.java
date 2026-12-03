package org.jni_zero;

import org.jni_zero.JniTypeToken;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public interface JniUniquePtr<T extends JniTypeToken> extends JniPtr<T> {
    void destroy();
}
